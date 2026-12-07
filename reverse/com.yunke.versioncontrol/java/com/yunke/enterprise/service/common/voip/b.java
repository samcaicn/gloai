package com.yunke.enterprise.service.common.voip;
public final synthetic class b implements java.util.function.BiConsumer {
    public final synthetic com.yunke.enterprise.service.common.voip.VoipManager a;
    public final synthetic java.util.concurrent.atomic.AtomicBoolean b;

    public synthetic b(com.yunke.enterprise.service.common.voip.VoipManager p1, java.util.concurrent.atomic.AtomicBoolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void accept(Object p3, Object p4)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.c(this.a, this.b, ((String) p3), ((String) p4));
        return;
    }
}
