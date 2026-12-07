package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$getScriptCount$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$getScriptCount$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$getScriptCount$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$getScriptCount$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        timber.log.Timber$b v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        try {
            if (v1_2 == 0) {
                kotlin.e.b(p4);
                Number v4_1 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().remoteScriptDao();
                int v1_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                this.label = 1;
                p4 = v4_1.getCountByTaskId(v1_1, this);
                if (p4 != v0_0) {
                    Integer v3_5 = ((Number) p4).intValue();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    Integer v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (Number v4_3) {
            timber.log.Timber$b v0_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            Integer v3_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
            int v1_5 = new StringBuilder();
            v1_5.append("获取剧本总数失败, taskId=");
            v1_5.append(v3_3);
            Object[] v2_2 = new Object[0];
            v0_2.f(v4_3, v1_5.toString(), v2_2);
            v3_5 = 0;
        }
        return d4.a.c(v3_5);
    }
}
