package com.yunke.enterprise.service.common.voip;
public final synthetic class c implements java.util.function.Consumer {
    public final synthetic java.util.List a;

    public synthetic c(java.util.List p1)
    {
        this.a = p1;
        return;
    }

    public final void accept(Object p2)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.a(((com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener) p2), this.a);
        return;
    }
}
