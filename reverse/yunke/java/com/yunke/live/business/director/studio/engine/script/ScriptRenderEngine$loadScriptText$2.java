package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$loadScriptText$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $roomScriptId;
    int label;

    public ScriptRenderEngine$loadScriptText$2(long p1, kotlin.coroutines.c p3)
    {
        this.$roomScriptId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2(this.$roomScriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        timber.log.Timber$b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p13);
                boolean v13_1 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().scriptDao();
                String v4_0 = this.$roomScriptId;
                this.label = 1;
                p13 = v13_1.getByRoomScriptId(v4_0, this);
                if (p13 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    String v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (timber.log.Timber$b v0_1) {
            boolean v13_4 = v0_1;
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v("ScriptRenderEngine");
            long v3_3 = this.$roomScriptId;
            String v12_3 = new StringBuilder;
            v12_3();
            v12_3.append("从本地数据库加载剧本文本失败, roomScriptId=");
            v12_3.append(v3_3);
            Object[] v1_4 = new Object[0];
            v0_3.f(v13_4, v12_3.toString(), v1_4);
            return 0;
        }
        if (!((java.util.List) p13).isEmpty()) {
            return kotlin.collections.CollectionsKt___CollectionsKt.k0(((java.util.List) p13), "\n", 0, 0, 0, 0, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$loadScriptText$2$1.INSTANCE, 30, 0);
        } else {
            return 0;
        }
    }
}
