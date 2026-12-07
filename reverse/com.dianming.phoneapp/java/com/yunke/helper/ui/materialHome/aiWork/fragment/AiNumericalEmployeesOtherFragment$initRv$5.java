package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesOtherFragment$initRv$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment a;

    AiNumericalEmployeesOtherFragment$initRv$5(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p1)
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
        String v0_5 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.r(this.a);
        String v1 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.srlRefresh.setRefreshing(0);
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.v(this.a), "3")) {
            String v0_6 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.u(this.a);
            if (v0_6 != null) {
                v1 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(p5);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.s(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.x(this.a);
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.p(this.a, 0);
            return;
        } else {
            return;
        }
    }
}
