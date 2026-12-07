package com.yunke.api.live;
public final class YKAudioHandleManager implements android.hardware.HookAudioListener {
    public static final com.yunke.api.live.YKAudioHandleManager$Companion Companion;
    public static final com.yunke.api.live.YKAudioHandleManager b;
    public android.hardware.HookAudioListener a;

    static YKAudioHandleManager()
    {
        com.yunke.api.live.YKAudioHandleManager.Companion = new com.yunke.api.live.YKAudioHandleManager$Companion(0);
        com.yunke.api.live.YKAudioHandleManager.b = com.yunke.api.live.YKAudioHandleManager$a.a.a();
        return;
    }

    public YKAudioHandleManager()
    {
        return;
    }

    public static final synthetic com.yunke.api.live.YKAudioHandleManager a()
    {
        return com.yunke.api.live.YKAudioHandleManager.b;
    }

    public final void b(android.content.Context p2, android.hardware.HookAudioListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hookAudioListener");
        this.a = p3;
        return;
    }

    public final void c(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = 0;
        return;
    }

    public void hookProcessRecordBuffer(int p2, byte[] p3, int p4)
    {
        android.hardware.HookAudioListener v1_1 = this.a;
        if (v1_1 != null) {
            v1_1.hookProcessRecordBuffer(p2, p3, p4, 1065353216);
        }
        return;
    }

    public void hookProcessRecordBuffer(int p1, byte[] p2, int p3, float p4)
    {
        android.hardware.HookAudioListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookProcessRecordBuffer(p1, p2, p3, p4);
        }
        return;
    }

    public void hookStartRecord(int p1, int p2, int p3, int p4)
    {
        android.hardware.HookAudioListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookStartRecord(p1, p2, p3, p4);
        }
        return;
    }

    public void hookStopRecord(int p1)
    {
        android.hardware.HookAudioListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookStopRecord(p1);
        }
        return;
    }
}
