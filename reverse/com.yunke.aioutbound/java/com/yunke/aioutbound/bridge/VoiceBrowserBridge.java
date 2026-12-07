package com.yunke.aioutbound.bridge;
public final class VoiceBrowserBridge {
    public static final com.yunke.aioutbound.bridge.VoiceBrowserBridge a;
    public static final kotlinx.coroutines.CoroutineScope b;
    public static volatile boolean c;

    static VoiceBrowserBridge()
    {
        com.yunke.aioutbound.bridge.VoiceBrowserBridge.a = new com.yunke.aioutbound.bridge.VoiceBrowserBridge();
        com.yunke.aioutbound.bridge.VoiceBrowserBridge.b = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        return;
    }

    private VoiceBrowserBridge()
    {
        return;
    }

    public static void a()
    {
        android.util.Log.d("VoiceBrowserBridge", "onRagTTSStart: disabling audio discard for RAG playback");
        com.yunke.aioutbound.bridge.VoiceBrowserBridge.c = 0;
        return;
    }
}
