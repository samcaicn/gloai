package com.yunke.enterprise.service.common.scheduler;
public class YkHandlerThread {
    private static final long MESSAGE_THREAD_QUIT_DELAY = 0;
    private static final String TAG = "CustomHandlerThread";
    private static final java.util.concurrent.atomic.AtomicInteger poolNumber;
    final android.os.Handler$Callback callback;
    private boolean closed;
    private boolean isDispatching;
    private final Object lock;
    volatile android.os.Handler mHandler;
    private final java.util.LinkedList messageQueue;
    private final Runnable quitTask;
    private final String threadName;
    private final long threadQuitDelay;

    static bridge synthetic boolean -$$Nest$fgetclosed(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0)
    {
        return p0.closed;
    }

    static bridge synthetic Object -$$Nest$fgetlock(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0)
    {
        return p0.lock;
    }

    static bridge synthetic java.util.LinkedList -$$Nest$fgetmessageQueue(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0)
    {
        return p0.messageQueue;
    }

    static bridge synthetic Runnable -$$Nest$fgetquitTask(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0)
    {
        return p0.quitTask;
    }

    static bridge synthetic void -$$Nest$fputisDispatching(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0, boolean p1)
    {
        p0.isDispatching = p1;
        return;
    }

    static bridge synthetic void -$$Nest$mcheckLooper(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0)
    {
        p0.checkLooper();
        return;
    }

    static bridge synthetic void -$$Nest$monDispatchMessage(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p0, android.os.Message p1)
    {
        p0.onDispatchMessage(p1);
        return;
    }

    static YkHandlerThread()
    {
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.poolNumber = new java.util.concurrent.atomic.AtomicInteger(1);
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.MESSAGE_THREAD_QUIT_DELAY = java.util.concurrent.TimeUnit.MINUTES.toMillis(1);
        return;
    }

    public YkHandlerThread(android.os.Handler$Callback p3, String p4)
    {
        this(p3, new StringBuilder("aht-").append(com.yunke.enterprise.service.common.scheduler.YkHandlerThread.poolNumber.getAndIncrement()).append("-").append(p4).toString(), com.yunke.enterprise.service.common.scheduler.YkHandlerThread.MESSAGE_THREAD_QUIT_DELAY);
        return;
    }

    public YkHandlerThread(android.os.Handler$Callback p2, String p3, long p4)
    {
        this.messageQueue = new java.util.LinkedList();
        this.lock = new Object();
        this.quitTask = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread$1(this);
        this.callback = p2;
        this.threadName = p3;
        this.threadQuitDelay = p4;
        return;
    }

    public YkHandlerThread(String p3)
    {
        this(0, p3);
        return;
    }

