package com.yunke.helper.compose.components;
final class FunctionFirstKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    FunctionFirstKt$b(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p2)
    {
        com.yunke.helper.compose.components.FunctionFirstKt.access$FunctionFirstPreview$lambda$3(this.a, p2);
        return;
    }
}
