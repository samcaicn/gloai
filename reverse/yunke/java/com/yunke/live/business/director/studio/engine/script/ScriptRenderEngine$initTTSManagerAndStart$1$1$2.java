package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$initTTSManagerAndStart$1$1$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$initTTSManagerAndStart$1$1$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("ScriptRenderEngine");
        String v1_7 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(this.this$0) + 1);
        Object[] v2_0 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.R(this.this$0);
        boolean v3_2 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.N(this.this$0).isLoop();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase v4_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.I(this.this$0);
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("剧本播放完成, index=");
        v5_1.append(v1_7);
        v5_1.append("/");
        v5_1.append(v2_0);
        v5_1.append(", isLoop=");
        v5_1.append(v3_2);
        v5_1.append(", polishPhase=");
        v5_1.append(v4_1);
        Object[] v2_2 = new Object[0];
        v0_1.a(v5_1.toString(), v2_2);
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.W(this.this$0);
        return;
    }
}
