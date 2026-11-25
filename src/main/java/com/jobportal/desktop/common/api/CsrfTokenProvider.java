package com.jobportal.desktop.common.api;

import com.jobportal.desktop.dto.CsrfTokenDto;

public final class CsrfTokenProvider {
    private static final CsrfTokenDto TOKEN = new CsrfTokenDto("mock-csrf-token", "X-XSRF-TOKEN", "_csrf");

    private CsrfTokenProvider() {
    }

    public static CsrfTokenDto get() {
        return TOKEN;
    }
}
