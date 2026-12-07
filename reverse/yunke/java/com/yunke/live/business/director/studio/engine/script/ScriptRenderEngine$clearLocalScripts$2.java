package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$clearLocalScripts$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$clearLocalScripts$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$clearLocalScripts$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$clearLocalScripts$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        timber.log.Timber$b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$b v6_2 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().remoteScriptDao();
                Object[] v1_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                this.label = 1;
                if (v6_2.deleteByTaskId(v1_1, this) != v0_0) {
                    timber.log.Timber$b v6_7 = timber.log.Timber.a.v("ScriptRenderEngine");
                    timber.log.Timber$b v0_4 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                    Object[] v1_7 = new StringBuilder();
                    v1_7.append("已清理本地剧本数据, taskId=");
                    v1_7.append(v0_4);
                    Object[] v1_8 = new Object[0];
                    v6_7.a(v1_7.toString(), v1_8);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (timber.log.Timber$b v6_5) {
            timber.log.Timber$b v0_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            kotlin.l v5_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
            Object[] v1_4 = new StringBuilder();
            v1_4.append("清理本地剧本数据失败, taskId=");
            v1_4.append(v5_3);
            Object[] v1_5 = new Object[0];
            v0_2.f(v6_5, v1_4.toString(), v1_5);
        }
        return kotlin.l.a;
    }
}
