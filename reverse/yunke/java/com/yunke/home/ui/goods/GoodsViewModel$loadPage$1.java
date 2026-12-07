package com.yunke.home.ui.goods;
final class GoodsViewModel$loadPage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $page;
    int label;
    final synthetic com.yunke.home.ui.goods.GoodsViewModel this$0;

    public GoodsViewModel$loadPage$1(com.yunke.home.ui.goods.GoodsViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$page = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.goods.GoodsViewModel$loadPage$1(this.this$0, this.$page, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.goods.GoodsViewModel$loadPage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        java.util.List v9;
        com.yunke.home.model.response.Goods v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            try {
                com.yunke.home.data.HomeRepository v3 = com.yunke.home.ui.goods.GoodsViewModel.b(this.this$0);
                int v4 = this.$page;
                int v5 = com.yunke.home.ui.goods.GoodsViewModel.a(this.this$0);
                this.label = 1;
                v9 = this;
            } catch (com.yunke.home.model.response.Goods v0_1) {
                v9 = this;
                com.android.lib.base.data.Resource v13_3 = v0_1;
                com.yunke.home.ui.goods.GoodsViewModel.c(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v13_3));
            }
            p13 = com.yunke.home.data.HomeRepository.z(v3, v4, v5, 0, 0, 0, this, 28, 0);
            if (p13 != v0_0) {
                com.android.lib.base.data.Resource v13_5;
                androidx.lifecycle.MutableLiveData v12_2 = ((com.yunke.home.model.response.PageData) p13).getList();
                if (v12_2 == null) {
                    v13_5 = kotlin.collections.o.j();
                } else {
                    v13_5 = new java.util.ArrayList(kotlin.collections.p.t(v12_2, 10));
                    androidx.lifecycle.MutableLiveData v12_3 = v12_2.iterator();
                    while (v12_3.hasNext()) {
                        v13_5.add(com.yunke.home.model.db.goods.GoodsMapperKt.toGoods(((com.yunke.home.model.response.GoodsBean) v12_3.next())));
                    }
                }
                com.yunke.home.ui.goods.GoodsViewModel.c(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v13_5));
            } else {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                androidx.lifecycle.MutableLiveData v12_1 = new IllegalStateException;
                v12_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_1;
            } else {
                try {
                    kotlin.e.b(p13);
                    v9 = this;
                } catch (com.yunke.home.model.response.Goods v0_2) {
                    v13_3 = v0_2;
                    v9 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
