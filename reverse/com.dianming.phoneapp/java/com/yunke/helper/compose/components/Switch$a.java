package com.yunke.helper.compose.components;
final class Switch$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic boolean b;

    Switch$a(kotlin.jvm.functions.Function1 p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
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
        this.a.invoke(Boolean.valueOf((this.b ^ 1)));
        return;
    }
}
