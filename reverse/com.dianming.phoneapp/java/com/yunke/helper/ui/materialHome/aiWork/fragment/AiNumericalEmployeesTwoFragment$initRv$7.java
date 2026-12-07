package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesTwoFragment$initRv$7 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment a;

    AiNumericalEmployeesTwoFragment$initRv$7(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p2)
    {
        String v2_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.r(this.a);
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v2_3.srlRefresh.setRefreshing(0);
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.p(this.a, 0);
        com.yunke.util.j.a("LogInterceptor===", "444555666");
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.helper.utils.LiveDataStatus) p1));
        return;
    }
}
