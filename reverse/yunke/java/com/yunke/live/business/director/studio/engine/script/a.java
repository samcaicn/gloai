package com.yunke.live.business.director.studio.engine.script;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.tts.LiveBroadcastTTSManager a;
    public final synthetic String b;

    public synthetic a(com.yunke.tts.LiveBroadcastTTSManager p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.r(this.a, this.b);
        return;
    }
}
