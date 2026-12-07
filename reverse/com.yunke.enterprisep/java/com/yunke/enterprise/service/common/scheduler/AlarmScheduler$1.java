package com.yunke.enterprise.service.common.scheduler;
 class AlarmScheduler$1 extends android.content.BroadcastReceiver {

    public AlarmScheduler$1()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0, android.content.Intent p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1.lambda$onReceive$0(p1, p0);
        return;
    }

    private static synthetic void lambda$onReceive$0(android.content.Intent p3, android.content.Context p4)
    {
        String v3_1 = p3.getStringExtra("task_id");
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v0_5 = new StringBuilder("onReceive task timer complete: ");
        v0_5.append(v3_1);
        com.elvishew.xlog.XLog$Log.d("AlarmScheduler", v0_5.toString());
        if (v3_1 != null) {
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v0_3 = ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.h().get(v3_1));
            if (v0_3 != null) {
                com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "onReceive onDelayTaskTriggered");
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.j(p4, v0_3, v3_1);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.i().post(new com.yunke.enterprise.service.common.scheduler.c(p5, p4, 0));
        return;
    }
}
