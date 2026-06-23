package com.paypilot.backend.auth.port;

import com.paypilot.backend.auth.dto.AuthTokenResponse;
import com.paypilot.backend.auth.domain.AuthAccount;

public interface JwtTokenPort {
    AuthTokenResponse issueToken(AuthAccount authAccount);
}
