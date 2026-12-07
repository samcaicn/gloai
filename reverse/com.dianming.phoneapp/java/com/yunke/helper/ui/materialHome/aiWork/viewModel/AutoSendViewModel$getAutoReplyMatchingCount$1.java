package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoSendViewModel$getAutoReplyMatchingCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel a;

    AutoSendViewModel$getAutoReplyMatchingCount$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            this.a.b().setValue(p2.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
