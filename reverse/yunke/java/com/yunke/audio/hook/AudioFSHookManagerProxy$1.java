package com.yunke.audio.hook;
 class AudioFSHookManagerProxy$1 implements android.content.ServiceConnection {
    final synthetic com.yunke.audio.hook.AudioFSHookManagerProxy this$0;

    public AudioFSHookManagerProxy$1(com.yunke.audio.hook.AudioFSHookManagerProxy p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onServiceConnected(android.content.ComponentName p4, android.os.IBinder p5)
    {
        int v0_2 = timber.log.Timber.f("AudioFSHookManagerProxy");
        Object[] v1_2 = new StringBuilder("onServiceConnected: ");
        v1_2.append(p4);
        Object[] v1_0 = new Object[0];
        v0_2.a(v1_2.toString(), v1_0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.b(this.this$0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.d(this.this$0, com.yunke.audio.hook.IAudioHookProxyService$Stub.asInterface(p5));
        Object v5_2 = this.this$0;
        com.yunke.audio.hook.AudioFSHookManagerProxy.e(v5_2, 1);
        com.yunke.audio.hook.AudioFSHookManagerProxy.b(v5_2).notifyAll();
        Throwable v3_2 = com.yunke.audio.hook.AudioFSHookManagerProxy.a(this.this$0);
        if (v3_2 != null) {
            v3_2.onServiceConnected();
        }
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p4)
    {
        com.yunke.audio.hook.AudioFSHookManagerProxy v0_2 = timber.log.Timber.f("AudioFSHookManagerProxy");
        int v1_1 = new StringBuilder("onServiceDisconnected: ");
        v1_1.append(p4);
        int v2_0 = new Object[0];
        v0_2.a(v1_1.toString(), v2_0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.b(this.this$0);
        com.yunke.audio.hook.AudioFSHookManagerProxy v0_1 = this.this$0;
        com.yunke.audio.hook.AudioFSHookManagerProxy.d(v0_1, 0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.e(v0_1, 0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.c(v0_1, 0);
        com.yunke.audio.hook.AudioFSHookManagerProxy.f(this.this$0, 0);
        Throwable v3_2 = com.yunke.audio.hook.AudioFSHookManagerProxy.a(this.this$0);
        if (v3_2 != null) {
            v3_2.onServiceDisconnected();
        }
        return;
    }
}
