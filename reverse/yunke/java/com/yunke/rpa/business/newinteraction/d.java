package com.yunke.rpa.business.newinteraction;
public final class d implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.newinteraction.g a;

    public d(com.yunke.rpa.business.newinteraction.g p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p7, kotlin.coroutines.c p8)
    {
        kotlin.l v6_1 = this.a;
        kotlinx.coroutines.g.b(v6_1.b, 0, 0, new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1(v6_1, 0), 3, 0);
        return kotlin.l.a;
    }
}
