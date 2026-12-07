package com.yunke.versioncontrol.manager;
 class YunkeThreadManager$RejectPolicy implements java.util.concurrent.RejectedExecutionHandler {

    private YunkeThreadManager$RejectPolicy()
    {
        return;
    }

    public synthetic YunkeThreadManager$RejectPolicy(com.yunke.versioncontrol.manager.YunkeThreadManager$1 p1)
    {
        return;
    }

    public void rejectedExecution(Runnable p3, java.util.concurrent.ThreadPoolExecutor p4)
    {
        p4 = com.yunke.versioncontrol.manager.YunkeThreadManager.access$100();
        StringBuilder v0_1 = new StringBuilder("Task rejected: ");
        v0_1.append(p3.toString());
        com.elvishew.xlog.XLog$Log.w(p4, v0_1.toString());
        com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
        System.gc();
        return;
    }
}
