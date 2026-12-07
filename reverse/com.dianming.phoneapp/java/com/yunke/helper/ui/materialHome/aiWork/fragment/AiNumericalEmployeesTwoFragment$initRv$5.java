package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesTwoFragment$initRv$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment a;

    AiNumericalEmployeesTwoFragment$initRv$5(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p5)
    {
        com.yunke.util.j.a("LogInterceptor===", "enterpriseTwoList11");
        String v0_1 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.r(this.a);
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.srlRefresh.setRefreshing(0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.v(this.a), "1")) {
            String v0_7 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.u(this.a);
            if (v0_7 != null) {
                v1_1 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1_1.setNewInstance(p5);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.s(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.x(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.p(this.a, 0);
            return;
        } else {
            return;
        }
    }
}
