package com.yunke.live.business.hook.audio;
public final class AudioHookManagerWrapper {
    public static final com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Companion Companion;
    private static final com.yunke.live.business.hook.audio.AudioHookManagerWrapper instance;
    private com.yunke.live.business.hook.audio.AudioHookManager device;

    static AudioHookManagerWrapper()
    {
        com.yunke.live.business.hook.audio.AudioHookManagerWrapper.Companion = new com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Companion(0);
        com.yunke.live.business.hook.audio.AudioHookManagerWrapper.instance = com.yunke.live.business.hook.audio.AudioHookManagerWrapper$Holder.INSTANCE.getInstance();
        return;
    }

    private AudioHookManagerWrapper()
    {
        return;
    }

    public synthetic AudioHookManagerWrapper(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.live.business.hook.audio.AudioHookManagerWrapper access$getInstance$cp()
    {
        return com.yunke.live.business.hook.audio.AudioHookManagerWrapper.instance;
    }

    public static final com.yunke.live.business.hook.audio.AudioHookManager createDeviceManager()
    {
        return com.yunke.live.business.hook.audio.AudioHookManagerWrapper.Companion.createDeviceManager();
    }

    public final void registerHookListener(android.content.Context p3, android.hardware.HookAudioListener p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "hookAudioListener");
        try {
            if (this.device == null) {
                this.device = com.yunke.live.business.hook.audio.AudioHookManagerWrapper.Companion.createDeviceManager();
            }
        } catch (com.yunke.live.business.hook.audio.AudioHookManager v2_2) {
            String v4_1 = v2_2.getMessage();
            com.yunke.live.business.hook.audio.AudioHookManager v0_2 = new StringBuilder();
            v0_2.append("注册Hook监听器失败: ");
            v0_2.append(v4_1);
            com.yunke.live.business.hook.audio.AudioHookManager v0_5 = new Object[0];
            timber.log.Timber.a.t(v2_2, v0_2.toString(), v0_5);
            return;
        }
        com.yunke.live.business.hook.audio.AudioHookManager v2_1 = this.device;
        if (v2_1 != null) {
            v2_1.registerHookListener(p3, p4);
        }
        return;
    }

    public final void unRegisterHookListener(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            String v0_2 = this.device;
        } catch (Throwable v3_1) {
            String v0_3 = v3_1.getMessage();
            Object[] v1_0 = new StringBuilder();
            v1_0.append("取消注册Hook监听器失败: ");
            v1_0.append(v0_3);
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v3_1, v1_0.toString(), v1_2);
            return;
        }
        if (v0_2 != null) {
            v0_2.unRegisterHookListener(p4);
        }
        this.device = 0;
        return;
    }
}
