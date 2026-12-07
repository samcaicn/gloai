package com.yunke.helper.compose.components;
final class ThrottleClickableKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.compose.components.ThrottleState a;
    final synthetic long b;
    final synthetic androidx.compose.runtime.State c;

    ThrottleClickableKt$a(com.yunke.helper.compose.components.ThrottleState p1, long p2, androidx.compose.runtime.State p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (this.a.c(this.b)) {
            com.yunke.helper.compose.components.ThrottleClickableKt.access$throttleClickable$lambda$0(this.c).invoke();
        }
        return;
    }
}
