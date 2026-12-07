package com.yunke.helper.ui.task.viewmodel;
public final class HistoryTaskViewModel$loadTaskData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel a;

    HistoryTaskViewModel$loadTaskData$1(com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.c().setError("加载异常");
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.c().setError("网络异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a.c();
        com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel v1 = this.a;
        java.util.List v4_1 = ((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data.dataDataList");
        v0_2.setValueState(com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel.a(v1, v4_1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
