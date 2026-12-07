package com.yunke.whats4b;
 class AudioRecordListener extends com.miui.enterprise.IAudioRecordListener$Stub implements com.yunke.whats4b.MyDBCallManager$AudioRecordInterceptControl {
    private static final String TAG = "AudioRecordListener";
    private com.yunke.whats4b.mydbcall.AudioRecordIntercept mAudioRecordIntercept;
    private java.util.ArrayList mAudioRecordInterceptDustbin;
    private Object mAudioRecordInterceptDustbinLock;
    private com.yunke.whats4b.MyDBCallManager$AudioTraceInterceptControl mAudioTraceInterceptController;
    private android.content.Context mContext;
    private long mDebugReadSize;
    private Object mDebugReadSizeLock;
    private int mStatus;
    private Object mStatusLock;

    AudioRecordListener()
    {
        this.mStatus = 1;
        this.mStatusLock = new Object();
        this.mAudioRecordIntercept = 0;
        this.mAudioRecordInterceptDustbin = new java.util.ArrayList();
        this.mAudioRecordInterceptDustbinLock = new Object();
        this.mContext = 0;
        this.mAudioTraceInterceptController = 0;
        this.mDebugReadSize = 0;
        this.mDebugReadSizeLock = new Object();
        return;
    }

    private void addDebugReadSize(long p4)
    {
        try {
            this.mDebugReadSize = (this.mDebugReadSize + p4);
            return;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    private void addDustbin(com.yunke.whats4b.mydbcall.AudioRecordIntercept p3)
    {
        try {
            if (p3 != null) {
                this.mAudioRecordInterceptDustbin.add(p3);
            }
        } catch (Throwable v3_1) {
            throw v3_1;
        }
        return;
    }

    private long getDebugReadSize()
    {
        try {
            return this.mDebugReadSize;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private int getmStatus()
    {
        try {
            return this.mStatus;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private void initDebugReadSize()
    {
        try {
            this.mDebugReadSize = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private void removeDustbin()
    {
        try {
            Throwable v1_2 = this.mAudioRecordInterceptDustbin.iterator();
        } catch (Throwable v1_1) {
            throw v1_1;
        }
        while (v1_2.hasNext()) {
            boolean v2_0 = ((com.yunke.whats4b.mydbcall.AudioRecordIntercept) v1_2.next());
            if ((v2_0) && (v2_0.isFinishedIntercept())) {
                v1_2.remove();
            }
        }
        return;
    }

    private void setStatus(int p2)
    {
        try {
            this.mStatus = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public long getCurrrentKey()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.getCurrrentKey: error went here.");
        return -1;
    }

    public void read(byte[] p7, int p8, int p9)
    {
        if ((p7 != 0) && (p7.length != 0)) {
            if ((p8 >= null) && (p8 <= p7.length)) {
                if ((p9 >= null) && (p9 <= p7.length)) {
                    int v2_0 = (p8 + p9);
                    if (v2_0 <= p7.length) {
                        com.yunke.whats4b.mydbcall.AudioRecordIntercept v1_0 = this.getmStatus();
                        if (v1_0 == 1) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.read: the record is stopped, restarted it.");
                            com.yunke.whats4b.mydbcall.AudioRecordIntercept v0_2 = new Long(System.currentTimeMillis());
                            com.yunke.whats4b.mydbcall.AudioRecordIntercept v1_3 = this.mAudioTraceInterceptController;
                            if (v1_3 != null) {
                                v1_3.interceptStart(v0_2.longValue());
                            }
                            com.yunke.whats4b.mydbcall.AudioRecordIntercept v1_5 = new com.yunke.whats4b.mydbcall.AudioRecordIntercept(this.mContext);
                            this.mAudioRecordIntercept = v1_5;
                            v1_5.start(v0_2.longValue());
                            this.setStatus(2);
                        } else {
                            if (v1_0 != 2) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.read: invalid stauts.");
                                return;
                            }
                        }
                        com.yunke.whats4b.mydbcall.AudioRecordIntercept v0_3 = this.mAudioRecordIntercept;
                        if (v0_3 != null) {
                            v0_3.interceptRecordAudioData(1, p8, p9, p7);
                        }
                        this.addDebugReadSize(((long) p9));
                        return;
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.read: offsetInBytes + sizeInBytes invalid. offsetInBytes + sizeInBytes=").append(v2_0).append(" len=").append(p7.length).toString());
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.read: sizeInBytes invalid. sizeInBytes=").append(p9).append(" len=").append(p7.length).toString());
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.read: offsetInBytes invalid. offsetInBytes=").append(p8).append(" len=").append(p7.length).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.read: audio data invalid.");
            return;
        }
    }

    public void release()
    {
        com.yunke.util.YunkeLog.i("MyDBCall", "sip call intercept AudioRecordListener.release: ");
        String v1_3 = this.getmStatus();
        if (v1_3 == 1) {
            this.removeDustbin();
            this.mAudioTraceInterceptController.interceptRelease();
            return;
        } else {
            if (v1_3 == 2) {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.release: the record is started, but is not stopped.");
                return;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.release: invalid stauts.");
                return;
            }
        }
    }

    void setAudioTrackInterceptController(com.yunke.whats4b.MyDBCallManager$AudioTraceInterceptControl p1)
    {
        this.mAudioTraceInterceptController = p1;
        return;
    }

    void setContext(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public void startRecording()
    {
        if (com.yunke.whats4b.mydbcall.AudioRecordIntercept.getIsAudioInterceptEnabled()) {
            if (this.mContext != null) {
                int v0_10 = this.getmStatus();
                if (v0_10 == 1) {
                    int v0_1 = this.mAudioRecordIntercept;
                    if (v0_1 != 0) {
                        if (!v0_1.isAudioInterceptStopped()) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.startRecording: the recording has already started.");
                            return;
                        } else {
                            this.mAudioRecordIntercept = 0;
                        }
                    }
                    this.setStatus(2);
                    this.initDebugReadSize();
                    int v0_5 = Long.valueOf(com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker.getInstance().requestKey(1));
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.startRecording: key=").append(v0_5).toString());
                    com.yunke.whats4b.mydbcall.AudioRecordIntercept v1_1 = this.mAudioTraceInterceptController;
                    if (v1_1 != null) {
                        v1_1.interceptStart(v0_5.longValue());
                    }
                    com.yunke.whats4b.mydbcall.AudioRecordIntercept v1_3 = new com.yunke.whats4b.mydbcall.AudioRecordIntercept(this.mContext);
                    this.mAudioRecordIntercept = v1_3;
                    v1_3.start(v0_5.longValue());
                    return;
                } else {
                    if (v0_10 == 2) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.startRecording: the recording has already started.");
                        return;
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.startRecording: invalid stauts.");
                        return;
                    }
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.startRecording: invalid context.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioRecordListener.startRecording: recording is not enabled");
            return;
        }
    }

    public void stop()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.stop: read total size ").append(this.getDebugReadSize()).toString());
        long v0_3 = this.getmStatus();
        if (v0_3 == 1) {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioRecordListener.stop: the record is stopped.");
            return;
        } else {
            if (v0_3 == 2) {
                this.setStatus(1);
                long v0_5 = System.currentTimeMillis();
                com.yunke.whats4b.MyDBCallManager$AudioTraceInterceptControl v2_1 = this.mAudioRecordIntercept;
                if (v2_1 != null) {
                    v2_1.stop(v0_5);
                    this.addDustbin(this.mAudioRecordIntercept);
                    this.mAudioRecordIntercept = 0;
                }
                this.mAudioTraceInterceptController.interceptStop(v0_5);
                return;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordListener.read: invalid stauts. ").append(v0_3).toString());
                return;
            }
        }
    }
}
