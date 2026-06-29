package com.paypilot.backend.auth.application.port;

import com.paypilot.backend.auth.domain.model.AuthAccount;

public interface AuthAccountWritePort {
    AuthAccount save(AuthAccount authAccount);
}
