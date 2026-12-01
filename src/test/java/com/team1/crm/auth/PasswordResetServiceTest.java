package com.team1.crm.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.ArgumentCaptor;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import java.util.List;

/**
 * 비밀번호 재설정 서비스 단위 테스트
 * 목적: 토큰 유효기간 및 일회용 보안 정책 검증
 * 작성일: 2026-11-30
 */
class PasswordResetServiceTest {

    private MemberRepository members;
    private PasswordResetTokenRepository tokens;
    private PasswordEncoder passwordEncoder;
    private JavaMailSender mailSender;
    private PasswordResetService service;

    // 테스트용 43자리 원본 토큰
    private static final String RAW_TOKEN = "a".repeat(43);

    @BeforeEach
    void setUp() {
        members = mock(MemberRepository.class);
        tokens = mock(PasswordResetTokenRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        mailSender = mock(JavaMailSender.class);

        service = new PasswordResetService(
                members, tokens, passwordEncoder, mailSender
        );
    }

    // 2026-11-30 추가 검증 TEST ①~⑫
    // isValidToken()	① ~ ④,  resetPassword()  ⑤ ~ ⑧,  resetPassword()  ⑨ ~ ⑫
    // ① 정상적인 미사용 토큰 검증
    @Test
    @DisplayName("정상적인 미사용 토큰은 검증에 성공한다")
    void validTokenReturnsTrue() throws Exception {

        PasswordResetToken token = new PasswordResetToken(
                mock(Member.class),
                hash(RAW_TOKEN),
                LocalDateTime.now()
        );

        when(tokens.findByTokenHash(hash(RAW_TOKEN)))
                .thenReturn(Optional.of(token));

        assertTrue(service.isValidToken(RAW_TOKEN));
    }

    // ② 만료된 토큰 사용 차단
    @Test
    @DisplayName("30분이 지난 토큰은 사용할 수 없다")
    void expiredTokenReturnsFalse() throws Exception {

        PasswordResetToken token = new PasswordResetToken(
                mock(Member.class),
                hash(RAW_TOKEN),
                LocalDateTime.now().minusMinutes(31)
        );

        when(tokens.findByTokenHash(hash(RAW_TOKEN)))
                .thenReturn(Optional.of(token));

        assertFalse(service.isValidToken(RAW_TOKEN));
    }

    // ③ 이미 사용한 토큰 재사용 차단
    @Test
    @DisplayName("이미 사용한 토큰은 다시 사용할 수 없다")
    void usedTokenReturnsFalse() throws Exception {

        PasswordResetToken token = new PasswordResetToken(
                mock(Member.class),
                hash(RAW_TOKEN),
                LocalDateTime.now()
        );

        token.markUsed(LocalDateTime.now());

        when(tokens.findByTokenHash(hash(RAW_TOKEN)))
                .thenReturn(Optional.of(token));

        assertFalse(service.isValidToken(RAW_TOKEN));
    }

    // ④ 잘못된 토큰 형식 차단
    @Test
    @DisplayName("잘못된 토큰 형식은 DB 조회 전에 차단한다")
    void invalidTokenFormatReturnsFalse() {

        assertFalse(service.isValidToken("invalid-token"));

        verifyNoInteractions(tokens);
    }

    // ⑤ 등록되지 않은 이메일 발급 차단
    @Test
    @DisplayName("등록되지 않은 이메일에는 재설정 링크를 발급하지 않는다")
    void unknownEmailDoesNotIssueToken() {

        String email = "unknown@example.com";

        when(members.findByEmail(email))
                .thenReturn(Optional.empty());

        service.requestReset(email);

        verify(members).findByEmail(email);
        verifyNoInteractions(tokens, mailSender);
    }

    // ⑥ Google 전용 회원 발급 차단
    @Test
    @DisplayName("Google 전용 회원에게는 재설정 링크를 발급하지 않는다")
    void googleMemberDoesNotIssueToken() {

        String email = "google@example.com";
        Member member = mock(Member.class);

        when(member.getId()).thenReturn(1L);
        when(member.getProvider()).thenReturn("google");

        when(members.findByEmail(email))
                .thenReturn(Optional.of(member));

        when(members.findByIdForPasswordResetUpdate(1L))
                .thenReturn(Optional.of(member));

        service.requestReset(email);

        verifyNoInteractions(tokens, mailSender);
    }

    // ⑦ 5분 이내 재발급 차단
    @Test
    @DisplayName("5분 이내에는 비밀번호 재설정 링크를 재발급하지 않는다")
    void resetRequestWithinFiveMinutesIsBlocked()
            throws Exception {

        String email = "member@example.com";
        Member member = mock(Member.class);

        when(member.getId()).thenReturn(1L);
        when(member.getPassword()).thenReturn("encodedPassword");

        when(members.findByEmail(email))
                .thenReturn(Optional.of(member));

        when(members.findByIdForPasswordResetUpdate(1L))
                .thenReturn(Optional.of(member));

        PasswordResetToken previousToken =
                new PasswordResetToken(
                        member,
                        hash(RAW_TOKEN),
                        LocalDateTime.now().minusMinutes(2)
                );

        when(tokens.findTopByMemberOrderByCreatedAtDesc(member))
                .thenReturn(Optional.of(previousToken));

        service.requestReset(email);

        verify(tokens)
                .findTopByMemberOrderByCreatedAtDesc(member);

        verify(tokens, never())
                .save(any(PasswordResetToken.class));

        verifyNoInteractions(mailSender);
    }

    // ⑧ SHA-256 토큰 해시 저장 형식 검증
    @Test
    @DisplayName("재설정 토큰은 SHA-256 해시 형식으로 저장한다")
    void resetTokenIsStoredAsHash() {

        String email = "member@example.com";
        Member member = mock(Member.class);

        when(member.getId()).thenReturn(1L);
        when(member.getEmail()).thenReturn(email);
        when(member.getPassword()).thenReturn("encodedPassword");

        when(members.findByEmail(email))
                .thenReturn(Optional.of(member));

        when(members.findByIdForPasswordResetUpdate(1L))
                .thenReturn(Optional.of(member));

        when(tokens.findTopByMemberOrderByCreatedAtDesc(member))
                .thenReturn(Optional.empty());

        when(tokens.findByMemberAndUsedAtIsNull(member))
                .thenReturn(List.of());

        // 테스트용 서비스 URL 설정
        org.springframework.test.util.ReflectionTestUtils.setField(
                service, "baseUrl", "http://localhost:8082"
        );

        // 트랜잭션 동기화 초기화
        TransactionSynchronizationManager.initSynchronization();

        try {
            service.requestReset(email);

            // 저장소에 전달된 토큰 객체를 가져온다.
            ArgumentCaptor<PasswordResetToken> captor =
                    ArgumentCaptor.forClass(PasswordResetToken.class);

            verify(tokens).save(captor.capture());

            PasswordResetToken savedToken = captor.getValue();

            String tokenHash = savedToken.getTokenHash();

            // SHA-256 해시 형식 검증
            assertNotNull(tokenHash);
            assertEquals(64, tokenHash.length());
            assertTrue(tokenHash.matches("^[a-f0-9]{64}$"));

            // 커밋 전에는 메일이 발송되지 않아야 한다.
            verifyNoInteractions(mailSender);

        } finally {
            TransactionSynchronizationManager.clearSynchronization();
        }
    }

    // ⑨ 비밀번호 확인값 불일치
    @Test
    @DisplayName("비밀번호 확인 값이 다르면 변경할 수 없다")
    void passwordConfirmationMismatch() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.resetPassword(
                                RAW_TOKEN,
                                "NewPassword123!",
                                "OtherPassword123!"
                        )
                );

