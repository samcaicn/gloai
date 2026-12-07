package com.yunke.audio.hook;
public interface IAudioHookProxyService implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.audio.hook.IAudioHookProxyService";

    public abstract void registerHookListener(com.yunke.audio.hook.IHookAudioListener p0);

    public abstract void unRegisterHookListener(com.yunke.audio.hook.IHookAudioListener p0);
}
