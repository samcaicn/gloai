package com.yunke.live.business.hook.audio;
public final synthetic class a implements android.os.Handler$Callback {
    public final synthetic com.yunke.live.business.hook.audio.AudioPCMHookManager a;

    public synthetic a(com.yunke.live.business.hook.audio.AudioPCMHookManager p1)
    {
        this.a = p1;
        return;
    }

    public final boolean handleMessage(android.os.Message p1)
    {
        return com.yunke.live.business.hook.audio.AudioPCMHookManager.a(this.a, p1);
    }
}
