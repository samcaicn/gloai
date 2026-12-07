package com.yunke.enterprise.service.common.voip;
public final synthetic class VoipManager$$ExternalSyntheticLambda3 implements java.lang.Runnable {
    public final synthetic com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener f$0;
    public final synthetic java.util.List f$1;

    public synthetic VoipManager$$ExternalSyntheticLambda3(com.yunke.enterprise.service.common.voip.VoipManager$VoipSupportListener p1, java.util.List p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.voip.VoipManager.lambda$notifyVoipSupportChange$3(this.f$0, this.f$1);
        return;
    }
}
