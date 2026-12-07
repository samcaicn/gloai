package com.yunke.enterprise.service.common.jitter_task;
 class JitterTask$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.jitter_task.JitterTask this$0;

    public JitterTask$2(com.yunke.enterprise.service.common.jitter_task.JitterTask p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.jitter_task.JitterTask$2 p0, String p1)
    {
        p0.lambda$onDelayTaskTriggered$0(p1);
        return;
    }

    private synthetic void lambda$onDelayTaskTriggered$0(String p4)
    {
        if (com.yunke.enterprise.service.common.jitter_task.JitterTask.c(this.this$0)) {
            String v0_6 = com.yunke.enterprise.service.common.jitter_task.JitterTask.f(this.this$0).onExecute(this.this$0);
            long v1_1 = new StringBuilder("onDelayTaskTriggered taskId: ");
            v1_1.append(p4);
            v1_1.append(" isContinue: ");
            v1_1.append(v0_6);
            v1_1.append(" retryCount: ");
            v1_1.append(com.yunke.enterprise.service.common.jitter_task.JitterTask.g(this.this$0).getRetryIndex());
            com.elvishew.xlog.XLog$Log.d("JitterTask", v1_1.toString());
            if (v0_6 == null) {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.i(this.this$0);
                return;
            } else {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.g(this.this$0).incrementRetryCount();
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(com.yunke.enterprise.service.common.jitter_task.JitterTask.d(this.this$0), com.yunke.enterprise.service.common.jitter_task.JitterTask.h(this.this$0), com.yunke.enterprise.service.common.jitter_task.JitterTask.g(this.this$0).getDuration(), this);
                return;
            }
        } else {
            return;
        }
    }

    public void onDelayTaskTriggered(String p4)
    {
        com.yunke.enterprise.service.common.jitter_task.JitterTask.e(this.this$0).post(new com.yunke.enterprise.service.common.jitter_task.b(this, p4, 1));
        return;
    }
}
