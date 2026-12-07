package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class WindowNotificationAnswerSchemeViewModel$loadData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel a;

    WindowNotificationAnswerSchemeViewModel$loadData$1(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            if (((com.yunke.entity.YunkePageDefaultListCountEntity) p3.getData()).getPageList() != null) {
                this.a.c().setValue(((com.yunke.entity.YunkePageDefaultListCountEntity) p3.getData()).getPageList());
            }
            if (this.a.getPageNum() == 1) {
                this.a.a().setValue(((com.yunke.entity.YunkePageDefaultListCountEntity) p3.getData()).getDefaultReply());
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
