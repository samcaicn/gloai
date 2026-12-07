package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchOldMenu$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel a;

    MainViewModel$fetchOldMenu$1(com.yunke.helper.ui.home.viewmodel.MainViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        this.a.t().setValue(kotlin.collections.CollectionsKt.emptyList());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        this.a.t().setValue(p2.getData());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.t().setValue(kotlin.collections.CollectionsKt.emptyList());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
