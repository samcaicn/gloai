package com.yunke.enterprise.service.common.scheduler;
 class AlarmScheduler$1 extends android.content.BroadcastReceiver {

    AlarmScheduler$1()
    {
        return;
    }

    static synthetic void lambda$onReceive$0(android.content.Intent p3, android.content.Context p4)
    {
        String v3_1 = p3.getStringExtra("task_id");
        com.elvishew.xlog.XLog$Log.d("AlarmScheduler", new StringBuilder("onReceive task timer complete: ").append(v3_1).toString());
        if (v3_1 != null) {
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v0_3 = ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.-$$Nest$sfgetsCallbacks().get(v3_1));
            if (v0_3 != null) {
                com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "onReceive onDelayTaskTriggered");
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.-$$Nest$smonDelayTaskTriggered(p4, v0_3, v3_1);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.-$$Nest$sfgetsHandler().post(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1$$ExternalSyntheticLambda0(p4, p3));
        return;
    }
}
