package com.yunke.helper.ui.materialHome.viewModel;
public final class XhsTaskHistoryViewModel$getData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel a;

    XhsTaskHistoryViewModel$getData$1(com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            this.a.c().setValue(((com.yunke.entity.YunKeNewListEntity) p2.getData()).getList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
