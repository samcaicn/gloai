package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$loadScriptByIndex$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $index;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$loadScriptByIndex$2(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$index = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptByIndex$2(this.this$0, this.$index, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptByIndex$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        timber.log.Timber$b v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p11);
                timber.log.Timber$b v11_3 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().remoteScriptDao();
                String v1_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
                int v7_0 = this.$index;
                this.label = 1;
                p11 = v11_3.getByTaskIdWithOffset(v1_1, v7_0, this);
                if (p11 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    String v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    kotlin.e.b(p11);
                }
            }
        } catch (timber.log.Timber$b v11_8) {
            timber.log.Timber$b v0_7 = timber.log.Timber.a.v("ScriptRenderEngine");
            String v1_10 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
            String v10_3 = this.$index;
            Object[] v3_6 = new StringBuilder();
            v3_6.append("从本地数据库加载剧本失败, taskId=");
            v3_6.append(v1_10);
            v3_6.append(", index=");
            v3_6.append(v10_3);
            String v1_11 = new Object[0];
            v0_7.f(v11_8, v3_6.toString(), v1_11);
            return 0;
        }
        if (((com.yunke.api.home.model.RemoteScriptEntity) p11) != null) {
            timber.log.Timber$b v0_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            String v1_4 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
            Object[] v3_0 = this.$index;
            int v7_2 = ((com.yunke.api.home.model.RemoteScriptEntity) p11).getContent().length();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("加载剧本成功, taskId=");
            v8_1.append(v1_4);
            v8_1.append(", index=");
            v8_1.append(v3_0);
            v8_1.append(", content长度=");
            v8_1.append(v7_2);
            Object[] v3_2 = new Object[0];
            v0_2.a(v8_1.toString(), v3_2);
            return ((com.yunke.api.home.model.RemoteScriptEntity) p11).getContent();
        } else {
            timber.log.Timber$b v11_7 = timber.log.Timber.a.v("ScriptRenderEngine");
            timber.log.Timber$b v0_4 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Q(this.this$0);
            String v1_7 = this.$index;
            Object[] v3_4 = new StringBuilder();
            v3_4.append("未找到剧本, taskId=");
            v3_4.append(v0_4);
            v3_4.append(", index=");
            v3_4.append(v1_7);
            String v1_8 = new Object[0];
            v11_7.r(v3_4.toString(), v1_8);
            return 0;
        }
    }
}
