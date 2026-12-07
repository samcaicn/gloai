package com.yunke.enterprise.service.common.jitter_task;
 class JitterTask$1 implements com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener {
    final synthetic com.yunke.enterprise.service.common.jitter_task.JitterTask this$0;

    public JitterTask$1(com.yunke.enterprise.service.common.jitter_task.JitterTask p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.jitter_task.JitterTask$1 p0, String p1)
    {
        p0.lambda$onPhoneStateChanged$0(p1);
        return;
    }

    private synthetic void lambda$onPhoneStateChanged$0(String p4)
    {
        if (com.yunke.enterprise.service.common.jitter_task.JitterTask.c(this.this$0)) {
            boolean v0_4 = com.yunke.enterprise.service.common.jitter_task.JitterTask.f(this.this$0).onExecute(this.this$0);
            String v1_1 = new StringBuilder("onPhoneStateChanged taskId: ");
            v1_1.append(com.yunke.enterprise.service.common.jitter_task.JitterTask.h(this.this$0));
            v1_1.append(" isContinue: ");
            v1_1.append(v0_4);
            v1_1.append(" changeType: ");
            v1_1.append(p4);
            com.elvishew.xlog.XLog$Log.d("JitterTask", v1_1.toString());
            if (!v0_4) {
                com.yunke.enterprise.service.common.jitter_task.JitterTask.i(this.this$0);
            }
            return;
        } else {
            return;
        }
    }

    public void onPhoneStateChanged(String p4)
    {
        com.yunke.enterprise.service.common.jitter_task.JitterTask.e(this.this$0).post(new com.yunke.enterprise.service.common.jitter_task.a(0, p4, this));
        return;
    }
}
