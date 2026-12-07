package com.yunke.home.ui.goods.add;
final class AddGoodsViewModel$loadDetail$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $id;
    int label;
    final synthetic com.yunke.home.ui.goods.add.AddGoodsViewModel this$0;

    public AddGoodsViewModel$loadDetail$1(com.yunke.home.ui.goods.add.AddGoodsViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$id = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.goods.add.AddGoodsViewModel$loadDetail$1(this.this$0, this.$id, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.goods.add.AddGoodsViewModel$loadDetail$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                com.android.lib.base.data.Resource v6_7 = com.yunke.home.ui.goods.add.AddGoodsViewModel.a(this.this$0);
                long v3 = this.$id;
                this.label = 1;
                p6 = v6_7.x(v3, this);
                if (p6 != v0_0) {
                    com.yunke.home.ui.goods.add.AddGoodsViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.GoodsBean) p6)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (com.android.lib.base.data.Resource v6_2) {
            com.yunke.home.ui.goods.add.AddGoodsViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v6_2));
        }
        return kotlin.l.a;
    }
}
