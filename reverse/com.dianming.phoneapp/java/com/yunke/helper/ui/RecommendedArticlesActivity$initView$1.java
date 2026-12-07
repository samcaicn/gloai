package com.yunke.helper.ui;
public final class RecommendedArticlesActivity$initView$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RecommendedArticlesActivity a;

    RecommendedArticlesActivity$initView$1(com.yunke.helper.ui.RecommendedArticlesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        v0_2.addAll(p2.getData());
        com.yunke.helper.ui.RecommendedArticlesActivity.L(this.a, v0_2);
        com.yunke.helper.ui.RecommendedArticlesActivity.K(this.a, v0_2);
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络错误,请稍后再试");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
