package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$insertGoods$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $price;
    final synthetic String $saleTips;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$insertGoods$2(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p1, String p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$price = p3;
        this.$saleTips = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$2(this.this$0, this.$name, this.$price, this.$saleTips, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$insertGoods$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p19)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeRepository v2_0 = this.label;
        if (v2_0 == null) {
            kotlin.e.b(p19);
            com.yunke.home.data.HomeRepository v2_2 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.a(this.this$0);
            com.yunke.home.model.request.GoodsInsertRequest v4_1 = new com.yunke.home.model.request.GoodsInsertRequest(0, this.$name, this.$price, 0, 0, 0, 0, 0, this.$saleTips, 0, 0, 1785, 0);
            this.label = 1;
            IllegalStateException v0_1 = v2_2.e0(v4_1, this);
            if (v0_1 != v1_0) {
                return v0_1;
            } else {
                return v1_0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p19);
                return p19;
            }
        }
    }
}
