package com.yunke.enterprise.service.common.scheduler;
 class SerialExecutor$2 implements java.util.concurrent.RejectedExecutionHandler {

    public SerialExecutor$2()
    {
        return;
    }

    public void rejectedExecution(Runnable p9, java.util.concurrent.ThreadPoolExecutor p10)
    {
        com.elvishew.xlog.XLog$Log.i("SerialExecutor", "Exceeded ThreadPoolExecutor pool size");
        if (com.yunke.enterprise.service.common.scheduler.SerialExecutor.a() == null) {
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.e(new java.util.concurrent.LinkedBlockingQueue());
            java.util.concurrent.ThreadPoolExecutor v10_6 = new java.util.concurrent.ThreadPoolExecutor;
            v10_6(5, 5, 3, java.util.concurrent.TimeUnit.SECONDS, com.yunke.enterprise.service.common.scheduler.SerialExecutor.b(), com.yunke.enterprise.service.common.scheduler.SerialExecutor.c());
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.d(v10_6);
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.a().allowCoreThreadTimeOut(1);
        }
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.a().execute(p9);
        return;
    }
}
