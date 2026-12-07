package com.yunke.enterprise.service.common.jitter_task;
 class JitterTask$2 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic com.yunke.enterprise.service.common.jitter_task.JitterTask this$0;

    JitterTask$2(com.yunke.enterprise.service.common.jitter_task.JitterTask p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$onDelayTaskTriggered$0$com-yunke-enterprise-service-common-jitter_task-JitterTask$2(String p4)
    {
        if (com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetisRunning(this.this$0)) {
            String v0_6 = com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmJitterCallback(this.this$0).onExecute(this.this$0);
            com.elvishew.xlog.XLog$Log.d("JitterTask", new StringBuilder("onDelayTaskTriggered taskId: ").append(p4).append(" isContinue: ").append(v0_6).append(" retryCount: ").append(com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmRetryPeriod(this.this$0).getRetryIndex()).toString());
            if (v0_6 == null) {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$mstopTaskInner(this.this$0);
                return;
            } else {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmRetryPeriod(this.this$0).incrementRetryCount();
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmContext(this.this$0), com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmTaskId(this.this$0), com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmRetryPeriod(this.this$0).getDuration(), this);
                return;
            }
        } else {
            return;
        }
    }

    public void onDelayTaskTriggered(String p3)
    {
        com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmHandlerThread(this.this$0).post(new com.yunke.enterprise.service.common.jitter_task.JitterTask$2$$ExternalSyntheticLambda0(this, p3));
        return;
    }
}