    private void checkLooper()
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            if ((!this.isDispatching) && (this.messageQueue.isEmpty())) {
                this.mHandler.removeCallbacks(this.quitTask);
                this.mHandler.postDelayed(this.quitTask, this.threadQuitDelay);
            }
            return;
        }
    }

    private void initHandlerLocked()
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            if (this.mHandler == null) {
                android.os.Looper v0_2 = new android.os.HandlerThread(this.threadName);
                v0_2.start();
                this.mHandler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread$2(this, v0_2.getLooper(), this.callback);
            }
            return;
        }
    }

    private void onAddMessage(android.os.Message p2)
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            this.messageQueue.add(p2);
            this.mHandler.removeCallbacks(this.quitTask);
            return;
        }
    }

    private void onDispatchMessage(android.os.Message p3)
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            String v0_1 = this.messageQueue.iterator();
            while (v0_1.hasNext()) {
                if (((android.os.Message) v0_1.next()) == p3) {
                    v0_1.remove();
                    break;
                }
            }
            return;
        }
    }

    private void onRemoveMessage(int p4, Object p5, Runnable p6)
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            java.util.Iterator v0_1 = this.messageQueue.iterator();
            while (v0_1.hasNext()) {
                Object v1_2 = ((android.os.Message) v0_1.next());
                if (p6 == null) {
                    if ((v1_2.what == p4) && ((p5 == null) || (v1_2.obj == p5))) {
                        v0_1.remove();
                    }
                } else {
                    if ((v1_2.getCallback() == p6) && ((p5 == null) || (v1_2.obj == p5))) {
                        v0_1.remove();
                    }
                }
            }
            this.checkLooper();
            return;
        }
    }

    private void onRemoveMessage(Object p3)
    {
        if (!Thread.holdsLock(this.lock)) {
            throw new IllegalStateException("lock not possessed");
        } else {
            String v0_1 = this.messageQueue.iterator();
            while (v0_1.hasNext()) {
                Object v1_1 = v0_1.next();
                if ((p3 == null) || (((android.os.Message) v1_1).obj == p3)) {
                    v0_1.remove();
                }
            }
            this.checkLooper();
            return;
        }
    }

    public boolean hasCallbacks(Runnable p5)
    {
        try {
            if (this.mHandler != null) {
                java.util.Iterator v1_2 = this.messageQueue.iterator();
                while (v1_2.hasNext()) {
                    if (((android.os.Message) v1_2.next()).getCallback() == p5) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } catch (int v5_2) {
            throw v5_2;
        }
    }

    public final boolean hasMessages(int p3)
    {
        try {
            if ((this.mHandler == null) || (!this.mHandler.hasMessages(p3))) {
                int v3_3 = 0;
            } else {
                v3_3 = 1;
            }
        } catch (int v3_1) {
            throw v3_1;
        }
        return v3_3;
    }

    public final void post(Runnable p3)
    {
        this.sendMessage(android.os.Message.obtain(0, p3));
        return;
    }

    public final void postDelayed(Runnable p3, long p4)
    {
        this.sendMessageDelayed(android.os.Message.obtain(0, p3), p4);
        return;
    }

    public void quit()
    {
        try {
            this.closed = 1;
            this.lock.notifyAll();
        } catch (int v1_3) {
            throw v1_3;
        }
        if (this.mHandler != null) {
            this.messageQueue.clear();
            this.mHandler.getLooper().quit();
            this.mHandler = 0;
        }
        return;
    }

    public final void removeCallbacks(Runnable p4)
    {
        try {
            if ((this.mHandler != null) && (p4 != null)) {
                this.onRemoveMessage(0, 0, p4);
                this.mHandler.removeCallbacks(p4);
            }
        } catch (Throwable v4_1) {
            throw v4_1;
        }
        return;
    }

    public final void removeCallbacks(Runnable p3, Object p4)
    {
        try {
            if ((this.mHandler != null) && (p3 != null)) {
                this.onRemoveMessage(0, p4, p3);
                this.mHandler.removeCallbacks(p3, p4);
            }
        } catch (Throwable v3_1) {
            throw v3_1;
        }
        return;
    }

    public final void removeCallbacksAndMessages(Object p1)
    {
        this.removeMessageAndCallback(p1);
        return;
    }

    public final void removeMessage(int p4, Object p5)
    {
        try {
            if (this.mHandler != null) {
                this.onRemoveMessage(p4, p5, 0);
                this.mHandler.removeMessages(p4, p5);
            }
        } catch (Throwable v4_1) {
            throw v4_1;
        }
        return;
    }

    public final void removeMessageAndCallback(Object p3)
    {
        try {
            if (this.mHandler != null) {
                this.onRemoveMessage(p3);
                this.mHandler.removeCallbacksAndMessages(p3);
            }
        } catch (Throwable v3_1) {
            throw v3_1;
        }
        return;
    }

    public final void removeMessages(int p4)
    {
        try {
            if (this.mHandler != null) {
                this.onRemoveMessage(p4, 0, 0);
                this.mHandler.removeMessages(p4);
            }
        } catch (Throwable v4_1) {
            throw v4_1;
        }
        return;
    }

    public final boolean runWithScissors(Runnable p4, long p5)
    {
        if (!p4) {
            throw new IllegalArgumentException("runnable must not be null");
        } else {
            if (p5 < 0) {
                throw new IllegalArgumentException("timeout must be non-negative");
            } else {
                if ((this.mHandler == null) || (android.os.Looper.myLooper() != this.mHandler.getLooper())) {
                    Throwable v1_2 = 0;
                } else {
                    v1_2 = p4;
                }
                if (v1_2 == null) {
                    return new com.yunke.enterprise.service.common.scheduler.YkHandlerThread$BlockingRunnable(this, p4).postAndWait(this, p5);
                } else {
                    v1_2.run();
                    return 1;
                }
            }
        }
    }

    public final boolean sendEmptyMessage(int p3)
    {
        return this.sendEmptyMessageDelayed(p3, 0);
    }

    public final boolean sendEmptyMessageDelayed(int p3, long p4)
    {
        return this.sendMessageDelayed(android.os.Message.obtain(0, p3), p4);
    }

    public final boolean sendMessage(android.os.Message p3)
    {
        return this.sendMessageDelayed(p3, 0);
    }

    public final boolean sendMessageAtTime(android.os.Message p4, long p5)
    {
        try {
            if (!this.closed) {
                boolean v5_1 = (p5 - android.os.SystemClock.uptimeMillis());
                this.initHandlerLocked();
                if (this.mHandler.sendMessageDelayed(p4, v5_1)) {
                    this.onAddMessage(p4);
                }
                return 1;
            } else {
                p4.recycle();
                return 0;
            }
        } catch (int v4_3) {
            throw v4_3;
        }
    }

    public final boolean sendMessageDelayed(android.os.Message p4, long p5)
    {
        if (p5 < 0) {
            p5 = 0;
        }
        return this.sendMessageAtTime(p4, (android.os.SystemClock.uptimeMillis() + p5));
    }
}
