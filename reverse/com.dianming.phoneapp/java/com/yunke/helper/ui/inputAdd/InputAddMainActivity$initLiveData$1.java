package com.yunke.helper.ui.inputAdd;
final class InputAddMainActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.inputAdd.InputAddMainActivity a;

    InputAddMainActivity$initLiveData$1(com.yunke.helper.ui.inputAdd.InputAddMainActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p2)
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.inputAdd.InputAddMainActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvCount.setText(String.valueOf(p2));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
