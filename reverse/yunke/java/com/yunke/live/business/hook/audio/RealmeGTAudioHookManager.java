package com.yunke.live.business.hook.audio;
public final class RealmeGTAudioHookManager extends com.yunke.live.business.hook.audio.AudioHookManager implements com.yunke.audio.hook.AudioFSHookManagerProxy$ServiceConnectionCallback {
    private final android.content.Context context;
    private final String deviceType;
    private final java.util.concurrent.atomic.AtomicBoolean reg;

    public RealmeGTAudioHookManager()
    {
        this.deviceType = "RealmeGT";
        this.reg = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.audio.hook.AudioFSHookManagerProxy v0_5 = com.yunke.base.YKAppContext.Companion.getContext();
        this.context = v0_5;
        com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().initialize(v0_5);
        com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().setServiceConnectionCallback(this);
        return;
    }

    private final void registerHookListenerOrConnect()
    {
        if (this.getHookAudioListener() != null) {
            if (!com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().isServiceConnected()) {
                com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().connectService();
                return;
            } else {
                if (this.reg.compareAndSet(0, 1)) {
                    com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().registerHookListener(this.getHookAudioListener());
                }
                return;
            }
        } else {
            this.reg.set(0);
            return;
        }
    }

    public String getDeviceType()
    {
        return this.deviceType;
    }

    public void onServiceConnected()
    {
        if ((this.getHookAudioListener() != null) && (this.reg.compareAndSet(0, 1))) {
            com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().registerHookListener(this.getHookAudioListener());
        }
        return;
    }

    public void onServiceConnectionFailed(String p1)
    {
        this.reg.set(0);
        return;
    }

    public void onServiceDisconnected()
    {
        this.registerHookListenerOrConnect();
        return;
    }

    public void registerHookListener(android.content.Context p2, android.hardware.HookAudioListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hookAudioListener");
        this.setHookAudioListener(p3);
        if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
            this.registerHookListenerOrConnect();
            return;
        } else {
            return;
        }
    }

    public void unRegisterHookListener(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.setHookAudioListener(0);
        this.reg.set(0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.getInstance().disconnectService();
        return;
    }
}
