package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesOtherFragment$initRv$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment a;

    AiNumericalEmployeesOtherFragment$initRv$3(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.IsChooseEmployeesModel p3)
    {
        if (p3.isChoose()) {
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.y(this.a, p3.getRoodId());
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.s(this.a);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_1 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.u(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v0_1.notifyDataSetChanged();
            if (kotlin.jvm.internal.Intrinsics.areEqual(p3.getRoodType(), com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.v(this.a))) {
                int v1_5;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_6 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.w(this.a);
                String v3_1 = p3.getRoodId();
                int v1_3 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.v(this.a);
                if (v1_3 == 0) {
                    v1_5 = 3;
                } else {
                    int v1_4 = kotlin.text.StringsKt.toIntOrNull(v1_3);
                    if (v1_4 == 0) {
                    } else {
                        v1_5 = v1_4.intValue();
                    }
                }
                v0_6.M(v3_1, v1_5);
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
