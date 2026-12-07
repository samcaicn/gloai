package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    FunctionStartIndexKt$g(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndexPreview$lambda$24(this.a, p2);
        return;
    }
}
