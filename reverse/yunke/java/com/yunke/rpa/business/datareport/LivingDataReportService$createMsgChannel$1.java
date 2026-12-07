package com.yunke.rpa.business.datareport;
final class LivingDataReportService$createMsgChannel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.rpa.business.datareport.d this$0;

    public LivingDataReportService$createMsgChannel$1(com.yunke.rpa.business.datareport.d p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "batch");
        String v3_5 = this.this$0.r.incrementAndGet();
        if ((v3_5 != 1) && ((v3_5 % 20) != 0)) {
            return;
        } else {
            Object[] v4_1 = p4.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("LivingDataReportService: 互动上报队列已满，丢弃最旧批次(约 ");
            v1_1.append(v4_1);
            v1_1.append(" 条)，累计 ");
            v1_1.append(v3_5);
            v1_1.append(" 批");
            Object[] v4_4 = new Object[0];
            timber.log.Timber.a.r(v1_1.toString(), v4_4);
            return;
        }
    }
}
