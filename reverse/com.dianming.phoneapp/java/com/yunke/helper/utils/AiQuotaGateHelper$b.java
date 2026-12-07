package com.yunke.helper.utils;
final class AiQuotaGateHelper$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.app.Activity a;
    final synthetic kotlin.jvm.functions.Function0 b;

    AiQuotaGateHelper$b(android.app.Activity p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "state");
        com.yunke.helper.utils.AiQuotaGateHelper.k(com.yunke.helper.utils.AiQuotaGateHelper.a, this.a, p9, this.b, 0, 8, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.utils.AiQuotaGateHelper$QuotaState) p1));
        return kotlin.Unit.INSTANCE;
    }
}
