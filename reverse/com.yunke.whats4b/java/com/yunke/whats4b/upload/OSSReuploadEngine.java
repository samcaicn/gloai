package com.yunke.whats4b.upload;
 class OSSReuploadEngine {
    private static volatile com.yunke.whats4b.upload.OSSReuploadEngine mInstance;
    private static Object mInstanceLock;
    private android.content.Context mContext;
    private Object mContextLock;
    private com.yunke.whats4b.upload.OSSReuploadEngine$ReuploadThread mReuploadThread;
    private Object mReuploadThreadLock;
    private java.util.Timer mTimer;
    private Object mTimerLock;
    private java.util.TimerTask mTimerTask;

    static OSSReuploadEngine()
    {
        com.yunke.whats4b.upload.OSSReuploadEngine.mInstanceLock = new Object();
        return;
    }

    private OSSReuploadEngine(android.content.Context p3)
    {
        this.mContext = 0;
        this.mContextLock = new Object();
        this.mTimer = 0;
        this.mTimerTask = 0;
        this.mTimerLock = new Object();
        this.mReuploadThread = 0;
        this.mReuploadThreadLock = new Object();
        this.mContext = p3;
        return;
    }

    static synthetic void access$000(com.yunke.whats4b.upload.OSSReuploadEngine p0)
    {
        p0.cancelReuploadTimer();
        return;
    }

    static synthetic void access$100(com.yunke.whats4b.upload.OSSReuploadEngine p0, String p1)
    {
        p0.startReuploadThread(p1);
        return;
    }

    static synthetic void access$200(com.yunke.whats4b.upload.OSSReuploadEngine p0, String p1)
    {
        p0.startReuploadTimer(p1);
        return;
    }

    private void cancelReuploadTimer()
    {
        try {
            java.util.Timer v1_0 = this.mTimerTask;
        } catch (java.util.Timer v1_1) {
            throw v1_1;
        }
        if (v1_0 != null) {
            v1_0.cancel();
            this.mTimerTask = 0;
        }
        java.util.Timer v1_2 = this.mTimer;
        if (v1_2 != null) {
            v1_2.cancel();
            this.mTimer = 0;
        }
        return;
    }

    public static com.yunke.whats4b.upload.OSSReuploadEngine getInstance(android.content.Context p2)
    {
        if (p2 != null) {
            if (com.yunke.whats4b.upload.OSSReuploadEngine.mInstance == null) {
                try {
                    if (com.yunke.whats4b.upload.OSSReuploadEngine.mInstance == null) {
                        com.yunke.whats4b.upload.OSSReuploadEngine.mInstance = new com.yunke.whats4b.upload.OSSReuploadEngine(p2);
                    }
                } catch (Throwable v2_3) {
                    throw v2_3;
                }
            }
            return com.yunke.whats4b.upload.OSSReuploadEngine.mInstance;
        } else {
            return com.yunke.whats4b.upload.OSSReuploadEngine.mInstance;
        }
    }

    private android.content.Context getmContext()
    {
        try {
            return this.mContext;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private boolean isReuploadThreadRunning()
    {
        try {
            int v1_2;
            int v1_0 = this.mReuploadThread;
        } catch (int v1_3) {
            throw v1_3;
        }
        if ((v1_0 == 0) || (!v1_0.isRunning())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    private boolean isReuploadTimerRunning()
    {
        try {
            int v1_1;
            if (this.mTimer == null) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
        } catch (int v1_2) {
            throw v1_2;
        }
        return v1_1;
    }

    private void startReuploadThread(String p4)
    {
        try {
            com.yunke.util.YunkeLog.v(p4, "sip call intercept OSSReuploadEngine.startReuploadThread: start the reupload thread.");
            String v1_3 = this.mReuploadThread;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
        if ((v1_3 == null) || (!v1_3.isRunning())) {
            String v1_1 = new com.yunke.whats4b.upload.OSSReuploadEngine$ReuploadThread(this, this.mContext, p4);
            this.mReuploadThread = v1_1;
            v1_1.start();
            return;
        } else {
            com.yunke.util.YunkeLog.e(p4, "sip call intercept OSSReuploadEngine.startReuploadThread: the reupload thread is running. ");
            return;
        }
    }

    private void startReuploadTimer(String p5)
    {
        this.cancelReuploadTimer();
        try {
            this.mTimerTask = new com.yunke.whats4b.upload.OSSReuploadEngine$1(this, p5);
            this.mTimer = new java.util.Timer();
            this.mTimer.schedule(this.mTimerTask, com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("CONFIG_REUPLOAD_TIMER_PERIOD", this.getmContext(), 600000));
            return;
        } catch (Throwable v5_2) {
            throw v5_2;
        }
    }

    public void startReupload(android.os.Bundle p3, String p4)
    {
        com.yunke.whats4b.upload.ReuploadActionBuilder.getInstance().saveReuploadInfo(this.mContext, p3, p4);
        if ((!this.isReuploadThreadRunning()) && (!this.isReuploadTimerRunning())) {
            this.startReuploadThread(p4);
            return;
        } else {
            com.yunke.util.YunkeLog.v(p4, new StringBuilder().append("sip call intercept OSSReuploadEngine.startReupload: the reupload is running. thread=").append(this.isReuploadTimerRunning()).append(" timer=").append(this.isReuploadTimerRunning()).toString());
            return;
        }
    }
}
