package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetFragmentModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int c = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;

    static AiNetFragmentModel()
    {
        return;
    }

    public AiNetFragmentModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public final void a()
    {
        com.yunke.common.net.d.A().c("WXZ", new com.yunke.repository.model.PostALRoodModel(0, 0, 0, 0, 15, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel$getEnterpriseAL$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.a;
    }

    public final void c()
    {
        com.yunke.common.net.d.A().d(new com.yunke.repository.model.PostALRoodModel(0, 0, 0, 0, 15, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel$getEnterpriseOtherMy$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus d()
    {
        return this.b;
    }
}
