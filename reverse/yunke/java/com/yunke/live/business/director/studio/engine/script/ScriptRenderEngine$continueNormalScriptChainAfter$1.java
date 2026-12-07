package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$continueNormalScriptChainAfter$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$continueNormalScriptChainAfter$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.a2 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            timber.log.Timber$b v7_5 = this.this$0;
            kotlinx.coroutines.a2 v1_5 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(v7_5);
            this.label = 1;
            p7 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Z(v7_5, v1_5, this);
            if (p7 != v0_0) {
                if ((((String) p7) != null) && (!kotlin.text.StringsKt__StringsKt.W(((String) p7)))) {
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.f0(this.this$0, ((String) p7));
                    kotlinx.coroutines.a2 v1_3 = kotlinx.coroutines.x0.c();
                    com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1$1 v3_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$continueNormalScriptChainAfter$1$1(this.this$0, ((String) p7), 0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v1_3, v3_1, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    timber.log.Timber$b v7_3 = timber.log.Timber.a.v("ScriptRenderEngine");
                    Object v6_4 = (com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.A(this.this$0) + 1);
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("加载第");
                    v0_3.append(v6_4);
                    v0_3.append("个剧本失败");
                    Object[] v0_5 = new Object[0];
                    v7_3.r(v0_3.toString(), v0_5);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_1 != 2) {
                    Object v6_8 = new IllegalStateException;
                    v6_8("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_8;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
