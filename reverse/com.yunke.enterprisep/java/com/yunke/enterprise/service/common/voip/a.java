package com.yunke.enterprise.service.common.voip;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.enterprise.service.common.voip.VoipManager b;
    public final synthetic com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener c;

    public synthetic a(com.yunke.enterprise.service.common.voip.VoipManager p1, com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener v1 = this.c;
        com.yunke.enterprise.service.common.voip.VoipManager v2 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.voip.VoipManager.e(v2, v1);
                return;
            default:
                com.yunke.enterprise.service.common.voip.VoipManager.c(v2, v1);
                return;
        }
    }
}
