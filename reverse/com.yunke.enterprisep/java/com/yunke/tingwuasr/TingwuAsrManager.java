package com.yunke.tingwuasr;
public final class TingwuAsrManager implements com.alibaba.idst.nui.INativeNuiCallback {
    public static final com.yunke.tingwuasr.TingwuAsrManager$Companion Companion = None;
    private static final int MAX_RESTART_ATTEMPTS = 3;
    private static final java.util.Map RESTARTABLE_ERROR_DELAYS = None;
    private static final long RESTART_BASE_DELAY_MS = 15000;
    private static final long RESTART_CONFIRM_TIMEOUT_MS = 60000;
    private static final long RESTART_MAX_DELAY_MS = 60000;
    private static final long RESTART_WINDOW_MS = 600000;
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "TingwuAsrManager";
    private final java.util.concurrent.LinkedBlockingQueue audioQueue;
    private volatile String currentStreamTaskId;
    private volatile int delayedRestartCount;
    private String deviceId;
    private final java.util.concurrent.ExecutorService executor;
    private volatile long firedGeneration;
    private volatile boolean freezeRestartChain;
    private volatile boolean isReconnecting;
    private volatile boolean isRecording;
    private volatile boolean isReleased;
    private volatile boolean isStopping;
    private com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener listener;
    private final android.os.Handler mainHandler;
    private volatile String meetingUrl;
    private volatile boolean micCancelNeeded;
    private com.alibaba.idst.nui.NativeNui nuiInstance;
    private volatile boolean preserveAudioQueueOnOpen;
    private final java.util.concurrent.atomic.AtomicLong restartGeneration;
    private final kotlin.collections.ArrayDeque restartHistory;
    private final java.util.concurrent.ScheduledExecutorService restartScheduler;
    private final java.util.concurrent.atomic.AtomicInteger sentenceCounter;
    private volatile java.util.concurrent.CountDownLatch stopLatch;
    private volatile String workspace;

    public static TingwuAsrManager()
    {
        com.yunke.tingwuasr.TingwuAsrManager.Companion = new com.yunke.tingwuasr.TingwuAsrManager$Companion(0);
        java.util.Map v0_4 = new kotlin.Pair[4];
        kotlin.Pair v1_12 = Integer.valueOf(40000004);
        int v2_0 = Long.valueOf(0);
        v0_4[0] = kotlin.TuplesKt.to(v1_12, v2_0);
        v0_4[1] = kotlin.TuplesKt.to(Integer.valueOf(240069), v2_0);
        v0_4[2] = kotlin.TuplesKt.to(Integer.valueOf(240067), v2_0);
        v0_4[3] = kotlin.TuplesKt.to(Integer.valueOf(43040001), Long.valueOf(15000));
        com.yunke.tingwuasr.TingwuAsrManager.RESTARTABLE_ERROR_DELAYS = kotlin.collections.MapsKt.mapOf(v0_4);
        return;
    }

