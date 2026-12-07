package com.yunke.versioncontrol.manager;
 class YunkeThreadManager$TaskWrapper implements java.lang.Runnable {
    private final Runnable originalTask;

    public YunkeThreadManager$TaskWrapper(Runnable p1)
    {
        this.originalTask = p1;
        return;
    }

    public void run()
    {
        try {
            this.originalTask.run();
            com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
            return;
        } catch (java.util.concurrent.atomic.AtomicInteger v0_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "OutOfMemoryError in task execution", v0_1);
            System.gc();
            com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
            return;
        } catch (java.util.concurrent.atomic.AtomicInteger v0_5) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Exception in task execution", v0_5);
        } catch (java.util.concurrent.atomic.AtomicInteger v0_2) {
            com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
            throw v0_2;
        }
    }
}
