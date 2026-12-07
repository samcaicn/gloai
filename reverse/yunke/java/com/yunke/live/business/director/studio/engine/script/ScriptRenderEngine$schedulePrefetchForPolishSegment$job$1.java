package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $generation;
    final synthetic int $targetChunkIdx;
    final synthetic kotlin.Pair $targetKey;
    final synthetic int $targetScriptIdx;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine this$0;

    public ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1, int p2, int p3, long p4, kotlin.Pair p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$targetScriptIdx = p2;
        this.$targetChunkIdx = p3;
        this.$generation = p4;
        this.$targetKey = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1 v0_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1(this.this$0, this.$targetScriptIdx, this.$targetChunkIdx, this.$generation, this.$targetKey, p10);
        v0_1.L$0 = p9;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$schedulePrefetchForPolishSegment$job$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        int v1_1;
        Object[] v0_4;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p9);
            timber.log.Timber$b v9_9 = ((kotlinx.coroutines.m0) this.L$0);
            int v1_10 = this.this$0;
            int v4_0 = this.$targetScriptIdx;
            String v5_0 = this.$targetChunkIdx;
            this.L$0 = v9_9;
            this.label = 1;
            int v1_0 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.Y(v1_10, v4_0, v5_0, this);
            if (v1_0 != v0_0) {
                v1_1 = v9_9;
                p9 = v1_0;
                if (((String) p9) != null) {
                    int v4_2 = this.this$0;
                    this.L$0 = v1_1;
                    this.L$1 = ((String) p9);
                    this.label = 2;
                    String v2_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.w(v4_2, ((String) p9), this);
                    if (v2_1 != v0_0) {
                        v0_4 = ((String) p9);
                        p9 = v2_1;
                    } else {
                        return v0_0;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p9);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v8_8 = new IllegalStateException;
                    v8_8("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_8;
                } else {
                    v0_4 = ((String) this.L$1);
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        }
        if ((kotlinx.coroutines.n0.e(v1_1)) && (this.$generation == com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.J(this.this$0))) {
            com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.l0(this.this$0, 0);
            if ((((String) p9) != null) && (!kotlin.text.StringsKt__StringsKt.W(((String) p9)))) {
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.o0(this.this$0, this.$targetKey);
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.p0(this.this$0, ((String) p9));
                com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.w0(this.this$0, ((String) p9));
                timber.log.Timber$b v9_8 = timber.log.Timber.a.v("ScriptRenderEngine");
                int v4_7 = (this.$targetScriptIdx + 1);
                kotlin.l v8_10 = (this.$targetChunkIdx + 1);
                Object[] v0_6 = v0_4.length();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("润色预取完成，剧本 ");
                v3_4.append(v4_7);
                v3_4.append(" 块 ");
                v3_4.append(v8_10);
                v3_4.append("，源长度=");
                v3_4.append(v0_6);
                Object[] v0_7 = new Object[0];
                v9_8.a(v3_4.toString(), v0_7);
                return kotlin.l.a;
            } else {
                timber.log.Timber$b v9_2 = timber.log.Timber.a.v("ScriptRenderEngine");
                Object[] v0_2 = (this.$targetScriptIdx + 1);
                kotlin.l v8_2 = (this.$targetChunkIdx + 1);
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("润色预取结果为空，剧本 ");
                v3_1.append(v0_2);
                v3_1.append(" 块 ");
                v3_1.append(v8_2);
                v3_1.append(" 将用原文兜底");
                Object[] v0_3 = new Object[0];
                v9_2.r(v3_1.toString(), v0_3);
                return kotlin.l.a;
            }
        } else {
            return kotlin.l.a;
        }
    }
}
