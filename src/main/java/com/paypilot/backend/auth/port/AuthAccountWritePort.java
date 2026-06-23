package com.paypilot.backend.auth.port;

import com.paypilot.backend.auth.domain.AuthAccount;

public interface AuthAccountWritePort {
    AuthAccount save(AuthAccount authAccount);
}
