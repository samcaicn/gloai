package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$liveApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$liveApi$2 INSTANCE;

    static ScriptRenderEngine$liveApi$2()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$liveApi$2.INSTANCE = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$liveApi$2();
        return;
    }

    public ScriptRenderEngine$liveApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.live.data.b invoke()
    {
        return ((com.yunke.live.data.b) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.live.data.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
