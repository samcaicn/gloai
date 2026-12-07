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

    public static synthetic void $r8$lambda$EY2YC4KJAbeoGkzgrd5c_ytV6cM(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        p0.stopTaskInner();
        return;
    }

    static bridge synthetic boolean -$$Nest$fgetisRunning(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.isRunning;
    }

    static bridge synthetic android.content.Context -$$Nest$fgetmContext(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mContext;
    }

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread -$$Nest$fgetmHandlerThread(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mHandlerThread;
    }

    static bridge synthetic com.yunke.enterprise.service.common.jitter_task.JitterCallback -$$Nest$fgetmJitterCallback(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mJitterCallback;
    }

    static bridge synthetic com.yunke.enterprise.service.common.jitter_task.RetryPeriod -$$Nest$fgetmRetryPeriod(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mRetryPeriod;
    }

    static bridge synthetic String -$$Nest$fgetmTaskId(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        return p0.mTaskId;
    }

    static bridge synthetic void -$$Nest$mstopTaskInner(com.yunke.enterprise.service.common.jitter_task.JitterTask p0)
    {
        p0.stopTaskInner();
        return;
    }

    public JitterTask(android.content.Context p8, String p9, com.yunke.enterprise.service.common.jitter_task.RetryPeriod p10, com.yunke.enterprise.service.common.jitter_task.JitterCallback p11)
    {
        this(p8, p9, 1, 1, p10, p11);
        return;
    }

    public JitterTask(android.content.Context p3, String p4, boolean p5, boolean p6, com.yunke.enterprise.service.common.jitter_task.RetryPeriod p7, com.yunke.enterprise.service.common.jitter_task.JitterCallback p8)
    {
        String v4_2 = new StringBuilder("JitterTask_").append(p4).append("_").append(android.os.SystemClock.elapsedRealtime()).toString();
        this.mTaskId = v4_2;
        this.mContext = p3;
        this.mRetryPeriod = p7;
        this.mJitterCallback = p8;
        this.isListenerWakeup = p5;
        this.isListenerConnected = p6;
        this.mHandlerThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(v4_2);
        return;
    }

    private void startTaskInner(boolean p7)
    {
        if (this.mContext != null) {
            String v0_8 = this.mJitterCallback;
            if (v0_8 != null) {
                if (!this.isRunning) {
                    this.isRunning = 1;
                    if (p7 != null) {
                        String v7_1 = v0_8.onExecute(this);
                        com.elvishew.xlog.XLog$Log.d("JitterTask", new StringBuilder("startTaskInner executeNow taskId: ").append(this.mTaskId).append(" isContinue: ").append(v7_1).toString());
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
                    com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("startTaskInner taskId: ").append(this.mTaskId).append(" isRunning:  success").toString());
                    return;
                } else {
                    com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("startTaskInner taskId: ").append(this.mTaskId).append(" is running").toString());
                    return;
                }
            }
        }
        com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("startTaskInner taskId: ").append(this.mTaskId).append(" param invalid").toString());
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
                com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("stopTaskInner taskId: ").append(this.mTaskId).append(" success").toString());
                return;
            } else {
                com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("stopTaskInner taskId: ").append(this.mTaskId).append(" is stopped").toString());
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.i("JitterTask", new StringBuilder("stopTaskInner taskId: ").append(this.mTaskId).append(" param invalid").toString());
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

    synthetic void lambda$startTask$0$com-yunke-enterprise-service-common-jitter_task-JitterTask(boolean p1)
    {
        this.startTaskInner(p1);
        return;
    }

    public void startTask(boolean p3)
    {
        this.mHandlerThread.post(new com.yunke.enterprise.service.common.jitter_task.JitterTask$$ExternalSyntheticLambda0(this, p3));
        return;
    }

    public void stopTask()
    {
        this.mHandlerThread.post(new com.yunke.enterprise.service.common.jitter_task.JitterTask$$ExternalSyntheticLambda1(this));
        return;
    }

    public String toString()
    {
        return new StringBuilder("JitterTask{mTaskId=\'").append(this.mTaskId).append("\', mRetryPeriod=").append(this.mRetryPeriod).append(", isListenerConnected=").append(this.isListenerConnected).append(", isListenerWakeup=").append(this.isListenerWakeup).append(", isRunning=").append(this.isRunning).append(", mJitterCallback=").append(this.mJitterCallback).append(", mContext=").append(this.mContext).append(125).toString();
    }
}
