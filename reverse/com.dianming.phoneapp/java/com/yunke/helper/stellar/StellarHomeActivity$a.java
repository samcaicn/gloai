package com.yunke.helper.stellar;
final class StellarHomeActivity$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.stellar.StellarHomeActivity a;

    StellarHomeActivity$a(com.yunke.helper.stellar.StellarHomeActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1106940824, p5, -1, "com.yunke.helper.stellar.StellarHomeActivity.initView.<anonymous> (StellarHomeActivity.kt:40)");
            }
            com.yunke.helper.compose.theme.M3ThemeKt.WxzM3Theme(0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p4, 317380864, 1, new com.yunke.helper.stellar.StellarHomeActivity$a$a(this.a)), p4, 48, 1);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
