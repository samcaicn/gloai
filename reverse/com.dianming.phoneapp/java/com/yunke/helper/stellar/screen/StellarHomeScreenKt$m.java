package com.yunke.helper.stellar.screen;
final class StellarHomeScreenKt$m extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.stellar.StellarViewModel a;

    StellarHomeScreenKt$m(com.yunke.helper.stellar.StellarViewModel p1)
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
        this.a.e().setValue(p2);
        return;
    }
}
