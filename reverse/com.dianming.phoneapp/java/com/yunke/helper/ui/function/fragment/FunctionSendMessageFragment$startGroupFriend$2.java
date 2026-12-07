package com.yunke.helper.ui.function.fragment;
final class FunctionSendMessageFragment$startGroupFriend$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic java.util.List b;
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment c;

    FunctionSendMessageFragment$startGroupFriend$2(String p1, java.util.List p2, com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        androidx.fragment.app.FragmentActivity v1_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "json");
        Boolean v0_2 = com.yunke.helper.script.MassTextingScript.a.Q0(v1_0, 1, this.b);
        try {
            if (v0_2 != null) {
                com.yunke.helper.task.m4.O1();
                if (this.c.isAdded()) {
                    this.c.requireActivity().finish();
                }
            }
        } catch (Exception) {
        }
        return Boolean.valueOf(v0_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
