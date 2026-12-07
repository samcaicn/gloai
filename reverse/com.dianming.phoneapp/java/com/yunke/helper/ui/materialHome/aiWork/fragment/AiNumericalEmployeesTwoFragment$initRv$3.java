package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesTwoFragment$initRv$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment a;

    AiNumericalEmployeesTwoFragment$initRv$3(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.IsChooseEmployeesModel p3)
    {
        if (p3.isChoose()) {
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.y(this.a, p3.getRoodId());
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.s(this.a);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_1 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.u(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v0_1.notifyDataSetChanged();
            if (kotlin.jvm.internal.Intrinsics.areEqual(p3.getRoodType(), "2")) {
                com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.w(this.a).M(p3.getRoodId(), 5);
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.IsChooseEmployeesModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
