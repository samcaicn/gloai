package com.yunke.helper.compose.components;
final class AddWeworkGroupScreenKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic String c;
    final synthetic float d;
    final synthetic int e;

    AddWeworkGroupScreenKt$b(String p1, kotlin.jvm.functions.Function1 p2, String p3, float p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.compose.components.AddWeworkGroupScreenKt.CustomInput-gwO9Abs(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
