package com.yunke.rpa.business.datareport;
public final class c implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.datareport.d a;

    public c(com.yunke.rpa.business.datareport.d p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p8, kotlin.coroutines.c p9)
    {
        kotlin.l v7_1 = this.a;
        kotlinx.coroutines.u1 v8_0 = v7_1.h;
        if (v8_0 != null) {
            kotlinx.coroutines.u1$a.b(v8_0, 0, 1, 0);
        }
        v7_1.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.datareport.LivingDataReportService$timerReport$1(v7_1, 0), 3, 0);
        return kotlin.l.a;
    }
}
