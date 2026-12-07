package com.yunke.enterprise.service.common.voip;
 class VoipManager$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.voip.VoipManager this$0;

    public VoipManager$2(com.yunke.enterprise.service.common.voip.VoipManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.voip.VoipManager$2 p0)
    {
        p0.lambda$onDelayTaskTriggered$0();
        return;
    }

    private synthetic void lambda$onDelayTaskTriggered$0()
    {
        com.yunke.enterprise.service.common.voip.VoipManager.j(this.this$0);
        com.yunke.enterprise.service.common.voip.VoipManager.i(this.this$0);
        return;
    }

    public void onDelayTaskTriggered(String p2)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.g(this.this$0).execute(new com.yunke.enterprise.service.common.voip.d(this));
        return;
    }
}
