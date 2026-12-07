package com.yunke.helper.utils;
final class AiQuotaGateHelper$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.lxj.xpopup.impl.LoadingPopupView a;
    final synthetic android.app.Activity b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic kotlin.jvm.functions.Function0 d;

    AiQuotaGateHelper$a(com.lxj.xpopup.impl.LoadingPopupView p1, android.app.Activity p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "state");
        this.a.t();
        com.yunke.helper.utils.AiQuotaGateHelper.d(0);
        com.yunke.helper.utils.AiQuotaGateHelper.a(com.yunke.helper.utils.AiQuotaGateHelper.a, this.b, p5, this.c, this.d);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.utils.AiQuotaGateHelper$QuotaState) p1));
        return kotlin.Unit.INSTANCE;
    }
}
