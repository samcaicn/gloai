package com.yunke.dispatcher.api.assist.wrapper;
public class AssistCallWrapper$TaskSync {
    private static final java.util.concurrent.atomic.AtomicLong sIdCounter;
    private final android.os.Bundle bundle;
    private final java.util.concurrent.CountDownLatch countDownLatch;
    private final String key;
    private com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener listener;
    private final ref.WeakReference messengerWeakReference;
    private final java.util.concurrent.atomic.AtomicReference resultData;
    private final java.util.Map taskSyncMap;
    private final long timeOut;

    static AssistCallWrapper$TaskSync()
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync.sIdCounter = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public AssistCallWrapper$TaskSync(android.os.Messenger p7, java.util.Map p8, android.os.Bundle p9)
    {
        this(p7, p8, p9, 500);
        return;
    }

    public AssistCallWrapper$TaskSync(android.os.Messenger p3, java.util.Map p4, android.os.Bundle p5, long p6)
    {
        this.countDownLatch = new java.util.concurrent.CountDownLatch(1);
        this.resultData = new java.util.concurrent.atomic.AtomicReference();
        try {
            this.messengerWeakReference = new ref.WeakReference(p3);
            Throwable v3_2 = new StringBuilder();
            v3_2.append(com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageName());
            v3_2.append(System.currentTimeMillis());
            v3_2.append(Thread.currentThread().getName());
            v3_2.append(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync.sIdCounter.getAndIncrement());
            Throwable v3_3 = v3_2.toString();
            this.key = v3_3;
            this.taskSyncMap = p4;
            this.bundle = p5;
        } catch (Throwable v3_4) {
            throw v3_4;
        }
        if (p6 <= 0) {
            p6 = 500;
        } else {
        }
        this.timeOut = p6;
        this.listener = new com.yunke.dispatcher.api.assist.wrapper.c(this);
        p4.put(v3_3, this);
        return;
    }

    public static synthetic void a(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync p1, Object p2)
    {
        if (p1.resultData.get() == null) {
            p1.resultData.set(p2);
            p1.countDownLatch.countDown();
        }
        return;
    }

    private void release()
    {
        try {
            java.util.Map v0 = this.taskSyncMap;
        } catch (Throwable) {
            return;
        }
        if (v0 == null) {
            return;
        } else {
            v0.remove(this.key);
            return;
        }
    }

    private boolean sendMessage()
    {
        int v0_4 = ((android.os.Messenger) this.messengerWeakReference.get());
        if (v0_4 != 0) {
            android.os.Message v1_1 = new android.os.Message();
            android.os.Bundle v2_3 = this.bundle;
            if (v2_3 != null) {
                v2_3.putString("EXTRA_KEY", this.getKey());
                v1_1.setData(this.bundle);
            } else {
                v1_1.setData(new android.os.Bundle());
            }
            v0_4.send(v1_1);
            return 1;
        } else {
            return 0;
        }
    }

    public boolean aSync(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener p2)
    {
        if (p2 != 0) {
            this.listener = p2;
        }
        if (this.sendMessage()) {
            return 1;
        } else {
            this.listener.onGetData(0);
            return 0;
        }
    }

    public Object getData()
    {
        try {
            if (this.sendMessage()) {
                if (!this.countDownLatch.await(this.timeOut, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    String v1_1 = new StringBuilder();
                    v1_1.append("time out key: ");
                    v1_1.append(this.key);
                    com.yunke.dispatcher.api.AssistLog.info("AssistCallWrapper", v1_1.toString());
                    com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.actionCancel(((android.os.Messenger) this.messengerWeakReference.get()), this.key);
                }
                this.release();
                return this.resultData.get();
            } else {
                Object v0_9 = this.resultData.get();
                this.release();
                return v0_9;
            }
        } catch (Object v0_4) {
            this.release();
            throw v0_4;
        }
    }

    public String getKey()
    {
        return this.key;
    }

    public com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener getListener()
    {
        return this.listener;
    }
}
