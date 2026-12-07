package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskViewModel$getTaskCalendar$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel a;

    HomeTaskViewModel$getTaskCalendar$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p2)
    {
        if ((p2 != null) && ((p2.getData() != null) && (p2.getData().size() > 0))) {
            this.a.g().setValue(p2.getData());
        }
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
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
