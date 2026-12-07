package com.yunke.helper.ui.inputAdd;
final class InputNumberActivity$processInput$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$4 a;

    static InputNumberActivity$processInput$4()
    {
        com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$4.a = new com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$4();
        return;
    }

    InputNumberActivity$processInput$4()
    {
        super(1);
        return;
    }

    public final Boolean a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf((kotlin.text.StringsKt.isBlank(p2) ^ 1));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((String) p1));
    }
}
