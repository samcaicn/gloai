package com.yunke.helper.utils;
final class AiQuotaGateHelper$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.utils.AiQuotaGateHelper$c a;

    static AiQuotaGateHelper$c()
    {
        com.yunke.helper.utils.AiQuotaGateHelper$c.a = new com.yunke.helper.utils.AiQuotaGateHelper$c();
        return;
    }

    AiQuotaGateHelper$c()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        com.yunke.helper.utils.AiQuotaGateHelper.e(p3);
        com.yunke.helper.utils.AiQuotaGateHelper.f(0);
        java.util.Iterator v0_4 = new java.util.ArrayList(com.yunke.helper.utils.AiQuotaGateHelper.b());
        com.yunke.helper.utils.AiQuotaGateHelper.b().clear();
        java.util.Iterator v0_1 = v0_4.iterator();
        while (v0_1.hasNext()) {
            ((kotlin.jvm.functions.Function1) v0_1.next()).invoke(p3);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.utils.AiQuotaGateHelper$QuotaState) p1));
        return kotlin.Unit.INSTANCE;
    }
}
