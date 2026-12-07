package com.yunke.tingwuasr.sdk;
public final class TingwuSdk {
    public static final com.yunke.tingwuasr.sdk.TingwuSdk INSTANCE = None;
    private static final String TAG = "TingwuSdk";
    private static com.yunke.tingwuasr.TingwuAsrManager asrManager;
    private static String cachedAccessKeyId;
    private static String cachedAccessKeySecret;
    private static String cachedAppKey;
    private static com.yunke.tingwuasr.sdk.TingwuConfig config;
    private static android.content.Context context;
    private static volatile String currentTaskId;
    private static final java.util.concurrent.atomic.AtomicBoolean isStarted;
    private static com.yunke.tingwuasr.sdk.TingwuListener listener;
    private static com.yunke.tingwuasr.sdk.TingwuPhraseManager phraseManager;
    private static kotlinx.coroutines.CoroutineScope scope;
    private static volatile boolean suppressStaleComplete;

    public static TingwuSdk()
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE = new com.yunke.tingwuasr.sdk.TingwuSdk();
        com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId = "";
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeyId = "";
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeySecret = "";
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAppKey = "";
        com.yunke.tingwuasr.sdk.TingwuSdk.isStarted = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private TingwuSdk()
    {
        return;
    }

    public static final synthetic String access$getCachedAccessKeyId$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeyId;
    }

    public static final synthetic String access$getCachedAccessKeySecret$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeySecret;
    }

    public static final synthetic String access$getCachedAppKey$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.cachedAppKey;
    }

    public static final synthetic String access$getCurrentTaskId$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId;
    }

    public static final synthetic com.yunke.tingwuasr.sdk.TingwuListener access$getListener$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.listener;
    }

    public static final synthetic boolean access$getSuppressStaleComplete$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.suppressStaleComplete;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean access$isStarted$p()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.isStarted;
    }

    public static final synthetic void access$prepareForRebuild(com.yunke.tingwuasr.sdk.TingwuSdk p0)
    {
        p0.prepareForRebuild();
        return;
    }

    public static final synthetic void access$setAsrManager$p(com.yunke.tingwuasr.TingwuAsrManager p0)
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.asrManager = p0;
        return;
    }

    public static final synthetic void access$setCurrentTaskId$p(String p0)
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId = p0;
        return;
    }

    public static final synthetic void access$setListener$p(com.yunke.tingwuasr.sdk.TingwuListener p0)
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.listener = p0;
        return;
    }

    public static final synthetic void access$setSuppressStaleComplete$p(boolean p0)
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.suppressStaleComplete = p0;
        return;
    }

    private final void prepareForRebuild()
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.isStarted.set(0);
        com.yunke.tingwuasr.sdk.TingwuSdk.suppressStaleComplete = 1;
        String v1_5 = com.yunke.tingwuasr.sdk.TingwuSdk.asrManager;
        com.yunke.tingwuasr.sdk.TingwuSdk.asrManager = 0;
        String v3 = com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId;
        com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId = "";
        if (v1_5 != null) {
            try {
                v1_5.stop();
            } catch (String v1_1) {
                String v1_2 = v1_1.getMessage();
                int v5_1 = new StringBuilder("dead session stop failed: ");
                v5_1.append(v1_2);
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuSdk", v5_1.toString());
            }
        }
        if ((1 ^ kotlin.text.StringsKt.isBlank(v3)) != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.tingwuasr.sdk.TingwuSdk$prepareForRebuild$1(v3, 0), 3, 0);
        }
        return;
    }

    public final void feedAudio(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.tingwuasr.TingwuAsrManager v0_1 = com.yunke.tingwuasr.sdk.TingwuSdk.asrManager;
        if (v0_1 != null) {
            v0_1.feedAudio(p2);
        }
        return;
    }

    public final com.yunke.tingwuasr.sdk.TingwuPhraseManager getPhraseManager()
    {
        return com.yunke.tingwuasr.sdk.TingwuSdk.phraseManager;
    }

    public final void init(android.content.Context p5, com.yunke.tingwuasr.sdk.TingwuConfig p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "config");
        if (com.yunke.tingwuasr.sdk.TingwuSdk.scope != null) {
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuSdk", "SDK already initialized, cleaning up first");
            com.yunke.tingwuasr.sdk.TingwuSdk.suppressStaleComplete = 1;
            this.stop();
        }
        com.yunke.tingwuasr.sdk.TingwuSdk.context = p5.getApplicationContext();
        com.yunke.tingwuasr.sdk.TingwuSdk.config = p6;
        com.yunke.tingwuasr.sdk.TingwuSdk.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()));
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeyId = com.yunke.tingwuasr.sdk.NativeCredentials.getAccessKeyId();
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeySecret = com.yunke.tingwuasr.sdk.NativeCredentials.getAccessKeySecret();
        com.yunke.tingwuasr.sdk.TingwuSdk.cachedAppKey = com.yunke.tingwuasr.sdk.NativeCredentials.getAppKey();
        com.yunke.tingwuasr.sdk.TingwuSdk.phraseManager = new com.yunke.tingwuasr.sdk.TingwuPhraseManager(com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeyId, com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeySecret);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", "SDK initialized");
        return;
    }

    public final void setListener(com.yunke.tingwuasr.sdk.TingwuListener p1)
    {
        com.yunke.tingwuasr.sdk.TingwuSdk.listener = p1;
        return;
    }

    public final void start()
    {
        com.yunke.tingwuasr.sdk.TingwuLog v0_0 = com.yunke.tingwuasr.sdk.TingwuSdk.context;
        if (v0_0 != null) {
            kotlinx.coroutines.CoroutineScope v3_1 = com.yunke.tingwuasr.sdk.TingwuSdk.config;
            if (v3_1 != null) {
                int v4_1 = com.yunke.tingwuasr.sdk.TingwuSdk.scope;
                if (v4_1 != 0) {
                    if (com.yunke.tingwuasr.sdk.TingwuSdk.isStarted.compareAndSet(0, 1)) {
                        kotlinx.coroutines.BuildersKt.launch$default(v4_1, 0, 0, new com.yunke.tingwuasr.sdk.TingwuSdk$start$1(v3_1, v0_0, 0), 3, 0);
                        return;
                    } else {
                        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.w("TingwuSdk", "Already started, ignoring");
                        return;
                    }
                } else {
                    com.yunke.tingwuasr.sdk.TingwuLog v0_2 = com.yunke.tingwuasr.sdk.TingwuSdk.listener;
                    if (v0_2 != null) {
                        v0_2.onError("-1", "SDK 未初始化，请先调用 init()");
                    }
                    return;
                }
            } else {
                com.yunke.tingwuasr.sdk.TingwuLog v0_3 = com.yunke.tingwuasr.sdk.TingwuSdk.listener;
                if (v0_3 != null) {
                    v0_3.onError("-1", "SDK 未初始化，请先调用 init()");
                }
                return;
            }
        } else {
            com.yunke.tingwuasr.sdk.TingwuLog v0_4 = com.yunke.tingwuasr.sdk.TingwuSdk.listener;
            if (v0_4 != null) {
                v0_4.onError("-1", "SDK 未初始化，请先调用 init()");
            }
            return;
        }
    }

    public final void stop()
    {
        if (com.yunke.tingwuasr.sdk.TingwuSdk.isStarted.compareAndSet(1, 0)) {
            com.yunke.tingwuasr.sdk.TingwuLog v0_5 = com.yunke.tingwuasr.sdk.TingwuSdk.asrManager;
            if (v0_5 != null) {
                v0_5.stop();
            }
            com.yunke.tingwuasr.sdk.TingwuLog v0_6 = com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId;
            if ((kotlin.text.StringsKt.isBlank(v0_6) ^ 1) != 0) {
                kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.tingwuasr.sdk.TingwuSdk$stop$1(v0_6, 0), 3, 0);
            }
            com.yunke.tingwuasr.sdk.TingwuSdk.asrManager = 0;
            com.yunke.tingwuasr.sdk.TingwuLog v0_1 = com.yunke.tingwuasr.sdk.TingwuSdk.scope;
            if (v0_1 != null) {
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(v0_1, 0, 1, 0);
            }
            com.yunke.tingwuasr.sdk.TingwuSdk.scope = 0;
            com.yunke.tingwuasr.sdk.TingwuSdk.context = 0;
            com.yunke.tingwuasr.sdk.TingwuSdk.config = 0;
            com.yunke.tingwuasr.sdk.TingwuSdk.phraseManager = 0;
            com.yunke.tingwuasr.sdk.TingwuSdk.currentTaskId = "";
            com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeyId = "";
            com.yunke.tingwuasr.sdk.TingwuSdk.cachedAccessKeySecret = "";
            com.yunke.tingwuasr.sdk.TingwuSdk.cachedAppKey = "";
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", "SDK stopped and released");
            return;
        } else {
            return;
        }
    }
}
