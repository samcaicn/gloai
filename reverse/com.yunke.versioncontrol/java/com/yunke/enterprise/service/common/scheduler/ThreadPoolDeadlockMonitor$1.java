package com.yunke.enterprise.service.common.scheduler;
 class ThreadPoolDeadlockMonitor$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor this$0;

    public ThreadPoolDeadlockMonitor$1(com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor.e(this.this$0);
            return;
        } catch (Throwable v0_1) {
            com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "检查出现异常: ", v0_1);
            return;
        }
    }
}
