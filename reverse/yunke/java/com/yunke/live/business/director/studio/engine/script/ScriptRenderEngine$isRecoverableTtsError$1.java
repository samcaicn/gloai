package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$isRecoverableTtsError$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$isRecoverableTtsError$1 INSTANCE;

    static ScriptRenderEngine$isRecoverableTtsError$1()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$isRecoverableTtsError$1.INSTANCE = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$isRecoverableTtsError$1();
        return;
    }

    public ScriptRenderEngine$isRecoverableTtsError$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Throwable) p1));
    }

    public final Throwable invoke(Throwable p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return p1.getCause();
    }
}
