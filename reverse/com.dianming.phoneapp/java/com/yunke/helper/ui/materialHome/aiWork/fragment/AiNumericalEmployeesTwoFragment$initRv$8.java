package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesTwoFragment$initRv$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment a;

    AiNumericalEmployeesTwoFragment$initRv$8(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment p1)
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

    public final void invoke(java.util.List p6)
    {
        String v0_5 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.r(this.a);
        String v1 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.srlRefresh.setRefreshing(0);
        com.yunke.util.j.a("LogInterceptor===", "enterpriseTwoList666");
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.v(this.a), "1")) {
            String v0_7 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.u(this.a);
            if (v0_7 != null) {
                v1 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(p6);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.s(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.x(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.p(this.a, 0);
            com.yunke.util.j.a("LogInterceptor===", "enterpriseTwoList777");
            return;
        } else {
            return;
        }
    }
}
