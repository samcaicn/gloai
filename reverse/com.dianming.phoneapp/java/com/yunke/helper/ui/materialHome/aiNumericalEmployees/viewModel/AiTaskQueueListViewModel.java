package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiTaskQueueListViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private androidx.lifecycle.MutableLiveData b;
    private androidx.lifecycle.MutableLiveData c;
    private androidx.lifecycle.MutableLiveData d;

    static AiTaskQueueListViewModel()
    {
        return;
    }

    public AiTaskQueueListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.a;
    }

    public final void d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.witchNewWxz().g(new com.yunke.repository.model.ChooseEnterpriseBodyModel(p3)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel$getIntentLiveData$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.d;
    }

    public final void f()
    {
        com.yunke.common.net.d.witchNewWxz().f("tiktok").enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel$getTiktokVideoCommentSetting$1(this));
        return;
    }

    public final void g()
    {
        com.yunke.common.net.d.witchNewWxz().f("wechat").enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel$getWxVideoCommentSetting$1(this));
        return;
    }

    public final void h()
    {
        com.yunke.common.net.d.witchNewWxz().f("xhs").enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel$getXHSVideoCommentSetting$1(this));
        return;
    }

    public final void i(com.yunke.repository.model.WechatVideoCommentTaskModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.common.net.d.witchNewWxz().t1(p2).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel$postWxVideoCommentSetting$1(this));
        return;
    }

    public final void j(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void k(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void l(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
