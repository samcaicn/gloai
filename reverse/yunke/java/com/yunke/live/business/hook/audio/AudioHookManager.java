package com.yunke.live.business.hook.audio;
public abstract class AudioHookManager {
    public static final com.yunke.live.business.hook.audio.AudioHookManager$Companion Companion;
    private android.hardware.HookAudioListener hookAudioListener;

    static AudioHookManager()
    {
        com.yunke.live.business.hook.audio.AudioHookManager.Companion = new com.yunke.live.business.hook.audio.AudioHookManager$Companion(0);
        return;
    }

    public AudioHookManager()
    {
        return;
    }

    public abstract String getDeviceType();

    public final android.hardware.HookAudioListener getHookAudioListener()
    {
        return this.hookAudioListener;
    }

    public abstract void registerHookListener(android.content.Context p0, android.hardware.HookAudioListener p1);

    public final void setHookAudioListener(android.hardware.HookAudioListener p1)
    {
        this.hookAudioListener = p1;
        return;
    }

    public abstract void unRegisterHookListener(android.content.Context p0);
}