        assertEquals(
                "비밀번호 확인 값이 일치하지 않습니다.",
                exception.getMessage()
        );

        verifyNoInteractions(members, tokens, passwordEncoder);
    }

    // ⑩ 비밀번호 정책 위반
    @Test
    @DisplayName("비밀번호 정책을 위반하면 변경할 수 없다")
    void invalidPasswordPolicyIsRejected() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.resetPassword(
                        RAW_TOKEN,
                        "1234",
                        "1234"
                )
        );

        verifyNoInteractions(members, tokens, passwordEncoder);
    }

    // ⑪ 정상 비밀번호 변경 및 토큰 무효화
    @Test
    @DisplayName("정상 토큰으로 비밀번호를 변경하고 기존 링크를 무효화한다")
    void resetPasswordSuccessfully() throws Exception {

        Member member = mock(Member.class);

        String newPassword = "NewPassword123!";
        String encodedPassword = "encodedNewPassword";
        String tokenHash = hash(RAW_TOKEN);

        PasswordResetToken token = new PasswordResetToken(
                member,
                tokenHash,
                LocalDateTime.now()
        );

        when(tokens.findMemberIdByTokenHash(tokenHash))
                .thenReturn(Optional.of(1L));

        when(members.findByIdForPasswordResetUpdate(1L))
                .thenReturn(Optional.of(member));

        when(tokens.findByTokenHashForUpdate(tokenHash))
                .thenReturn(Optional.of(token));

        when(passwordEncoder.encode(newPassword))
                .thenReturn(encodedPassword);

        when(tokens.findByMemberAndUsedAtIsNull(member))
                .thenReturn(List.of(token));

        service.resetPassword(
                RAW_TOKEN,
                newPassword,
                newPassword
        );

        // 비밀번호 암호화 호출 확인
        verify(passwordEncoder).encode(newPassword);

        // 암호화된 비밀번호로 변경 요청했는지 확인
        verify(member).updatePassword(encodedPassword);

        // 사용된 토큰이 무효화되었는지 확인
        assertFalse(token.isValid(LocalDateTime.now()));
    }

    // ⑫ 만료된 토큰으로 비밀번호 변경 차단
    @Test
    @DisplayName("만료된 토큰으로는 비밀번호를 변경할 수 없다")
    void expiredTokenCannotResetPassword() throws Exception {

        Member member = mock(Member.class);

        String newPassword = "NewPassword123!";
        String tokenHash = hash(RAW_TOKEN);

        PasswordResetToken token = new PasswordResetToken(
                member,
                tokenHash,
                LocalDateTime.now().minusMinutes(31)
        );

        when(tokens.findMemberIdByTokenHash(tokenHash))
                .thenReturn(Optional.of(1L));

        when(members.findByIdForPasswordResetUpdate(1L))
                .thenReturn(Optional.of(member));

        when(tokens.findByTokenHashForUpdate(tokenHash))
                .thenReturn(Optional.of(token));

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.resetPassword(
                                RAW_TOKEN,
                                newPassword,
                                newPassword
                        )
                );

        assertEquals(
                "이미 사용했거나 만료된 재설정 링크입니다.",
                exception.getMessage()
        );

        verify(member, never()).updatePassword(anyString());

        verifyNoInteractions(passwordEncoder);
    }

    // 테스트용 SHA-256 해시 생성
    private String hash(String value) throws Exception {

        byte[] bytes = MessageDigest.getInstance("SHA-256")
                .digest(value.getBytes(StandardCharsets.UTF_8));

        return HexFormat.of().formatHex(bytes);
    }
}