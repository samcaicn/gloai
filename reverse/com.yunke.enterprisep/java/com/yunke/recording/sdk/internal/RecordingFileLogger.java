package com.yunke.recording.sdk.internal;
public final class RecordingFileLogger {
    private static final Object INIT_LOCK = None;
    private static final String LOG_FILE_NAME = "recording-sdk.log";
    private static final long MAX_LOG_FILE_BYTES = 2097152;
    private static final String ROTATED_LOG_FILE_NAME = "recording-sdk.log.1";
    private static final String YUNKE_LOG_CLASS_NAME = "com.yunkelib.common.utils.YunKeLog";
    private static final Object YUNKE_LOG_LOCK;
    private static volatile java.util.concurrent.ExecutorService executor;
    private static volatile java.io.File logDirectory;
    private static volatile android.content.Context remoteLogContext;
    private static volatile reflect.Method yunKeLogMethod;
    private static volatile boolean yunKeLogResolved;

    public static RecordingFileLogger()
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.INIT_LOCK = new Object();
        com.yunke.recording.sdk.internal.RecordingFileLogger.YUNKE_LOG_LOCK = new Object();
        return;
    }

    private RecordingFileLogger()
    {
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.recording.sdk.internal.RecordingFileLogger.lambda$init$0(p0);
    }

    public static synthetic void b(String p0, String p1, String p2, String p3, Throwable p4, java.io.File p5)
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.lambda$writeAsync$1(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static java.io.File buildFallbackDirectory(java.io.File p2)
    {
        return new java.io.File(p2, "/.yunke_log/yunke_voicelogrecord");
    }

    public static String buildProviderLogMessage(String p2, String p3, String p4, String p5, String p6)
    {
        StringBuilder v0_1 = new StringBuilder("callerPackage=");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p2));
        v0_1.append(", ");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.buildYunKeMessage(p3, p4, p5, p6));
        return v0_1.toString();
    }

    public static String buildYunKeMessage(String p2, String p3, String p4, String p5)
    {
        StringBuilder v0_1 = new StringBuilder("level=");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p2));
        v0_1.append(", method=");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p3));
        v0_1.append(", event=");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p4));
        v0_1.append(", detail=");
        v0_1.append(com.yunke.recording.sdk.internal.RecordingFileLogger.sanitizeDetail(p5));
        return v0_1.toString();
    }

    public static void error(String p1, String p2, String p3, Throwable p4)
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.writeAsync("ERROR", p1, p2, p3, p4);
        return;
    }

    private static String formatLine(long p3, String p5, String p6, String p7, String p8)
    {
        java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", java.util.Locale.US);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append(v0_1.format(new java.util.Date(p3)));
        v1_2.append("\t");
        v1_2.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p5));
        v1_2.append("\t");
        v1_2.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p6));
        v1_2.append("\t");
        v1_2.append(com.yunke.recording.sdk.internal.RecordingFileLogger.safeText(p7));
        v1_2.append("\t");
        return g.q(v1_2, com.yunke.recording.sdk.internal.RecordingFileLogger.sanitizeDetail(p8), "\n");
    }

    public static String getYunKeLogCategory()
    {
        return "三方录音SDK";
    }

    public static void info(String p2, String p3, String p4)
    {
        com.yunke.recording.sdk.internal.RecordingFileLogger.writeAsync("INFO", p2, p3, p4, 0);
        return;
    }

    public static void init(android.content.Context p5)
    {
        if (p5 != null) {
            try {
                com.yunke.recording.sdk.internal.RecordingFileLogger.remoteLogContext = p5.getApplicationContext();
                String v5_4 = com.yunke.recording.sdk.internal.RecordingFileLogger.resolveDirectory(p5);
            } catch (String v5_3) {
                throw v5_3;
            }
            if (com.yunke.recording.sdk.internal.RecordingFileLogger.executor == null) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.executor = java.util.concurrent.Executors.newSingleThreadExecutor(new cn.hutool.core.date.b(3));
            }
            if ((com.yunke.recording.sdk.internal.RecordingFileLogger.logDirectory == null) || (!com.yunke.recording.sdk.internal.RecordingFileLogger.logDirectory.equals(v5_4))) {
                com.yunke.recording.sdk.internal.RecordingFileLogger.logDirectory = v5_4;
                StringBuilder v4_1 = new StringBuilder("dir=");
                v4_1.append(v5_4.getAbsolutePath());
                com.yunke.recording.sdk.internal.RecordingFileLogger.info("init", "日志初始化", v4_1.toString());
            }
            return;
        } else {
            return;
        }
    }

    private static synthetic Thread lambda$init$0(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "recording-sdk-log");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private static synthetic void lambda$writeAsync$1(String p9, String p10, String p11, String p12, Throwable p13, java.io.File p14)
    {
        if (!com.yunke.recording.sdk.internal.RecordingFileLogger.writeToProviderYunKeLog(p9, p10, p11, p12, p13)) {
            com.yunke.recording.sdk.internal.RecordingFileLogger.writeEvent(p14, System.currentTimeMillis(), p9, p10, p11, p12, p13);
            return;
        } else {
            return;
        }
    }

    private static java.io.File resolveDirectory(android.content.Context p0)
    {
        return com.yunke.recording.sdk.internal.RecordingFileLogger.buildFallbackDirectory(android.os.Environment.getExternalStorageDirectory());
    }

    private static void rotateIfNeeded(java.io.File p4)
    {
        if ((p4.isFile()) && (p4.length() >= 2097152)) {
            java.io.File v0_1 = new java.io.File(p4.getParentFile(), "recording-sdk.log.1");
            if ((!v0_1.isFile()) || (v0_1.delete())) {
                p4.renameTo(v0_1);
            } else {
                return;
            }
        }
        return;
    }

    private static String safeText(String p0)
    {
        if (p0 == null) {
            p0 = "";
        }
        return p0;
    }

    private static String sanitizeDetail(String p2)
    {
        if (p2 != null) {
            return p2.replace("\r", "\\r").replace("\n", "\\n").replace("\t", " ");
        } else {
            return "";
        }
    }

    private static void writeAsync(String p9, String p10, String p11, String p12, Throwable p13)
    {
        if (!com.yunke.recording.sdk.internal.RecordingFileLogger.writeToYunKeLog(p9, p10, p11, p12, p13)) {
            java.util.concurrent.ExecutorService v0_1 = com.yunke.recording.sdk.internal.RecordingFileLogger.executor;
            java.io.File v7 = com.yunke.recording.sdk.internal.RecordingFileLogger.logDirectory;
            try {
                if ((v0_1 != null) && (v7 != null)) {
                    androidx.camera.core.a0 v8 = new androidx.camera.core.a0;
                    v8(p9, p10, p11, p12, p13, v7);
                    v0_1.execute(v8);
                }
            } catch (Exception) {
            }
            return;
        } else {
            return;
        }
    }

    public static boolean writeEvent(java.io.File p8, long p9, String p11, String p12, String p13, String p14)
    {
        return com.yunke.recording.sdk.internal.RecordingFileLogger.writeEvent(p8, p9, p11, p12, p13, p14, 0);
    }

    public static boolean writeEvent(java.io.File p4, long p5, String p7, String p8, String p9, String p10, Throwable p11)
    {
        if (p4 != null) {
            java.nio.charset.Charset v1_2 = new java.io.File(p4, "recording-sdk.log");
            try {
                if ((p4.isDirectory()) || (p4.mkdirs())) {
                    com.yunke.recording.sdk.internal.RecordingFileLogger.rotateIfNeeded(v1_2);
                    Throwable v4_2 = new java.io.OutputStreamWriter(new java.io.FileOutputStream(v1_2, 1), java.nio.charset.StandardCharsets.UTF_8);
                    try {
                        v4_2.write(com.yunke.recording.sdk.internal.RecordingFileLogger.formatLine(p5, p7, p8, p9, p10));
                    } catch (int v5_7) {
                        try {
                            v4_2.close();
                        } catch (Throwable v4_3) {
                            v5_7.addSuppressed(v4_3);
                        }
                        throw v5_7;
                    }
                    if (p11 != null) {
                        int v5_3 = new java.io.StringWriter();
                        p11.printStackTrace(new java.io.PrintWriter(v5_3));
                        v4_2.write(com.yunke.recording.sdk.internal.RecordingFileLogger.sanitizeDetail(v5_3.toString()));
                        v4_2.write(10);
                    }
                    v4_2.close();
                    return 1;
                } else {
                    return 0;
                }
            } catch (Exception) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static boolean writeToProviderYunKeLog(String p4, String p5, String p6, String p7, Throwable p8)
    {
        p8 = com.yunke.recording.sdk.internal.RecordingFileLogger.remoteLogContext;
        int v0 = 0;
        if (p8 != null) {
            try {
                android.os.Bundle v1_1 = new android.os.Bundle();
                v1_1.putString("caller_package", p8.getPackageName());
                v1_1.putString("log_level", p4);
                v1_1.putString("log_method", p5);
                v1_1.putString("log_event", p6);
                v1_1.putString("log_detail", p7);
                int v4_5 = p8.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.recording.provider"), "writeSdkLog", 0, v1_1);
            } catch (Exception) {
                return v0;
            }
            if ((v4_5 == 0) || (v4_5.getInt("code", 0) != 1)) {
                return v0;
            } else {
                v0 = 1;
                return v0;
            }
        } else {
            return 0;
        }
    }

    private static boolean writeToYunKeLog(String p9, String p10, String p11, String p12, Throwable p13)
    {
        try {
            if ((com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogMethod == null) && (!com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogResolved)) {
                if ((com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogMethod == null) && (!com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogResolved)) {
                    Class[] v7 = new Class[3];
                    v7[0] = String;
                    v7[1] = String;
                    v7[2] = Throwable;
                    com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogMethod = com.yunkelib.common.utils.YunKeLog.getMethod("i", v7);
                    com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogResolved = 1;
                }
            }
        } catch (Exception) {
            return 0;
        }
        Object v1_1 = com.yunke.recording.sdk.internal.RecordingFileLogger.yunKeLogMethod;
        if (v1_1 != null) {
            Object[] v3_1 = new Object[3];
            v3_1[0] = com.yunke.recording.sdk.internal.RecordingFileLogger.getYunKeLogCategory();
            v3_1[1] = com.yunke.recording.sdk.internal.RecordingFileLogger.buildYunKeMessage(p9, p10, p11, p12);
            v3_1[2] = p13;
            v1_1.invoke(0, v3_1);
            return 1;
        } else {
            return 0;
        }
    }
}
