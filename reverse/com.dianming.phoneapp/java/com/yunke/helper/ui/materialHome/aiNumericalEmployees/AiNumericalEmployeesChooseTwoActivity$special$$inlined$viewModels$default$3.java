package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseTwoActivity$special$$inlined$viewModels$default$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.activity.ComponentActivity b;

    public AiNumericalEmployeesChooseTwoActivity$special$$inlined$viewModels$default$3(kotlin.jvm.functions.Function0 p1, androidx.activity.ComponentActivity p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invoke()
    {
        androidx.lifecycle.viewmodel.CreationExtras v0_0 = this.a;
        if (v0_0 != null) {
            androidx.lifecycle.viewmodel.CreationExtras v0_2 = ((androidx.lifecycle.viewmodel.CreationExtras) v0_0.invoke());
            if (v0_2 != null) {
                return v0_2;
            }
        }
        androidx.lifecycle.viewmodel.CreationExtras v0_4 = this.b.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "this.defaultViewModelCreationExtras");
        return v0_4;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
