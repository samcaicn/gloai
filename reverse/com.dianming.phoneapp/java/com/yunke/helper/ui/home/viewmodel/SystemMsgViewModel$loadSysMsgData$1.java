package com.yunke.helper.ui.home.viewmodel;
public final class SystemMsgViewModel$loadSysMsgData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel a;

    SystemMsgViewModel$loadSysMsgData$1(com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.a().setError("加载异常");
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.a().setError("网络异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a.a();
        java.util.ArrayList v3_3 = ((com.yunke.entity.YunKeNewPageListEntity) p3.getData()).getPageList();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "body.data.pageList");
        v0_2.setValueState(v3_3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
