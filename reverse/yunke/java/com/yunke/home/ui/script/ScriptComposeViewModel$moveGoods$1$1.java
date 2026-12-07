package com.yunke.home.ui.script;
final class ScriptComposeViewModel$moveGoods$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $key;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$moveGoods$1$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$key = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1$1(this.this$0, this.$key, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        long v7;
        java.util.Iterator v5_1;
        int v11;
        com.yunke.home.ui.script.ScriptComposeViewModel v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.script.ScriptComposeViewModel v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p13);
            Object v13_11 = com.yunke.home.ui.script.ScriptComposeViewModel.e(this.this$0);
            com.yunke.api.home.model.RoomScriptGoodsDao v4_0 = this.$key;
            this.label = 1;
            if (v13_11.deleteByRoomScriptId(v4_0, this) != v0) {
                v1_1 = this.this$0;
                v7 = this.$key;
                v11 = 0;
                v5_1 = com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).iterator();
                while (v5_1.hasNext()) {
                    Object v13_7 = v5_1.next();
                    int v3_3 = (v11 + 1);
                    if (v11 < 0) {
                        kotlin.collections.o.s();
                    }
                    Object v13_8 = ((com.yunke.home.model.response.GoodsBean) v13_7);
                    com.yunke.api.home.model.RoomScriptGoodsDao v4_1 = com.yunke.home.ui.script.ScriptComposeViewModel.e(v1_1);
                    com.yunke.api.home.model.RoomScriptGoodsEntity v6_3 = new com.yunke.api.home.model.RoomScriptGoodsEntity(v7, v13_8.getId(), v11);
                    this.L$0 = v1_1;
                    this.L$1 = v5_1;
                    this.J$0 = v7;
                    this.I$0 = v3_3;
                    this.label = 2;
                    if (v4_1.insert(v6_3, this) != v0) {
                        v11 = v3_3;
                    }
                }
                return kotlin.l.a;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p13);
            } else {
                if (v1_0 != 2) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    com.yunke.home.ui.script.ScriptComposeViewModel v1_2 = this.I$0;
                    int v3_1 = this.J$0;
                    v5_1 = ((java.util.Iterator) this.L$1);
                    com.yunke.api.home.model.RoomScriptGoodsEntity v6_1 = ((com.yunke.home.ui.script.ScriptComposeViewModel) this.L$0);
                    kotlin.e.b(p13);
                    v11 = v1_2;
                    v7 = v3_1;
                    v1_1 = v6_1;
                }
            }
        }
        return v0;
    }
}
