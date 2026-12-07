package com.yunke.home.ui.script;
final class ScriptComposeViewModel$loadMoreScripts$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    final synthetic int $offset;
    final synthetic Long $rid;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$loadMoreScripts$1$1(Long p1, com.yunke.home.ui.script.ScriptComposeViewModel p2, com.yunke.home.model.response.GoodsBean p3, int p4, kotlin.coroutines.c p5)
    {
        this.$rid = p1;
        this.this$0 = p2;
        this.$goods = p3;
        this.$offset = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1$1(this.$rid, this.this$0, this.$goods, this.$offset, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        java.util.List v10_0;
        IllegalStateException v14_5;
        IllegalStateException v14_9;
        java.util.List v10_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.GoodsBean v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p15);
            if (this.$rid == null) {
                v10_0 = this;
                com.yunke.api.home.model.ScriptDao v5_0 = com.yunke.home.ui.script.ScriptComposeViewModel.g(this.this$0);
                long v6_0 = this.$goods.getId();
                long v8_0 = this.$offset;
                this.label = 3;
                p15 = v5_0.getByGoodsIdPaged(v6_0, v8_0, 20, this);
                if (p15 != v0) {
                    v14_9 = ((java.util.List) p15);
                    String v15_12 = com.yunke.home.ui.script.ScriptComposeViewModel.g(v10_0.this$0);
                    long v3_1 = v10_0.$goods.getId();
                    v10_0.L$0 = ((java.util.List) p15);
                    v10_0.label = 4;
                    p15 = v15_12.getCountByGoodsId(v3_1, v10_0);
                    if (p15 == v0) {
                        return v0;
                    }
                }
            } else {
                long v6_1 = com.yunke.home.ui.script.ScriptComposeViewModel.g(this.this$0);
                long v7 = this.$rid.longValue();
                int v9_1 = this.$goods.getId();
                int v11 = this.$offset;
                this.label = 1;
                p15 = v6_1.getByRoomScriptIdAndGoodsIdPaged(v7, v9_1, v11, 20, this);
                v10_1 = this;
                if (p15 != v0) {
                    v14_5 = ((java.util.List) p15);
                    com.yunke.api.home.model.ScriptDao v5_1 = com.yunke.home.ui.script.ScriptComposeViewModel.g(v10_1.this$0);
                    long v6_2 = v10_1.$rid.longValue();
                    long v8_1 = v10_1.$goods.getId();
                    v10_1.L$0 = ((java.util.List) p15);
                    v10_1.label = 2;
                    p15 = v5_1.getCountByRoomScriptIdAndGoodsId(v6_2, v8_1, v10_1);
                    if (p15 != v0) {
                        return kotlin.f.a(v14_5, d4.a.c(((Number) p15).intValue()));
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p15);
                v10_1 = this;
            } else {
                if (v1_0 == 2) {
                    v14_5 = ((java.util.List) this.L$0);
                    kotlin.e.b(p15);
                    return kotlin.f.a(v14_5, d4.a.c(((Number) p15).intValue()));
                } else {
                    if (v1_0 == 3) {
                        kotlin.e.b(p15);
                        v10_0 = this;
                    } else {
                        if (v1_0 != 4) {
                            IllegalStateException v14_10 = new IllegalStateException;
                            v14_10("call to \'resume\' before \'invoke\' with coroutine");
                            throw v14_10;
                        } else {
                            v14_9 = ((java.util.List) this.L$0);
                            kotlin.e.b(p15);
                        }
                    }
                }
            }
        }
        return kotlin.f.a(v14_9, d4.a.c(((Number) p15).intValue()));
    }
}
