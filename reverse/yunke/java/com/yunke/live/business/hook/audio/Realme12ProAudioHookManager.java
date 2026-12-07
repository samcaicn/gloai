package com.yunke.live.business.hook.audio;
public final class Realme12ProAudioHookManager extends com.yunke.live.business.hook.audio.AudioHookManager {
    private final String deviceType;

    public Realme12ProAudioHookManager()
    {
        this.deviceType = "Realme12Pro";
        return;
    }

    public String getDeviceType()
    {
        return this.deviceType;
    }

    public void registerHookListener(android.content.Context p2, android.hardware.HookAudioListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hookAudioListener");
        this.setHookAudioListener(p3);
        android.hardware.RealmeAudioFSHookManager.getInstance().registerHookListener(p2.getApplicationContext(), p3);
        return;
    }

    public void unRegisterHookListener(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.setHookAudioListener(0);
        android.hardware.RealmeAudioFSHookManager.getInstance().unRegisterHookListener();
        return;
    }
}
