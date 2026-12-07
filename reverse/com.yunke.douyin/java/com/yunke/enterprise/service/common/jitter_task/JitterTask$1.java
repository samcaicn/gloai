package com.yunke.enterprise.service.common.jitter_task;
 class JitterTask$1 implements com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener {
    final synthetic com.yunke.enterprise.service.common.jitter_task.JitterTask this$0;

    JitterTask$1(com.yunke.enterprise.service.common.jitter_task.JitterTask p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$onPhoneStateChanged$0$com-yunke-enterprise-service-common-jitter_task-JitterTask$1(String p4)
    {
        if (com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetisRunning(this.this$0)) {
            boolean v0_4 = com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmJitterCallback(this.this$0).onExecute(this.this$0);
            com.elvishew.xlog.XLog$Log.d("JitterTask", new StringBuilder("onPhoneStateChanged taskId: ").append(com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmTaskId(this.this$0)).append(" isContinue: ").append(v0_4).append(" changeType: ").append(p4).toString());
            if (!v0_4) {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$mstopTaskInner(this.this$0);
            }
            return;
        } else {
            return;
        }
    }

    public void onPhoneStateChanged(String p3)
    {
        com.yunke.enterprise.service.common.jitter_task.JitterTask.-$$Nest$fgetmHandlerThread(this.this$0).post(new com.yunke.enterprise.service.common.jitter_task.JitterTask$1$$ExternalSyntheticLambda0(this, p3));
        return;
    }
}
