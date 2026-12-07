package com.yunke.home.ui.goods.add;
final class AddGoodsViewModel$submit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.request.GoodsInsertRequest $request;
    int label;
    final synthetic com.yunke.home.ui.goods.add.AddGoodsViewModel this$0;

    public AddGoodsViewModel$submit$1(com.yunke.home.model.request.GoodsInsertRequest p1, com.yunke.home.ui.goods.add.AddGoodsViewModel p2, kotlin.coroutines.c p3)
    {
        this.$request = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.goods.add.AddGoodsViewModel$submit$1(this.$request, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.goods.add.AddGoodsViewModel$submit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.GoodsInsertRequest v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                if (this.$request.getId() == null) {
                    com.android.lib.base.data.Resource v5_2 = com.yunke.home.ui.goods.add.AddGoodsViewModel.a(this.this$0);
                    com.yunke.home.model.request.GoodsInsertRequest v1_0 = this.$request;
                    this.label = 2;
                    if (v5_2.e0(v1_0, this) != v0_0) {
                        com.yunke.home.ui.goods.add.AddGoodsViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.l.a));
                    }
                } else {
                    com.android.lib.base.data.Resource v5_5 = com.yunke.home.ui.goods.add.AddGoodsViewModel.a(this.this$0);
                    com.yunke.home.model.request.GoodsInsertRequest v1_2 = this.$request;
                    this.label = 1;
                    if (v5_5.u0(v1_2, this) != v0_0) {
                    } else {
                    }
                }
                return v0_0;
            } else {
                if ((v1_1 != 1) && (v1_1 != 2)) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_8) {
            com.yunke.home.ui.goods.add.AddGoodsViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_8));
        }
        return kotlin.l.a;
    }
}
