package com.paypilot.backend.auth.application.port;

import com.paypilot.backend.auth.application.command.AuthTokenResult;
import com.paypilot.backend.auth.domain.model.AuthAccount;

public interface JwtTokenPort {
    AuthTokenResult issueToken(AuthAccount authAccount);
}
