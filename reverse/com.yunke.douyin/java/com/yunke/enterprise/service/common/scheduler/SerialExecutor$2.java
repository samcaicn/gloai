package com.yunke.enterprise.service.common.scheduler;
 class SerialExecutor$2 implements java.util.concurrent.RejectedExecutionHandler {

    SerialExecutor$2()
    {
        return;
    }

    public void rejectedExecution(Runnable p9, java.util.concurrent.ThreadPoolExecutor p10)
    {
        com.elvishew.xlog.XLog$Log.i("SerialExecutor", "Exceeded ThreadPoolExecutor pool size");
        if (com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfgetsBackupExecutor() == null) {
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfputsBackupExecutorQueue(new java.util.concurrent.LinkedBlockingQueue());
            java.util.concurrent.ThreadPoolExecutor v10_6 = new java.util.concurrent.ThreadPoolExecutor;
            v10_6(5, 5, 3, java.util.concurrent.TimeUnit.SECONDS, com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfgetsBackupExecutorQueue(), com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfgetsThreadFactory());
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfputsBackupExecutor(v10_6);
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfgetsBackupExecutor().allowCoreThreadTimeOut(1);
        }
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.-$$Nest$sfgetsBackupExecutor().execute(p9);
        return;
    }
}
