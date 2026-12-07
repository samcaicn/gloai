package com.yunke.home.ui.goods.add;
final class AddGoodsActivity$submit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $category1;
    final synthetic String $category2;
    final synthetic String $discounts;
    final synthetic int $priceInCents;
    final synthetic String $saleTips;
    final synthetic String $salesGuarantee;
    final synthetic String $title;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity this$0;

    public AddGoodsActivity$submit$1(com.yunke.home.ui.goods.add.AddGoodsActivity p1, String p2, int p3, String p4, String p5, String p6, String p7, String p8, kotlin.coroutines.c p9)
    {
        this.this$0 = p1;
        this.$title = p2;
        this.$priceInCents = p3;
        this.$category1 = p4;
        this.$category2 = p5;
        this.$saleTips = p6;
        this.$discounts = p7;
        this.$salesGuarantee = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        return new com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1(this.this$0, this.$title, this.$priceInCents, this.$category1, this.$category2, this.$saleTips, this.$discounts, this.$salesGuarantee, p12);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        java.util.ArrayList v6_2;
        int v0_1;
        java.util.List v7_0;
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.GoodsInsertRequest v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p14);
            int v5_2 = new java.util.ArrayList();
            v7_0 = new java.util.ArrayList();
            java.util.ArrayList v6_1 = new kotlin.jvm.internal.Ref$BooleanRef();
            String v14_1 = kotlinx.coroutines.x0.b();
            String v3_1 = new com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1$1(this.this$0, v5_2, v6_1, v7_0, 0);
            this.L$0 = v5_2;
            this.L$1 = v7_0;
            this.L$2 = v6_1;
            this.label = 1;
            if (kotlinx.coroutines.g.e(v14_1, v3_1, this) != v0_0) {
                v0_1 = v6_1;
                v6_2 = v5_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v13_1 = new IllegalStateException;
                v13_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_1;
            } else {
                v0_1 = ((kotlin.jvm.internal.Ref$BooleanRef) this.L$2);
                com.yunke.home.model.request.GoodsInsertRequest v1_2 = ((java.util.List) this.L$1);
                Long v2_2 = ((java.util.List) this.L$0);
                kotlin.e.b(p14);
                v7_0 = v1_2;
                v6_2 = v2_2;
            }
        }
        int v0_3 = 0;
        if (!v0_1.element) {
            Long v2_3 = com.yunke.home.ui.goods.add.AddGoodsActivity.w(this.this$0);
            String v3_2 = this.$title;
            int v4_1 = this.$priceInCents;
            if (com.yunke.home.ui.goods.add.AddGoodsActivity.B(this.this$0)) {
                v0_3 = com.yunke.home.ui.goods.add.AddGoodsActivity.x(this.this$0);
            }
            int v10;
            String v14_9 = this.$saleTips;
            if (v14_9.length() <= 0) {
                v10 = 0;
            } else {
                v10 = v14_9;
            }
            int v11;
            String v14_10 = this.$discounts;
            if (v14_10.length() <= 0) {
                v11 = 0;
            } else {
                v11 = v14_10;
            }
            int v12;
            String v14_11 = this.$salesGuarantee;
            if (v14_11.length() <= 0) {
                v12 = 0;
            } else {
                v12 = v14_11;
            }
            com.yunke.home.ui.goods.add.AddGoodsActivity.A(this.this$0).g(new com.yunke.home.model.request.GoodsInsertRequest(v2_3, v3_2, v4_1, v0_3, v6_2, v7_0, this.$category1, this.$category2, v10, v11, v12));
            return kotlin.l.a;
        } else {
            this.this$0.dismissLoadingDialog();
            android.widget.Toast.makeText(this.this$0, "图片上传失败，请重试", 0).show();
            return kotlin.l.a;
        }
    }
}
