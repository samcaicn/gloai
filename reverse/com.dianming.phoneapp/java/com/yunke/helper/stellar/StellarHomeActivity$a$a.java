package com.yunke.helper.stellar;
final class StellarHomeActivity$a$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.stellar.StellarHomeActivity a;

    StellarHomeActivity$a$a(com.yunke.helper.stellar.StellarHomeActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        if (((p12 & 11) == 2) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(317380864, p12, -1, "com.yunke.helper.stellar.StellarHomeActivity.initView.<anonymous>.<anonymous> (StellarHomeActivity.kt:41)");
            }
            com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen(com.yunke.helper.stellar.StellarHomeActivity.J(this.a), new com.yunke.helper.stellar.StellarHomeActivity$a$a$a(this.a), new com.yunke.helper.stellar.StellarHomeActivity$a$a$b(this.a), new com.yunke.helper.stellar.StellarHomeActivity$a$a$c(this.a), new com.yunke.helper.stellar.StellarHomeActivity$a$a$d(this.a), new com.yunke.helper.stellar.StellarHomeActivity$a$a$e(this.a), 0, p11, 8, 64);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
