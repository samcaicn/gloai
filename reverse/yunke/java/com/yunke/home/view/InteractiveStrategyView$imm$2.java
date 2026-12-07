package com.yunke.home.view;
final class InteractiveStrategyView$imm$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic android.content.Context $context;

    public InteractiveStrategyView$imm$2(android.content.Context p1)
    {
        this.$context = p1;
        super(0);
        return;
    }

    public final android.view.inputmethod.InputMethodManager invoke()
    {
        android.view.inputmethod.InputMethodManager v1_2 = this.$context.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return ((android.view.inputmethod.InputMethodManager) v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
