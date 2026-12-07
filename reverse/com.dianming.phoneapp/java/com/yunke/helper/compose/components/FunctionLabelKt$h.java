package com.yunke.helper.compose.components;
final class FunctionLabelKt$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    FunctionLabelKt$h(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p2)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.access$FunctionLabelPreview$lambda$14(this.a, p2);
        return;
    }
}
