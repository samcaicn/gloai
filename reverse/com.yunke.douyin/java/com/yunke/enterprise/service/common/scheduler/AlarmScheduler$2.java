package com.yunke.enterprise.service.common.scheduler;
 class AlarmScheduler$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback val$callback;
    final synthetic android.content.Context val$context;
    final synthetic long val$intervalMillis;
    final synthetic String val$taskId;

    AlarmScheduler$2(com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p1, android.content.Context p2, String p3, long p4)
    {
        this.val$callback = p1;
        this.val$context = p2;
        this.val$taskId = p3;
        this.val$intervalMillis = p4;
        return;
    }

    synthetic void lambda$onDelayTaskTriggered$0$com-yunke-enterprise-service-common-scheduler-AlarmScheduler$2(android.content.Context p1, String p2, long p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.-$$Nest$smscheduleOneTimeInner(p1, p2, p3, this);
        return;
    }

    public void onDelayTaskTriggered(String p8)
    {
        this.val$callback.onDelayTaskTriggered(p8);
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread v8_1 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.-$$Nest$sfgetsHandler();
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2$$ExternalSyntheticLambda0 v6 = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2$$ExternalSyntheticLambda0;
        v6(this, this.val$context, this.val$taskId, this.val$intervalMillis);
        v8_1.post(v6);
        return;
    }
}
