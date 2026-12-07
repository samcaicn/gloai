package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$initTTSManagerAndStart$1$1$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$initTTSManagerAndStart$1$1$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((com.yunke.tts.TextSegmenter$b) p2));
        return kotlin.l.a;
    }

    public final void invoke(int p2, com.yunke.tts.TextSegmenter$b p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        int v3_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.S(this.this$0);
        if (v3_2 != 0) {
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.b0(this.this$0, p2, v3_2.m());
        }
        return;
    }
}