    public TingwuAsrManager()
    {
        java.util.concurrent.ScheduledExecutorService v0_3 = java.util.concurrent.Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "newSingleThreadExecutor(...)");
        this.executor = v0_3;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.audioQueue = new java.util.concurrent.LinkedBlockingQueue();
        this.meetingUrl = "";
        this.workspace = "";
        this.currentStreamTaskId = "";
        this.sentenceCounter = new java.util.concurrent.atomic.AtomicInteger(0);
        this.deviceId = "";
        this.firedGeneration = -1;
        this.restartGeneration = new java.util.concurrent.atomic.AtomicLong(0);
        this.restartHistory = new kotlin.collections.ArrayDeque();
        java.util.concurrent.ScheduledExecutorService v0_11 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new cn.hutool.core.date.b(4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "newSingleThreadScheduledExecutor(...)");
        this.restartScheduler = v0_11;
        return;
    }

    public static synthetic void a(com.yunke.tingwuasr.TingwuAsrManager p0, String p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiEventCallback$lambda$10(p0, p1);
        return;
    }

    private final void armReconnectWatchdog(long p4)
    {
        try {
            this.restartScheduler.schedule(new a0.d(p4, this), 60000, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (String v4_3) {
            String v4_4 = v4_3.getMessage();
            String v0_3 = new StringBuilder("Reconnect watchdog not armed (scheduler shutdown): ");
            v0_3.append(v4_4);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v0_3.toString());
        }
        return;
    }

    private static final void armReconnectWatchdog$lambda$25(long p5, com.yunke.tingwuasr.TingwuAsrManager p7)
    {
        if ((p5 == p7.restartGeneration.get()) && (p7.firedGeneration == p5)) {
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", com.google.android.datatransport.runtime.a.g("Reconnect watchdog timeout: no confirmation in 60s (gen=", p5, ")"));
            p7.reportFatal("NetworkError", "自动重连超时：60 秒内未确认新会话就绪");
            return;
        } else {
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuAsrManager", g.o(g.u("Reconnect watchdog stale (gen=", p5, ", current="), p7.restartGeneration.get(), "), skipped"));
            return;
        }
    }

    public static synthetic void b(com.yunke.tingwuasr.TingwuAsrManager p0, float p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiAudioRMSChanged$lambda$15(p0, p1);
        return;
    }

    private final String buildDialogParams()
    {
        return "{}";
    }

    private final String buildInitParams()
    {
        String v0_1 = new org.json.JSONObject();
        v0_1.put("workspace", this.workspace);
        v0_1.put("app_key", "default");
        v0_1.put("token", "default");
        v0_1.put("url", this.meetingUrl);
        v0_1.put("service_mode", "1");
        v0_1.put("device_id", this.deviceId);
        v0_1.put("enable_reconnection", "true");
        v0_1.put("stash_partial_result", "false");
        v0_1.put("log_track_level", String.valueOf(com.alibaba.idst.nui.Constants$LogLevel.toInt(com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_NONE)));
        String v0_2 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toString(...)");
        return v0_2;
    }

    private final String buildParams()
    {
        String v0_1 = new org.json.JSONObject();
        v0_1.put("sample_rate", 16000);
        v0_1.put("sr_format", "pcm");
        String v1_4 = new org.json.JSONObject();
        v1_4.put("nls_config", v0_1);
        v1_4.put("service_type", 4);
        String v0_3 = v1_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "toString(...)");
        return v0_3;
    }

    public static synthetic void c(long p0, com.yunke.tingwuasr.TingwuAsrManager p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$lambda$24(p2, p0);
        return;
    }

    private final void clearReconnectState()
    {
        this.isReconnecting = 0;
        this.firedGeneration = -1;
        this.preserveAudioQueueOnOpen = 0;
        this.delayedRestartCount = 0;
        this.freezeRestartChain = 0;
        this.micCancelNeeded = 0;
        this.restartGeneration.incrementAndGet();
        return;
    }

    private final void copyAssetRecursive(android.content.res.AssetManager p6, String p7, String p8)
    {
        Throwable v0_0 = p6.list(p7);
        int v1_0 = 1;
        if (v0_0 != null) {
            int v3_3;
            if (v0_0.length != 0) {
                v3_3 = 0;
            } else {
                v3_3 = 1;
            }
            if (v3_3 == 0) {
                v1_0 = 0;
            }
        }
        if (v1_0 == 0) {
            int v1_2 = new java.io.File(p8, p7);
            v1_2.mkdirs();
            Throwable v8_1 = kotlin.jvm.internal.ArrayIteratorKt.iterator(v0_0);
            while (v8_1.hasNext()) {
                Throwable v0_4 = g.C(p7, "/", ((String) v8_1.next()));
                long v2_1 = v1_2.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getAbsolutePath(...)");
                this.copyAssetRecursive(p6, v0_4, v2_1);
            }
        } else {
            Throwable v0_6 = new java.io.File(p8, p7);
            if (!v0_6.exists()) {
                Throwable v8_3 = v0_6.getParentFile();
                if (v8_3 != null) {
                    v8_3.mkdirs();
                }
                com.yunke.tingwuasr.sdk.TingwuLog v6_1 = p6.open(p7);
                try {
                    Throwable v8_5 = new java.io.FileOutputStream(v0_6);
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                        kotlin.io.ByteStreamsKt.copyTo$default(v6_1, v8_5, 0, 2, 0);
                    } catch (String v7_1) {
                        try {
                            throw v7_1;
                        } catch (Throwable v0_7) {
                            kotlin.io.CloseableKt.closeFinally(v8_5, v7_1);
                            throw v0_7;
                        }
                    }
                    kotlin.io.CloseableKt.closeFinally(v8_5, 0);
                    kotlin.io.CloseableKt.closeFinally(v6_1, 0);
                    v6_1 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                    long v2_3 = v0_6.length();
                    Throwable v8_7 = new StringBuilder("Copied asset: ");
                    v8_7.append(p7);
                    v8_7.append(" (");
                    v8_7.append(v2_3);
                    v8_7.append(" bytes)");
                    v6_1.i("TingwuAsrManager", v8_7.toString());
                } catch (String v7_5) {
                    try {
                        throw v7_5;
                    } catch (Throwable v8_8) {
                        kotlin.io.CloseableKt.closeFinally(v6_1, v7_5);
                        throw v8_8;
                    }
                }
            } else {
                Throwable v8_10 = new StringBuilder("Asset already exists, skip: ");
                v8_10.append(p7);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuAsrManager", v8_10.toString());
                return;
            }
        }
        return;
    }

    private final void copyAssets(android.content.Context p8)
    {
        try {
            java.util.Iterator v8_3 = p8.getAssets();
        } catch (java.util.Iterator v8_1) {
            StringBuilder v2_7 = v8_1.getMessage();
            com.yunke.tingwuasr.sdk.TingwuLog v3_12 = new StringBuilder("copyAssets error: ");
            v3_12.append(v2_7);
            v3_12.append(", exception=");
            v3_12.append(v8_1);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v3_12.toString());
            return;
        }
        long v4_5;
        StringBuilder v2_17 = v8_3.open("copylist.txt");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_17, "open(...)");
        long v4_2 = new java.io.InputStreamReader(v2_17, kotlin.text.Charsets.UTF_8);
        if (!(v4_2 instanceof java.io.BufferedReader)) {
            v4_5 = new java.io.BufferedReader(v4_2, 8192);
        } else {
            v4_5 = ((java.io.BufferedReader) v4_2);
        }
        try {
            StringBuilder v2_10 = kotlin.io.TextStreamsKt.readText(v4_5);
        } catch (StringBuilder v2_11) {
            try {
                throw v2_11;
            } catch (com.yunke.tingwuasr.sdk.TingwuLog v3_14) {
                kotlin.io.CloseableKt.closeFinally(v4_5, v2_11);
                throw v3_14;
            }
        }
        kotlin.io.CloseableKt.closeFinally(v4_5, 0);
        String v0_6;
        if ((kotlin.text.StringsKt.isBlank(v2_10) ^ 1) == 0) {
            String v0_5 = v8_3.list("");
            if (v0_5 == null) {
                v0_5 = new String[0];
            }
            v0_6 = kotlin.collections.ArraysKt.toList(v0_5);
        } else {
            String v0_8 = ((Iterable) kotlin.text.StringsKt.y(v2_10));
            StringBuilder v2_15 = new java.util.ArrayList(kotlin.collections.CollectionsKt.g(v0_8));
            String v0_9 = v0_8.iterator();
            while (v0_9.hasNext()) {
                v2_15.add(kotlin.text.StringsKt.trim(((String) v0_9.next())).toString());
            }
            v0_6 = new java.util.ArrayList();
            StringBuilder v2_16 = v2_15.iterator();
            while (v2_16.hasNext()) {
                String v6_4;
                com.yunke.tingwuasr.sdk.TingwuLog v3_5 = v2_16.next();
                if (((String) v3_5).length() <= 0) {
                    v6_4 = 0;
                } else {
                    v6_4 = 1;
                }
                if (v6_4 != null) {
                    v0_6.add(v3_5);
                }
            }
        }
        String v0_11 = v0_6.iterator();
        while (v0_11.hasNext()) {
            StringBuilder v2_2 = ((String) v0_11.next());
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_3);
                this.copyAssetRecursive(v8_3, v2_2, this.workspace);
            } catch (com.yunke.tingwuasr.sdk.TingwuLog v3_3) {
                com.yunke.tingwuasr.sdk.TingwuLog v3_4 = v3_3.getMessage();
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("Failed to copy asset: ");
                v5_1.append(v2_2);
                v5_1.append(", error: ");
                v5_1.append(v3_4);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v5_1.toString());
            }
        }
        java.util.Iterator v8_7 = kotlin.collections.CollectionsKt.listOf(new String[] {"nui.json", "cei.json", "kws.bin", "vad.bin"})).iterator();
        while (v8_7.hasNext()) {
            String v0_15 = ((String) v8_7.next());
            StringBuilder v2_21 = new java.io.File(this.workspace, v0_15);
            if (v2_21.exists()) {
                long v4_7 = v2_21.length();
                StringBuilder v2_23 = new StringBuilder();
                v2_23.append("Asset verified: ");
                v2_23.append(v0_15);
                v2_23.append(" (");
                v2_23.append(v4_7);
                v2_23.append(" bytes)");
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuAsrManager", v2_23.toString());
            } else {
                com.yunke.tingwuasr.sdk.TingwuLog v3_1 = new StringBuilder();
                v3_1.append("Required asset missing in workspace: ");
                v3_1.append(v0_15);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v3_1.toString());
            }
        }
        return;
    }

    public static synthetic void d(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.init$lambda$5(p0);
        return;
    }

    public static synthetic void e(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiEventCallback$lambda$13(p0, p1, p2);
        return;
    }

    private final void escalateToFatal(String p4, String p5)
    {
        String v1_2 = new StringBuilder("Restartable error ");
        v1_2.append(p4);
        v1_2.append(" escalated to fatal: restart limit reached (3 per 10 min)");
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v1_2.toString());
        this.reportFatal(p4, g.q(new StringBuilder(), p5, "（重启次数超限）"));
        return;
    }

    private final String extractSpeakerId(org.json.JSONObject p5)
    {
        String v3 = "0";
        if (!p5.has("channel_id")) {
            if (!p5.has("speaker")) {
                if (p5.has("speaker_id")) {
                    v3 = p5.optString("speaker_id", "0");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "optString(...)");
                }
            } else {
                v3 = p5.optString("speaker", "0");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "optString(...)");
            }
        } else {
            v3 = p5.optString("channel_id", "0");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "optString(...)");
        }
        return v3;
    }

    public static synthetic void f(com.yunke.tingwuasr.TingwuAsrManager p0, Exception p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.start$lambda$8$lambda$7(p0, p1);
        return;
    }

    public static synthetic void g(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiEventCallback$lambda$11(p0);
        return;
    }

    private final String getWorkspacePath(android.content.Context p4)
    {
        String v0_3;
        String v0_4 = p4.getExternalFilesDir(0);
        if (v0_4 == null) {
            v0_3 = new java.io.File(p4.getFilesDir(), "tingwu_workspace").getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getAbsolutePath(...)");
        } else {
            v0_3 = new java.io.File(v0_4, "tingwu_workspace").getAbsolutePath();
            if (v0_3 == null) {
            }
        }
        return v0_3;
    }

    public static synthetic void h(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiEventCallback$lambda$12(p0);
        return;
    }

    public static synthetic void i(long p0, com.yunke.tingwuasr.TingwuAsrManager p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.armReconnectWatchdog$lambda$25(p0, p2);
        return;
    }

    private static final void init$lambda$5(com.yunke.tingwuasr.TingwuAsrManager p8)
    {
        try {
            a0.b v4_7 = new com.alibaba.idst.nui.NativeNui();
            p8.nuiInstance = v4_7;
            StringBuilder v5_2 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
            a0.b v4_10 = v4_7.GetVersion();
            com.alibaba.idst.nui.Constants$LogLevel v6_1 = new StringBuilder("NUI SDK version: ");
            v6_1.append(v4_10);
            v5_2.i("TingwuAsrManager", v6_1.toString());
            int v2_1 = p8.nuiInstance;
        } catch (android.os.Handler v1_2) {
            a0.b v4_3 = v1_2.getMessage();
            StringBuilder v5_1 = new StringBuilder("init error: ");
            v5_1.append(v4_3);
            v5_1.append(", exception=");
            v5_1.append(v1_2);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v5_1.toString());
            p8.mainHandler.post(new a0.c(p8, v1_2, 0));
            return;
        }
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
            v2_1 = 0;
        }
        int v2_4 = v2_1.initialize(p8, p8.buildInitParams(), com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_VERBOSE, 1);
        a0.b v4_2 = new StringBuilder("NUI initialize result=");
        v4_2.append(v2_4);
        v5_2.i("TingwuAsrManager", v4_2.toString());
        if (v2_4 == 0) {
            return;
        } else {
            p8.mainHandler.post(new a0.b(p8, v2_4, 0));
            return;
        }
    }

    private static final void init$lambda$5$lambda$3(com.yunke.tingwuasr.TingwuAsrManager p1, int p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v1_1 = p1.listener;
        if (v1_1 != null) {
            v1_1.onAsrError(String.valueOf(p2), "SDK 初始化失败");
        }
        return;
    }

    private static final void init$lambda$5$lambda$4(com.yunke.tingwuasr.TingwuAsrManager p1, Exception p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v1_1 = p1.listener;
        if (v1_1 != null) {
            String v2_1 = p2.getMessage();
            if (v2_1 == null) {
                v2_1 = "初始化异常";
            }
            v1_1.onAsrError("-1", v2_1);
        }
        return;
    }

    private final boolean isIdleTimeoutError(int p9, com.alibaba.idst.nui.AsrResult p10)
    {
        int v1 = 0;
        if (p9 == 40000000) {
            Iterable v2_2;
            boolean v9_5 = new String[2];
            String v0_1 = 0;
            if (p10 == 0) {
                v2_2 = 0;
            } else {
                v2_2 = p10.asrResult;
            }
            v9_5[0] = v2_2;
            if (p10 != 0) {
                v0_1 = p10.allResponse;
            }
            v9_5[1] = v0_1;
            boolean v9_2 = kotlin.collections.CollectionsKt.j(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(v9_5)), " ", 0, 0, 0, 62);
            if ((kotlin.text.StringsKt.m(v9_2, "idle timeout")) || (kotlin.text.StringsKt.m(v9_2, "idle_timeout"))) {
                v1 = 1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static synthetic void j(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.onNuiAudioStateChanged$lambda$14(p0);
        return;
    }

    public static synthetic void k(com.yunke.tingwuasr.TingwuAsrManager p0, int p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.start$lambda$8$lambda$6(p0, p1);
        return;
    }

    public static synthetic void l(com.yunke.tingwuasr.TingwuAsrManager p0, int p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.init$lambda$5$lambda$3(p0, p1);
        return;
    }

    public static synthetic void m(long p0, com.yunke.tingwuasr.TingwuAsrManager p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$lambda$24$lambda$23(p2, p0);
        return;
    }

    private final void markReconnectSucceeded(String p9)
    {
        if ((!this.freezeRestartChain) || (this.firedGeneration == this.restartGeneration.get())) {
            this.freezeRestartChain = 0;
            this.micCancelNeeded = 0;
            this.isReconnecting = 0;
            this.firedGeneration = -1;
            this.delayedRestartCount = 0;
            this.restartGeneration.incrementAndGet();
            long v2_2 = new StringBuilder("Auto-reconnect confirmed (");
            v2_2.append(p9);
            v2_2.append("), backoff counter reset (Tingwu task unchanged)");
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuAsrManager", v2_2.toString());
            return;
        } else {
            long v2_5 = this.restartGeneration.get();
            long v4_0 = this.firedGeneration;
            StringBuilder v6_1 = new StringBuilder("Reconnect confirmation (");
            v6_1.append(p9);
            v6_1.append(") ignored: stale frame before freeze-chain restart fired (gen=");
            v6_1.append(v2_5);
            v6_1.append(", fired=");
            v6_1.append(v4_0);
            v6_1.append(")");
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v6_1.toString());
            return;
        }
    }

    public static synthetic void n(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.start$lambda$8(p0);
        return;
    }

    public static synthetic void o(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.reportFatal$lambda$27(p0, p1, p2);
        return;
    }

    private static final void onNuiAudioRMSChanged$lambda$15(com.yunke.tingwuasr.TingwuAsrManager p0, float p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onVolumeChanged(p1);
        }
        return;
    }

    private static final void onNuiAudioStateChanged$lambda$14(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onAsrReady();
        }
        return;
    }

    private static final void onNuiEventCallback$lambda$10(com.yunke.tingwuasr.TingwuAsrManager p0, String p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onAsrComplete(p1);
        }
        return;
    }

    private static final void onNuiEventCallback$lambda$11(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onSentenceStart();
        }
        return;
    }

    private static final void onNuiEventCallback$lambda$12(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onSentenceEnd();
        }
        return;
    }

    private static final void onNuiEventCallback$lambda$13(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onWarning(p1, p2);
        }
        return;
    }

    private final void onRestartRejected(String p4, java.util.concurrent.RejectedExecutionException p5)
    {
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", g.l("Restart rejected at ", p4, " (shutdown): ", p5.getMessage()));
        this.refundRestartQuota();
        this.clearReconnectState();
        return;
    }

    public static synthetic Thread p(Runnable p0)
    {
        return com.yunke.tingwuasr.TingwuAsrManager.restartScheduler$lambda$1(p0);
    }

    private final void parseAsrResult(String p12, boolean p13)
    {
        try {
            String v2_1;
            long v0_1 = new org.json.JSONObject(p12);
            org.json.JSONObject v12_4 = v0_1.optJSONObject("payload");
        } catch (org.json.JSONObject v12_11) {
            org.json.JSONObject v12_12 = v12_11.getMessage();
            long v0_14 = new StringBuilder("parseAsrResult error: ");
            v0_14.append(v12_12);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v0_14.toString());
            return;
        }
        if (v12_4 == null) {
            v2_1 = v0_1.optString("text", "");
        } else {
            v2_1 = v12_4.optString("result", "");
        }
        String v2_2;
        String v5 = v2_1;
        if (v12_4 == null) {
            v2_2 = this.extractSpeakerId(v0_1);
        } else {
            v2_2 = this.extractSpeakerId(v12_4);
        }
        String v6 = v2_2;
        kotlin.jvm.internal.Ref$LongRef v7_1 = new kotlin.jvm.internal.Ref$LongRef();
        kotlin.jvm.internal.Ref$LongRef v8_1 = new kotlin.jvm.internal.Ref$LongRef();
        String v2_4 = v0_1.optString("start_time", "");
        long v0_3 = v0_1.optString("end_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
        long v3_2 = 0;
        if ((kotlin.text.StringsKt.isBlank(v2_4) ^ 1) == 0) {
            if (v12_4 != null) {
                org.json.JSONObject v12_5 = v12_4.optJSONArray("words");
                if ((v12_5 != null) && (v12_5.length() > 0)) {
                    v7_1.element = v12_5.getJSONObject(0).optLong("startTime", 0);
                    v8_1.element = v12_5.getJSONObject((v12_5.length() - 1)).optLong("endTime", 0);
                }
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if ((kotlin.text.StringsKt.isBlank(v0_3) ^ 1) == 0) {
            } else {
                String v1_7;
                org.json.JSONObject v12_7 = kotlin.text.StringsKt.toLongOrNull(v2_4);
                if (v12_7 == null) {
                    v1_7 = 0;
                } else {
                    v1_7 = v12_7.longValue();
                }
                v7_1.element = v1_7;
                org.json.JSONObject v12_8 = kotlin.text.StringsKt.toLongOrNull(v0_3);
                if (v12_8 != null) {
                    v3_2 = v12_8.longValue();
                }
                v8_1.element = v3_2;
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5);
        if ((kotlin.text.StringsKt.isBlank(v5) ^ 1) == 0) {
            return;
        } else {
            org.json.JSONObject v12_14 = this.currentStreamTaskId;
            long v0_17 = this.sentenceCounter.get();
            String v1_0 = new StringBuilder();
            v1_0.append(v12_14);
            v1_0.append("_");
            v1_0.append(v0_17);
            org.json.JSONObject v12_2 = this.mainHandler;
            long v0_2 = new androidx.work.impl.d;
            v0_2(this, v5, v6, v7_1, v8_1, p13, v1_0.toString());
            v12_2.post(v0_2);
            return;
        }
    }

    private static final void parseAsrResult$lambda$16(com.yunke.tingwuasr.TingwuAsrManager p9, String p10, String p11, kotlin.jvm.internal.Ref$LongRef p12, kotlin.jvm.internal.Ref$LongRef p13, boolean p14, String p15)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0 = p9.listener;
        if (v0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
            v0.onAsrResult(p10, p11, p12.element, p13.element, p14, p15);
        }
        return;
    }

    public static synthetic void q(com.yunke.tingwuasr.TingwuAsrManager p0, Exception p1)
    {
        com.yunke.tingwuasr.TingwuAsrManager.init$lambda$5$lambda$4(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.TingwuAsrManager.stop$lambda$9(p0);
        return;
    }

    private final void refundRestartQuota()
    {
        try {
            if ((this.restartHistory.isEmpty() ^ 1) != 0) {
                this.restartHistory.removeLast();
            }
        } catch (kotlin.Unit v1_4) {
            throw v1_4;
        }
        return;
    }

    private final void reportFatal(String p4, String p5)
    {
        this.clearReconnectState();
        this.mainHandler.post(new a0.e(this, p4, p5, 1));
        return;
    }

    private static final void reportFatal$lambda$27(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onAsrError(p1, p2);
        }
        return;
    }

    private final void restartDialog(long p14)
    {
        if (p14 == this.restartGeneration.get()) {
            if ((!this.isReleased) && ((!this.isStopping) && (this.isReconnecting))) {
                if (this.micCancelNeeded) {
                    try {
                        int v4_5 = this.nuiInstance;
                    } catch (int v4_6) {
                        StringBuilder v10_0 = v4_6.getMessage();
                        String v11_1 = new StringBuilder("restartDialog: cancelDialog error: ");
                        v11_1.append(v10_0);
                        v11_1.append(", exception=");
                        v11_1.append(v4_6);
                        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v11_1.toString());
                        int v4_8 = -1;
                        StringBuilder v10_2 = new StringBuilder("restartDialog: cancelDialog ret=");
                        v10_2.append(v4_8);
                        v10_2.append(" before startDialog (gen=");
                        v10_2.append(p14);
                        v10_2.append(")");
                        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuAsrManager", v10_2.toString());
                    }
                    if (v4_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
                        v4_5 = 0;
                    }
                    v4_8 = v4_5.cancelDialog();
                }
                try {
                    int v4_12 = this.nuiInstance;
                } catch (String v14_10) {
                    String v1_1 = v14_10.getMessage();
                    StringBuilder v2_1 = new StringBuilder("restartDialog error: ");
                    v2_1.append(v1_1);
                    v2_1.append(", exception=");
                    v2_1.append(v14_10);
                    com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v2_1.toString());
                    this.retryOrEscalate("NetworkError", g.j("自动重连异常：", v14_10.getMessage()), "重连失败重试");
                    return;
                }
                if (v4_12 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
                    v4_12 = 0;
                }
                v4_12.setParams(this.buildParams());
                this.firedGeneration = p14;
                int v4_14 = this.nuiInstance;
                if (v4_14 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
                    v4_14 = 0;
                }
                int v4_15 = v4_14.startDialog(com.alibaba.idst.nui.Constants$VadMode.TYPE_P2T, this.buildDialogParams());
                com.yunke.tingwuasr.sdk.TingwuLog v8_2 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                StringBuilder v9_5 = new StringBuilder("restartDialog result=");
                v9_5.append(v4_15);
                v9_5.append(" (gen=");
                v9_5.append(p14);
                v9_5.append(")");
                v8_2.i("TingwuAsrManager", v9_5.toString());
                if (v4_15 == 0) {
                    this.armReconnectWatchdog(p14);
                    return;
                } else {
                    String v14_7 = new StringBuilder("restartDialog failed: result=");
                    v14_7.append(v4_15);
                    v8_2.e("TingwuAsrManager", v14_7.toString());
                    String v14_9 = String.valueOf(v4_15);
                    String v15_8 = new StringBuilder("自动重连失败：startDialog 返回 ");
                    v15_8.append(v4_15);
                    this.retryOrEscalate(v14_9, v15_8.toString(), "重连失败重试");
                    return;
                }
            } else {
                String v15_2 = this.isReleased;
                boolean v0_1 = this.isStopping;
                String v1_3 = this.isReconnecting;
                StringBuilder v2_3 = new StringBuilder("restartDialog skipped: isReleased=");
                v2_3.append(v15_2);
                v2_3.append(", isStopping=");
                v2_3.append(v0_1);
                v2_3.append(", isReconnecting=");
                v2_3.append(v1_3);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v2_3.toString());
                this.refundRestartQuota();
                this.clearReconnectState();
                return;
            }
        } else {
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", g.o(g.u("restartDialog stale (gen=", p14, ", current="), this.restartGeneration.get(), "), skipped"));
            this.refundRestartQuota();
            return;
        }
    }

    private static final Thread restartScheduler$lambda$1(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "tingwu-restart-scheduler");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private final void retryOrEscalate(String p10, String p11, String p12)
    {
        this.firedGeneration = -1;
        if ((!this.isStopping) && (!this.isReleased)) {
            if (!this.tryConsumeRestartQuota()) {
                this.escalateToFatal(p10, p11);
            } else {
                com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$default(this, 15000, p12, 0, 0, 12, 0);
            }
            return;
        } else {
            this.clearReconnectState();
            return;
        }
    }

    public static synthetic void retryOrEscalate$default(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.retryOrEscalate(p1, p2, p3);
        return;
    }

    public static synthetic void s(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2, kotlin.jvm.internal.Ref$LongRef p3, kotlin.jvm.internal.Ref$LongRef p4, boolean p5, String p6)
    {
        com.yunke.tingwuasr.TingwuAsrManager.parseAsrResult$lambda$16(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private final void scheduleRestart(long p9, String p11, String p12, String p13)
    {
        java.util.concurrent.RejectedExecutionException v9_1;
        if (p9 > 0) {
            this.delayedRestartCount = (this.delayedRestartCount + 1);
            v9_1 = Math.min((p9 * ((long) this.delayedRestartCount)), 60000);
        } else {
            v9_1 = 0;
        }
        try {
            long v4_2 = this.restartHistory.size();
            StringBuilder v6_1 = new StringBuilder("Restartable error, auto-reconnecting in ");
            v6_1.append(v9_1);
            v6_1.append("ms (attempt ");
            v6_1.append(v4_2);
            v6_1.append("/3, Tingwu task unchanged)");
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v6_1.toString());
        } catch (java.util.concurrent.RejectedExecutionException v9_2) {
            throw v9_2;
        }
        if (p13 == null) {
            if (p11 == null) {
                if (v9_1 <= 0) {
                    p13 = "网络超时，正在自动重连";
                } else {
                    p13 = com.google.android.datatransport.runtime.a.g("网络切换冲突，", (v9_1 / ((long) 1000)), " 秒后自动重连");
                }
            } else {
                long v4_8 = (v9_1 / ((long) 1000));
                String v13_4 = new StringBuilder();
                v13_4.append(p11);
                v13_4.append("，");
                v13_4.append(v4_8);
                v13_4.append(" 秒后自动重连");
                p13 = v13_4.toString();
            }
        }
        this.mainHandler.post(new a0.e(this, p12, p13, 2));
        this.isReconnecting = 1;
        this.preserveAudioQueueOnOpen = 1;
        String v13_6 = new a0.d(this, this.restartGeneration.incrementAndGet(), 1);
        if (v9_1 > 0) {
            this.restartScheduler.schedule(v13_6, v9_1, java.util.concurrent.TimeUnit.MILLISECONDS);
        } else {
            try {
                v13_6.run();
            } catch (java.util.concurrent.RejectedExecutionException v9_3) {
                this.onRestartRejected("scheduler schedule", v9_3);
            }
        }
        return;
    }

    public static synthetic void scheduleRestart$default(com.yunke.tingwuasr.TingwuAsrManager p7, long p8, String p10, String p11, String p12, int p13, Object p14)
    {
        String v4;
        if ((p13 & 2) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        if ((p13 & 4) != 0) {
            p11 = "Warn.NetworkReconnecting";
        }
        String v6;
        if ((p13 & 8) == 0) {
            v6 = p12;
        } else {
            v6 = 0;
        }
        p7.scheduleRestart(p8, v4, p11, v6);
        return;
    }

    private static final void scheduleRestart$lambda$22(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v0_1 = p0.listener;
        if (v0_1 != null) {
            v0_1.onWarning(p1, p2);
        }
        return;
    }

    private static final void scheduleRestart$lambda$24(com.yunke.tingwuasr.TingwuAsrManager p3, long p4)
    {
        try {
            p3.executor.submit(new a0.d(p3, p4, 0));
        } catch (java.util.concurrent.RejectedExecutionException v4_1) {
            p3.onRestartRejected("executor submit", v4_1);
        }
        return;
    }

    private static final void scheduleRestart$lambda$24$lambda$23(com.yunke.tingwuasr.TingwuAsrManager p0, long p1)
    {
        p0.restartDialog(p1);
        return;
    }

    private static final void start$lambda$8(com.yunke.tingwuasr.TingwuAsrManager p7)
    {
        try {
            p7.sentenceCounter.set(0);
            int v3_0 = p7.nuiInstance;
            a0.b v4_0 = 0;
        } catch (android.os.Handler v1_2) {
            a0.b v4_2 = v1_2.getMessage();
            StringBuilder v5_4 = new StringBuilder("start error: ");
            v5_4.append(v4_2);
            v5_4.append(", exception=");
            v5_4.append(v1_2);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v5_4.toString());
            p7.mainHandler.post(new a0.c(p7, v1_2, 1));
            return;
        }
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
            v3_0 = 0;
        }
        v3_0.setParams(p7.buildParams());
        int v3_1 = p7.nuiInstance;
        if (v3_1 != 0) {
            v4_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
        }
        int v3_3 = v4_0.startDialog(com.alibaba.idst.nui.Constants$VadMode.TYPE_P2T, p7.buildDialogParams());
        StringBuilder v5_2 = new StringBuilder("startDialog result=");
        v5_2.append(v3_3);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuAsrManager", v5_2.toString());
        if (v3_3 == 0) {
            return;
        } else {
            p7.mainHandler.post(new a0.b(p7, v3_3, 1));
            return;
        }
    }

    private static final void start$lambda$8$lambda$6(com.yunke.tingwuasr.TingwuAsrManager p1, int p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v1_1 = p1.listener;
        if (v1_1 != null) {
            v1_1.onAsrError(String.valueOf(p2), "开始识别失败");
        }
        return;
    }

    private static final void start$lambda$8$lambda$7(com.yunke.tingwuasr.TingwuAsrManager p1, Exception p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener v1_1 = p1.listener;
        if (v1_1 != null) {
            String v2_1 = p2.getMessage();
            if (v2_1 == null) {
                v2_1 = "开始识别异常";
            }
            v1_1.onAsrError("-1", v2_1);
        }
        return;
    }

    private static final void stop$lambda$9(com.yunke.tingwuasr.TingwuAsrManager p12)
    {
        if (!p12.isReleased) {
            int v4_3 = p12.sentenceCounter.get();
            String v5_0 = new StringBuilder("stop: calling stopDialog, current sentenceCounter=");
            v5_0.append(v4_3);
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuAsrManager", v5_0.toString());
            p12.isRecording = 0;
            String v3_2 = new java.util.concurrent.CountDownLatch(1);
            p12.stopLatch = v3_2;
            com.yunke.tingwuasr.sdk.TingwuLog v6_1 = 0;
            try {
                String v7_0 = p12.nuiInstance;
            } catch (String v7_1) {
                long v9_0 = v7_1.getMessage();
                StringBuilder v10_1 = new StringBuilder("stopDialog error: ");
                v10_1.append(v9_0);
                v10_1.append(", exception=");
                v10_1.append(v7_1);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v10_1.toString());
                String v7_3 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
                v7_3.d("TingwuAsrManager", "stop: waiting for transcriber complete...");
                try {
                    String v3_4 = v3_2.await(3, java.util.concurrent.TimeUnit.SECONDS);
                    String v8_4 = new StringBuilder("stop: wait completed=");
                    v8_4.append(v3_4);
                    v7_3.d("TingwuAsrManager", v8_4.toString());
                } catch (com.yunke.tingwuasr.sdk.TingwuLog v2_2) {
                    String v7_5 = new StringBuilder("stop: wait interrupted, exception=");
                    v7_5.append(v2_2);
                    com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v7_5.toString());
                }
                p12.stopLatch = 0;
                if (!p12.isReleased) {
                    com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.d("TingwuAsrManager", "stop: calling release");
                    try {
                        com.yunke.tingwuasr.sdk.TingwuLog v2_6 = p12.nuiInstance;
                    } catch (java.util.concurrent.ScheduledExecutorService v0_1) {
                        String v3_8 = v0_1.getMessage();
                        com.yunke.tingwuasr.sdk.TingwuLog v6_3 = new StringBuilder("release error: ");
                        v6_3.append(v3_8);
                        v6_3.append(", exception=");
                        v6_3.append(v0_1);
                        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuAsrManager", v6_3.toString());
                        p12.isReleased = 1;
                        p12.restartScheduler.shutdownNow();
                        p12.executor.shutdown();
                        return;
                    }
                    if (v2_6 != null) {
                        v6_1 = v2_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
                    }
                    v6_1.release();
                    p12.isReleased = 1;
                    p12.restartScheduler.shutdownNow();
                    p12.executor.shutdown();
                    return;
                } else {
                    return;
                }
            }
            if (v7_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("nuiInstance");
                v7_0 = 0;
            }
            v7_0.stopDialog();
        } else {
            return;
        }
    }

    public static synthetic void t(com.yunke.tingwuasr.TingwuAsrManager p0, String p1, String p2)
    {
        com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$lambda$22(p0, p1, p2);
        return;
    }

    private final boolean tryConsumeRestartQuota()
    {
        Long v0_0 = android.os.SystemClock.elapsedRealtime();
        try {
            while (((this.restartHistory.isEmpty() ^ 1) != 0) && ((v0_0 - ((Number) this.restartHistory.first()).longValue()) > 600000)) {
                this.restartHistory.removeFirst();
            }
        } catch (Long v0_3) {
            throw v0_3;
        }
        if (this.restartHistory.size() < 3) {
            this.restartHistory.addLast(Long.valueOf(v0_0));
            return 1;
        } else {
            return 0;
        }
    }

    public final void feedAudio(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if ((this.isRecording) || (this.isReconnecting)) {
            this.audioQueue.offer(p2);
            return;
        } else {
            return;
        }
    }

    public final com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener getListener()
    {
        return this.listener;
    }

    public final void init(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "meetingUrl");
        this.meetingUrl = p4;
        a0.a v4_2 = android.provider.Settings$Secure.getString(p3.getContentResolver(), "android_id");
        if (v4_2 == null) {
            v4_2 = g.C(android.os.Build.BRAND, "_", android.os.Build.MODEL);
        }
        this.deviceId = v4_2;
        this.workspace = this.getWorkspacePath(p3);
        new java.io.File(this.workspace).mkdirs();
        this.copyAssets(p3);
        this.executor.submit(new a0.a(this, 0));
        return;
    }

    public void onNuiAudioRMSChanged(float p3)
    {
        this.mainHandler.post(new a0.f(this, p3));
        return;
    }

    public void onNuiAudioStateChanged(com.alibaba.idst.nui.Constants$AudioState p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "state");
        int v1_3 = new StringBuilder("onNuiAudioStateChanged state=");
        v1_3.append(p4);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.v("TingwuAsrManager", v1_3.toString());
        android.os.Handler v4_2 = com.yunke.tingwuasr.TingwuAsrManager$WhenMappings.$EnumSwitchMapping$1[p4.ordinal()];
        if (v4_2 == 1) {
            if (!this.preserveAudioQueueOnOpen) {
                this.audioQueue.clear();
            } else {
                this.preserveAudioQueueOnOpen = 0;
            }
            this.isRecording = 1;
            if (this.isReconnecting) {
                this.markReconnectSucceeded("STATE_OPEN");
            }
            this.mainHandler.post(new a0.a(this, 5));
        } else {
            if (v4_2 == 2) {
                this.isRecording = 0;
            } else {
                if (v4_2 == 3) {
                    this.isRecording = 0;
                }
            }
        }
        return;
    }

    public void onNuiEventCallback(com.alibaba.idst.nui.Constants$NuiEvent p13, int p14, int p15, com.alibaba.idst.nui.KwsResult p16, com.alibaba.idst.nui.AsrResult p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "event");
        int v4_3 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
        int v5_0 = Thread.currentThread().getName();
        int v6_1 = new StringBuilder("onNuiEventCallback event=");
        v6_1.append(p13);
        v6_1.append(" resultCode=");
        v6_1.append(p14);
        v6_1.append(" thread=");
        v6_1.append(v5_0);
        v4_3.d("TingwuAsrManager", v6_1.toString());
        int v5_1 = 0;
        int v7_1 = 0;
        int v8_1 = 1;
        switch (com.yunke.tingwuasr.TingwuAsrManager$WhenMappings.$EnumSwitchMapping$0[p13.ordinal()]) {
            case 1:
                com.yunke.tingwuasr.TingwuAsrManager v1_14;
                String v0_42 = "";
                if (p17 == null) {
                    v1_14 = "";
                } else {
                    v1_14 = p17.allResponse;
                    if (v1_14 == null) {
                    }
                }
                try {
                    com.yunke.tingwuasr.TingwuAsrManager v1_16 = new org.json.JSONObject(v1_14).optJSONObject("header");
                } catch (String v0_44) {
                    String v0_45 = v0_44.getMessage();
                    String v2_20 = new StringBuilder("Failed to parse stream task_id: ");
                    v2_20.append(v0_45);
                    com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuAsrManager", v2_20.toString());
                    if (!this.isReconnecting) {
                    } else {
                        this.markReconnectSucceeded(g.j("TRANSCRIBER_STARTED, new stream task_id=", this.currentStreamTaskId));
                    }
                }
                if (v1_16 != null) {
                    com.yunke.tingwuasr.TingwuAsrManager v1_17 = v1_16.optString("task_id", "");
                    if (v1_17 != null) {
                        v0_42 = v1_17;
                    } else {
                    }
                }
                if ((kotlin.text.StringsKt.isBlank(v0_42) ^ 1) == 0) {
                } else {
                    this.currentStreamTaskId = v0_42;
                    v4_3.i("TingwuAsrManager", "Got stream task_id: ".concat(v0_42));
                }
                break;
            case 2:
                String v0_37 = this.currentStreamTaskId;
                com.yunke.tingwuasr.TingwuAsrManager v1_10 = this.sentenceCounter.get();
                String v2_10 = new StringBuilder("transcriber complete, lastStreamTaskId=");
                v2_10.append(v0_37);
                v2_10.append("_");
                v2_10.append(v1_10);
                v4_3.d("TingwuAsrManager", v2_10.toString());
                com.yunke.tingwuasr.TingwuAsrManager v1_12 = this.currentStreamTaskId;
                String v2_12 = this.sentenceCounter.get();
                String v3_3 = new StringBuilder();
                v3_3.append(v1_12);
                v3_3.append("_");
                v3_3.append(v2_12);
                this.mainHandler.post(new androidx.constraintlayout.motion.widget.a(this, v3_3.toString(), 29));
                String v0_41 = this.stopLatch;
                if (v0_41 == null) {
                } else {
                    v0_41.countDown();
                }
                break;
            case 3:
                this.sentenceCounter.incrementAndGet();
                this.mainHandler.post(new a0.a(this, 3));
                break;
            case 4:
                if (this.isReconnecting) {
                    this.markReconnectSucceeded("ASR partial result");
                }
                if (p17 != null) {
                    v5_1 = p17.asrResult;
                }
                if ((v5_1 != 0) && (v5_1.length() != 0)) {
                    v8_1 = 0;
                }
                if (v8_1 != 0) {
                } else {
                    this.parseAsrResult(v5_1, 0);
                }
                break;
            case 5:
                if (this.isReconnecting) {
                    this.markReconnectSucceeded("ASR sentence end");
                }
                if (p17 != null) {
                    v5_1 = p17.asrResult;
                }
                this.mainHandler.post(new a0.a(this, 4));
                if ((v5_1 == 0) || (v5_1.length() == 0)) {
                    v7_1 = 1;
                }
                if (v7_1 != 0) {
                } else {
                    String v0_30 = new StringBuilder("Final ASR result: ");
                    v0_30.append(v5_1);
                    v4_3.d("TingwuAsrManager", v0_30.toString());
                    this.parseAsrResult(v5_1, 1);
                }
                break;
            case 6:
                String v0_1;
                if (p17 == null) {
                    if (p17 == null) {
                        v0_1 = 0;
                    } else {
                        v0_1 = p17.allResponse;
                    }
                    if (v0_1 == null) {
                        v0_1 = "ASR 错误";
                    }
                } else {
                    v0_1 = p17.asrResult;
                    if (v0_1 == null) {
                    }
                }
                String v3_0 = v0_1;
                String v0_3 = new StringBuilder("ASR error: resultCode=");
                v0_3.append(p14);
                v0_3.append(", msg=");
                v0_3.append(v3_0);
                v4_3.e("TingwuAsrManager", v0_3.toString());
                if ((!this.isStopping) && (!this.isReleased)) {
                    String v0_9 = ((Long) com.yunke.tingwuasr.TingwuAsrManager.RESTARTABLE_ERROR_DELAYS.get(Integer.valueOf(p14)));
                    if ((v0_9 == null) && (this.isIdleTimeoutError(p14, p17))) {
                        v7_1 = 1;
                    }
                    if (v0_9 != null) {
                        v5_1 = v0_9;
                    } else {
                        if (v7_1 != 0) {
                            v5_1 = Long.valueOf(0);
                        }
                    }
                    if (v7_1 != 0) {
                        this.freezeRestartChain = 1;
                    }
                    if (v5_1 != 0) {
                        if (this.isReconnecting) {
                            if (this.firedGeneration == this.restartGeneration.get()) {
                                String v0_14 = new StringBuilder("Restart attempt rejected (error ");
                                v0_14.append(p14);
                                v0_14.append("), backing off and retrying");
                                v4_3.w("TingwuAsrManager", v0_14.toString());
                                com.yunke.tingwuasr.TingwuAsrManager.retryOrEscalate$default(this, String.valueOf(p14), v3_0, 0, 4, 0);
                            } else {
                                String v0_17 = new StringBuilder("Restartable error ");
                                v0_17.append(p14);
                                v0_17.append(" ignored: restart scheduled but not fired yet");
                                v4_3.w("TingwuAsrManager", v0_17.toString());
                            }
                        } else {
                            if (!this.tryConsumeRestartQuota()) {
                                this.escalateToFatal(String.valueOf(p14), v3_0);
                            } else {
                                com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$default(this, v5_1.longValue(), 0, 0, 0, 14, 0);
                            }
                        }
                    } else {
                        this.reportFatal(String.valueOf(p14), v3_0);
                    }
                } else {
                    this.clearReconnectState();
                    String v0_23 = new StringBuilder("Error suppressed (stopping/released): resultCode=");
                    v0_23.append(p14);
                    v4_3.d("TingwuAsrManager", v0_23.toString());
                }
                break;
            case 7:
                if ((!this.isStopping) && (!this.isReleased)) {
                    v4_3.e("TingwuAsrManager", "MIC error: 2s no audio data received, trying auto-restart");
                    this.freezeRestartChain = 1;
                    this.micCancelNeeded = 1;
                    if (this.isReconnecting) {
                        if (this.firedGeneration == this.restartGeneration.get()) {
                            v4_3.w("TingwuAsrManager", "MIC error after restart fired, backing off and retrying");
                            this.retryOrEscalate("-2", "MIC 恢复失败：仍无音频数据", "MIC 恢复失败重试");
                        } else {
                            v4_3.w("TingwuAsrManager", com.google.android.datatransport.runtime.a.g("MIC error during pending restart (gen=", this.restartGeneration.get(), "), cancel will precede start"));
                        }
                    } else {
                        if (!this.tryConsumeRestartQuota()) {
                            this.escalateToFatal("-2", "麦克风错误：连续 2 秒未收到音频数据，自动恢复次数超限（应用可能被系统冻结或后台录音受限），请检查录音权限或是否被其他应用占用");
                        } else {
                            com.yunke.tingwuasr.TingwuAsrManager.scheduleRestart$default(this, 0, 0, "Warn.MicRestarting", "音频中断，正在自动恢复识别会话", 2, 0);
                        }
                    }
                } else {
                    this.clearReconnectState();
                    v4_3.d("TingwuAsrManager", "MIC error suppressed (stopping/released)");
                }
                break;
            case 8:
                String v3_7;
                String v0_52 = new StringBuilder("ASR warn: resultCode=");
                v0_52.append(p14);
                v4_3.w("TingwuAsrManager", v0_52.toString());
                if ((p14 == 240066) || (p14 == 240076)) {
                    v3_7 = "Warn.NetworkReconnecting";
                } else {
                    v3_7 = "Warn.Unknown";
                }
                if ((p14 == 240066) || (p14 == 240076)) {
                    String v0_55 = "网络异常，SDK 正在尝试重连";
                } else {
                    v0_55 = g.h("未知警告 (NUI SDK code: ", p14, ")");
                }
                this.mainHandler.post(new a0.e(this, v3_7, v0_55, 0));
                break;
            default:
        }
        return;
    }

    public void onNuiLogTrackCallback(com.alibaba.idst.nui.Constants$LogLevel p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "level");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "log");
        String v0_3 = new StringBuilder("[SDK] ");
        v0_3.append(p4);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.v("TingwuAsrManager", v0_3.toString());
        return;
    }

    public int onNuiNeedAudioData(byte[] p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "buffer");
        int v1 = 0;
        while ((v1 < p8) && (this.isRecording)) {
            byte[] v2_1 = ((byte[]) this.audioQueue.poll(200, java.util.concurrent.TimeUnit.MILLISECONDS));
            if (v2_1 == null) {
                break;
            }
            int v3_1 = Math.min(v2_1.length, (p8 - v1));
            System.arraycopy(v2_1, 0, p7, v1, v3_1);
            v1 += v3_1;
            if (v3_1 < v2_1.length) {
                this.audioQueue.put(kotlin.collections.ArraysKt.copyOfRange(v2_1, v3_1, v2_1.length));
            }
        }
        return v1;
    }

    public void onNuiVprEventCallback(com.alibaba.idst.nui.Constants$NuiVprEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        String v1_1 = new StringBuilder("onNuiVprEventCallback event=");
        v1_1.append(p4);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.v("TingwuAsrManager", v1_1.toString());
        return;
    }

    public final void setListener(com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener p1)
    {
        this.listener = p1;
        return;
    }

    public final void start()
    {
        this.clearReconnectState();
        this.executor.submit(new a0.a(this, 1));
        return;
    }

    public final void stop()
    {
        this.isStopping = 1;
        this.clearReconnectState();
        this.executor.submit(new a0.a(this, 2));
        return;
    }
}
