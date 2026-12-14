package com.api.gateway.jwt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JwtAudienceValidatorTest {

    @Mock
    private Jwt jwt;

    private JwtAudienceValidator validator;

    @BeforeEach
    void setUp() {
        validator = new JwtAudienceValidator("bank-api");
    }

    @Test
    void validateReturnsSuccessWhenAudienceIsPresent() {
        when(jwt.getAudience()).thenReturn(List.of("other-api", "bank-api"));

        OAuth2TokenValidatorResult result = validator.validate(jwt);

        assertTrue(result.getErrors().isEmpty());
    }

}
