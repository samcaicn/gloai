package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$loadScriptText$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2$1 INSTANCE;

    static ScriptRenderEngine$loadScriptText$2$1()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2$1.INSTANCE = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2$1();
        return;
    }

    public ScriptRenderEngine$loadScriptText$2$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(com.yunke.api.home.model.ScriptEntity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return p1.getContent();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.api.home.model.ScriptEntity) p1));
    }
}
