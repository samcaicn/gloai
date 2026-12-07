package com.yunke.oppo.voip;
public class YunkeThreadManager$ThreadPool {
    private int corePoolSize;
    private long keepAliveTime;
    private java.util.concurrent.ThreadPoolExecutor mExecutor;
    private int maximumPoolSize;

    private YunkeThreadManager$ThreadPool(int p1, int p2, long p3)
    {
        this.corePoolSize = p1;
        this.maximumPoolSize = p2;
        this.keepAliveTime = p3;
        return;
    }

    synthetic YunkeThreadManager$ThreadPool(int p1, int p2, long p3, com.yunke.oppo.voip.YunkeThreadManager$1 p5)
    {
        this(p1, p2, p3);
        return;
    }

    public void cancel(Runnable p2)
    {
        java.util.concurrent.BlockingQueue v0_0 = this.mExecutor;
        if (v0_0 != null) {
            v0_0.getQueue().remove(p2);
        }
        return;
    }

    public void execute(Runnable p11)
    {
        if (p11 != null) {
            if (this.mExecutor == null) {
                this.mExecutor = new java.util.concurrent.ThreadPoolExecutor(this.corePoolSize, this.maximumPoolSize, this.keepAliveTime, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.LinkedBlockingDeque(), java.util.concurrent.Executors.defaultThreadFactory(), new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy());
            }
            this.mExecutor.execute(p11);
            return;
        } else {
            return;
        }
    }
}
