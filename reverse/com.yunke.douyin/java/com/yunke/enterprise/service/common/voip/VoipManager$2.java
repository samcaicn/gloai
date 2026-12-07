package com.yunke.enterprise.service.common.voip;
 class VoipManager$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.voip.VoipManager this$0;

    VoipManager$2(com.yunke.enterprise.service.common.voip.VoipManager p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$onDelayTaskTriggered$0$com-yunke-enterprise-service-common-voip-VoipManager$2()
    {
        com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$mupdateVoipSupportPackages(this.this$0);
        com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$mtimerCheckVoip(this.this$0);
        return;
    }

    public void onDelayTaskTriggered(String p2)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$fgetexecutor(this.this$0).execute(new com.yunke.enterprise.service.common.voip.VoipManager$2$$ExternalSyntheticLambda0(this));
        return;
    }
}
