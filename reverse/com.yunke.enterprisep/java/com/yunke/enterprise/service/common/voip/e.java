package com.yunke.enterprise.service.common.voip;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic e(Object p1, Object p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        java.util.List v1_0 = this.c;
        com.yunke.enterprise.service.common.voip.VoipManager v2_1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.voip.VoipManager$3.a(((com.yunke.enterprise.service.common.voip.VoipManager$3) v2_1), ((android.content.Intent) v1_0));
                return;
            case 1:
                com.yunke.enterprise.service.common.voip.VoipManager.f(((com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener) v2_1), ((java.util.List) v1_0));
                return;
            default:
                com.yunke.enterprise.service.common.voip.VoipManager.b(((com.yunke.enterprise.service.common.voip.VoipManager) v2_1), ((java.util.List) v1_0));
                return;
        }
    }
}
