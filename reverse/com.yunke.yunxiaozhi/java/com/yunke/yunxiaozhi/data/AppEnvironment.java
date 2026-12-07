package com.yunke.yunxiaozhi.data;
public final class AppEnvironment {
    private static final String STREAMING_TTS_PATH = "/api/v1/audio/streaming-tts";

    private AppEnvironment()
    {
        return;
    }

    public static String defaultHttpUrl(boolean p0)
    {
        String v0_1;
        if (p0 == null) {
            v0_1 = "https://ykphone.yunkecn.com";
        } else {
            v0_1 = "https://test.yunkecn.com";
        }
        return v0_1;
    }

    public static String defaultTtsWssUrl(boolean p0)
    {
        String v0_1;
        if (p0 == null) {
            v0_1 = "wss://middleware.yunke.ai/api/v1/audio/streaming-tts";
        } else {
            v0_1 = "wss://middleware-test.yunke.ai/api/v1/audio/streaming-tts";
        }
        return v0_1;
    }

    private static boolean isLoopbackHost(String p1)
    {
        if ((!"localhost".equalsIgnoreCase(p1)) && (!"127.0.0.1".equals(p1))) {
            int v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    public static boolean isStreamingTtsUrl(String p2)
    {
        if (p2) {
            boolean v2_1 = p2.trim();
            if (!v2_1.isEmpty()) {
                int v1_4 = v2_1.indexOf(63);
                if (v1_4 >= 0) {
                    v2_1 = v2_1.substring(0, v1_4);
                }
                int v1_1 = v2_1.indexOf(35);
                if (v1_1 >= 0) {
                    v2_1 = v2_1.substring(0, v1_1);
                }
                return v2_1.endsWith("/api/v1/audio/streaming-tts");
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String resolveLaunchHttpUrl(boolean p0, String p1, boolean p2)
    {
        if (p0 == null) {
            return com.yunke.yunxiaozhi.data.AppEnvironment.defaultHttpUrl(p2);
        } else {
            String v0_1 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(p1);
            if (v0_1.isEmpty()) {
                v0_1 = com.yunke.yunxiaozhi.data.AppEnvironment.defaultHttpUrl(p2);
            }
            return v0_1;
        }
    }

    public static String resolveLoginTargetBaseUrl(boolean p0, String p1, String p2, boolean p3)
    {
        String v1_1 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(p1);
        if (!p0) {
            if (!p3) {
                boolean v0_4 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(p2);
                if (v0_4.isEmpty()) {
                    if (v1_1.isEmpty()) {
                        v1_1 = "https://ykphone.yunkecn.com";
                    }
                    return v1_1;
                } else {
                    return v0_4;
                }
            } else {
                return "https://test.yunkecn.com";
            }
        } else {
            if (v1_1.isEmpty()) {
                v1_1 = com.yunke.yunxiaozhi.data.AppEnvironment.defaultHttpUrl(p3);
            }
            return v1_1;
        }
    }

    public static String resolveTtsWssUrl(String p4, String p5)
    {
        if (p4 != null) {
            String v4_1 = p4.trim();
            if (!v4_1.isEmpty()) {
                if ((p5 != null) && (!p5.trim().isEmpty())) {
                    try {
                        String v1_1 = java.net.URI.create(v4_1);
                    } catch (IllegalArgumentException) {
                        String v1_5 = v4_1.indexOf(63);
                        if (v1_5 < null) {
                            String v1_6 = v4_1;
                        } else {
                            v1_6 = v4_1.substring(0, v1_5);
                        }
                        int v3_1 = v1_6.indexOf(35);
                        if (v3_1 >= 0) {
                            v1_6 = v1_6.substring(0, v3_1);
                        }
                        String v1_7 = v1_6.toLowerCase(java.util.Locale.US);
                        if (!v1_7.startsWith("ws://localhost")) {
                            if (!v1_7.startsWith("wss://localhost")) {
                                if (!v1_7.startsWith("ws://127.0.0.1")) {
                                    if (!v1_7.startsWith("wss://127.0.0.1")) {
                                        if (v1_7.endsWith("/api/v1/audio/streaming-tts")) {
                                            v4_1 = p5.trim();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!com.yunke.yunxiaozhi.data.AppEnvironment.isLoopbackHost(v1_1.getHost())) {
                        String v1_2 = v1_1.getPath();
                        if ((v1_2 != null) && (v1_2.endsWith("/api/v1/audio/streaming-tts"))) {
                            v4_1 = p5.trim();
                        }
                        return v4_1;
                    } else {
                        return v4_1;
                    }
                }
                return v4_1;
            } else {
                return v4_1;
            }
        } else {
            return 0;
        }
    }

    public static String resolveTtsWssUrl(String p0, boolean p1)
    {
        return com.yunke.yunxiaozhi.data.AppEnvironment.resolveTtsWssUrl(p0, com.yunke.yunxiaozhi.data.AppEnvironment.defaultTtsWssUrl(p1));
    }
}
