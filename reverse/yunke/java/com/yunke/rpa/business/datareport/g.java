package com.yunke.rpa.business.datareport;
public final class g implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.datareport.h a;

    public g(com.yunke.rpa.business.datareport.h p1)
    {
        this.a = p1;
        return;
    }

    public final kotlin.l a(String p3)
    {
        this.a.e = p3;
        Object[] v0_3 = new StringBuilder();
        v0_3.append("生成直播间ID成功---");
        v0_3.append(p3);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.k(v0_3.toString(), v0_1);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((String) p1));
    }
}
