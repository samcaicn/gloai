package com.yunke.enterprise.service.common.voip;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic e(Object p1, int p2, Object p3)
    {
        this.a = p2;
        this.b = p1;
        this.c = p3;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.voip.VoipManager$3.a(((com.yunke.enterprise.service.common.voip.VoipManager$3) this.b), ((android.content.Intent) this.c));
                return;
            case 1:
                com.yunke.enterprise.service.common.voip.VoipManager.e(((com.yunke.enterprise.service.common.voip.VoipManager) this.b), ((java.util.List) this.c));
                return;
            default:
                com.yunke.enterprise.service.common.voip.VoipManager.d(((com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener) this.b), ((java.util.List) this.c));
                return;
        }
    }
}
