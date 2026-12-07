package com.yunke.helper.ui.inputAdd;
final class InputNumberActivity$processInput$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.inputAdd.InputNumberActivity a;

    InputNumberActivity$processInput$3(com.yunke.helper.ui.inputAdd.InputNumberActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((String) p1));
    }

    public final String invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "line");
        try {
            return com.yunke.helper.ui.inputAdd.InputNumberActivity.N(this.a).replace(kotlin.text.StringsKt.trim(com.yunke.helper.ui.inputAdd.InputNumberActivity.M(this.a).replace(com.yunke.helper.ui.inputAdd.InputNumberActivity.O(this.a).replace(p4, " "), "")).toString(), " ");
        } catch (Exception) {
            return "";
        }
    }
}
