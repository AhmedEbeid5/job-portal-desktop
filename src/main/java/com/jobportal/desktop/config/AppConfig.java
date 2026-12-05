package com.jobportal.desktop.config;

import java.util.Set;

public final class AppConfig {
    private AppConfig() {}

    public static final String APP_NAME = "Jobify";
    public static final String VERSION = "1.0";

    public static final double MIN_WIDTH = 1024, MIN_HEIGHT = 700;
    public static final long MOCK_DELAY_MS = 400;         // test loading states

    //  public static final boolean USE_MOCK_DATA = true;     // switch to a backend later
    // public static final int PAGE_SIZE = 10;               // Data Table pagination

    public static final long MAX_UPLOAD_BYTES = 5L * 1024 * 1024;
    public static final Set<String> RESUME_EXT = Set.of("pdf", "doc", "docx");
    public static final Set<String> IMAGE_EXT  = Set.of("png", "jpg", "jpeg");
}