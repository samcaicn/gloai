package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiSnsSettingViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int c = 8;
    private androidx.lifecycle.MutableLiveData a;
    private androidx.lifecycle.MutableLiveData b;

    static AiSnsSettingViewModel()
    {
        return;
    }

    public AiSnsSettingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final int a()
    {
        return com.yunke.common.utils.b0.e("key_ai_sns_count", 50);
    }

    public final int b()
    {
        return com.yunke.common.utils.b0.e("key_ai_sns_date", 3);
    }

    public final void c()
    {
        com.yunke.common.net.d.witchNewWxz().S1().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel$getInfo$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.b;
    }

    public final void e()
    {
        com.yunke.common.net.d.witchNewWxz().b3().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel$getNoReplyList$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.a;
    }

    public final void g(android.app.Activity p2, com.yunke.common.net.request.AiSnsInteractionInfoBody p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.common.net.d.witchNewWxz().R2(p3).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel$pushInfo$1(p2));
        return;
    }

    public final void h(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void i(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }
}
