package com.yunke.enterprise.service.common.scheduler;
 class AlarmScheduler$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback val$callback;
    final synthetic android.content.Context val$context;
    final synthetic long val$intervalMillis;
    final synthetic String val$taskId;

    public AlarmScheduler$2(com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p1, android.content.Context p2, String p3, long p4)
    {
        this.val$callback = p1;
        this.val$context = p2;
        this.val$taskId = p3;
        this.val$intervalMillis = p4;
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2 p0, android.content.Context p1, String p2, long p3)
    {
        p0.lambda$onDelayTaskTriggered$0(p1, p2, p3);
        return;
    }

    private synthetic void lambda$onDelayTaskTriggered$0(android.content.Context p1, String p2, long p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.l(p1, p2, p3, this);
        return;
    }

    public void onDelayTaskTriggered(String p7)
    {
        this.val$callback.onDelayTaskTriggered(p7);
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.j().post(new com.yunke.enterprise.service.common.scheduler.a(this, this.val$context, this.val$taskId, this.val$intervalMillis));
        return;
    }
}
