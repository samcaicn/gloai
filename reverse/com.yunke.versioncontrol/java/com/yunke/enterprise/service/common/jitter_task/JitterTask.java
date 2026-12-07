package com.yunke.enterprise.service.common.jitter_task;
public class JitterTask {
    private static final String TAG = "JitterTask";
    private final boolean isListenerConnected;
    private final boolean isListenerWakeup;
    private boolean isRunning;
    private final android.content.Context mContext;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread mHandlerThread;
    private final com.yunke.enterprise.service.common.jitter_task.JitterCallback mJitterCallback;
    private com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener mPhoneStateListener;
    private final com.yunke.enterprise.service.common.jitter_task.RetryPeriod mRetryPeriod;
    private final String mTaskId;

    public JitterTask(android.content.Context p8, String p9, com.yunke.enterprise.service.common.jitter_task.RetryPeriod p10, com.yunke.enterprise.service.common.jitter_task.JitterCallback p11)
    {
        this(p8, p9, 1, 1, p10, p11);
        return;
    }

    public JitterTask(android.content.Context p3, String p4, boolean p5, boolean p6, com.yunke.enterprise.service.common.jitter_task.RetryPeriod p7, com.yunke.enterprise.service.common.jitter_task.JitterCallback p8)
    {
        String v4_1 = B2.a.q("JitterTask_", p4, "_");
        v4_1.append(android.os.SystemClock.elapsedRealtime());
        String v4_2 = v4_1.toString();
        this.mTaskId = v4_2;
        this.mContext = p3;
        this.mRetryPeriod = p7;
        this.mJitterCallback = p8;
        this.isListenerWakeup = p5;
        this.isListenerConnected = p6;
        this.mHandlerThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(v4_2);
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        p0.stopTaskInner();
        return;
    }

    public static synthetic void b(com.yunke.enterprise.service.common.jitter_task.JitterTask p0, boolean p1)
    {
        p0.lambda$startTask$0(p1);
        return;
    }

    public static bridge synthetic boolean c(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.isRunning;
    }

    public static bridge synthetic android.content.Context d(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mContext;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread e(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mHandlerThread;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.jitter_task.JitterCallback f(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mJitterCallback;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.jitter_task.RetryPeriod g(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mRetryPeriod;
    }

    public static bridge synthetic String h(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mTaskId;
    }

    public static bridge synthetic void i(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        p0.stopTaskInner();
        return;
    }

    private synthetic void lambda$startTask$0(boolean p1)
    {
        this.startTaskInner(p1);
        return;
    }

    private void startTaskInner(boolean p7)
    {
        if (this.mContext != null) {
            String v0_5 = this.mJitterCallback;
            if (v0_5 != null) {
                if (!this.isRunning) {
                    this.isRunning = 1;
                    if (p7 != null) {
                        String v7_1 = v0_5.onExecute(this);
                        String v0_2 = new StringBuilder("startTaskInner executeNow taskId: ");
                        v0_2.append(this.mTaskId);
                        v0_2.append(" isContinue: ");
                        v0_2.append(v7_1);
                        com.elvishew.xlog.XLog$Log.d("JitterTask", v0_2.toString());
                        if (v7_1 == null) {
                            this.stopTask();
                            return;
                        }
                    }
                    if (((this.isListenerConnected) || (this.isListenerWakeup)) && (this.mPhoneStateListener == null)) {
                        this.mPhoneStateListener = new com.yunke.enterprise.service.common.jitter_task.JitterTask$1(this);
                        com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.getInstance().addListener(this.mContext, this.mPhoneStateListener);
                    }
                    if (this.mRetryPeriod != null) {
                        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(this.mContext, this.mTaskId, this.mRetryPeriod.getDuration(), new com.yunke.enterprise.service.common.jitter_task.JitterTask$2(this));
                    }
                    String v7_12 = new StringBuilder("startTaskInner taskId: ");
                    v7_12.append(this.mTaskId);
                    v7_12.append(" isRunning:  success");
                    com.elvishew.xlog.XLog$Log.i("JitterTask", v7_12.toString());
                    return;
                } else {
                    String v7_15 = new StringBuilder("startTaskInner taskId: ");
                    v7_15.append(this.mTaskId);
                    v7_15.append(" is running");
                    com.elvishew.xlog.XLog$Log.i("JitterTask", v7_15.toString());
                    return;
                }
            }
        }
        String v7_18 = new StringBuilder("startTaskInner taskId: ");
        v7_18.append(this.mTaskId);
        v7_18.append(" param invalid");
        com.elvishew.xlog.XLog$Log.i("JitterTask", v7_18.toString());
        return;
    }

    private void stopTaskInner()
    {
        if ((this.mContext != null) && (this.mJitterCallback != null)) {
            if (this.isRunning) {
                if (((this.isListenerConnected) || (this.isListenerWakeup)) && (this.mPhoneStateListener != null)) {
                    com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.getInstance().removeListener(this.mContext, this.mPhoneStateListener);
                    this.mPhoneStateListener = 0;
                }
                String v0_5 = this.mRetryPeriod;
                if (v0_5 != null) {
                    v0_5.resetRetryCount();
                    com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTask(this.mContext, this.mTaskId);
                }
                this.isRunning = 0;
                String v0_9 = new StringBuilder("stopTaskInner taskId: ");
                v0_9.append(this.mTaskId);
                v0_9.append(" success");
                com.elvishew.xlog.XLog$Log.i("JitterTask", v0_9.toString());
                return;
            } else {
                String v0_13 = new StringBuilder("stopTaskInner taskId: ");
                v0_13.append(this.mTaskId);
                v0_13.append(" is stopped");
                com.elvishew.xlog.XLog$Log.i("JitterTask", v0_13.toString());
                return;
            }
        } else {
            String v0_16 = new StringBuilder("stopTaskInner taskId: ");
            v0_16.append(this.mTaskId);
            v0_16.append(" param invalid");
            com.elvishew.xlog.XLog$Log.i("JitterTask", v0_16.toString());
            return;
        }
    }

    public String getTaskId()
    {
        return this.mTaskId;
    }

    public boolean isListenerConnected()
    {
        return this.isListenerConnected;
    }

    public boolean isListenerWakeup()
    {
        return this.isListenerWakeup;
    }

    public boolean isRunning()
    {
        return this.isRunning;
    }

    public void startTask(boolean p4)
    {
        this.mHandlerThread.post(new com.yunke.enterprise.service.common.jitter_task.a(this, p4, 0));
        return;
    }

    public void stopTask()
    {
        this.mHandlerThread.post(new D.a(this, 8));
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("JitterTask{mTaskId=\'");
        v0_1.append(this.mTaskId);
        v0_1.append("\', mRetryPeriod=");
        v0_1.append(this.mRetryPeriod);
        v0_1.append(", isListenerConnected=");
        v0_1.append(this.isListenerConnected);
        v0_1.append(", isListenerWakeup=");
        v0_1.append(this.isListenerWakeup);
        v0_1.append(", isRunning=");
        v0_1.append(this.isRunning);
        v0_1.append(", mJitterCallback=");
        v0_1.append(this.mJitterCallback);
        v0_1.append(", mContext=");
        v0_1.append(this.mContext);
        v0_1.append(125);
        return v0_1.toString();
    }
}
