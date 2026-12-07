package com.yunke.whats4b;
 class AudioTrackListener extends com.miui.enterprise.IAudioTrackListener$Stub implements com.yunke.whats4b.MyDBCallManager$AudioTraceInterceptControl {
    private static final String TAG = "AudioTrackListener";
    private com.yunke.whats4b.MyDBCallManager$AudioRecordInterceptControl mAudioRecordInterceptController;
    private com.yunke.whats4b.mydbcall.AudioTrackIntercept mAudioTrackIntercept;
    private java.util.ArrayList mAudioTrackInterceptDusbin;
    private Object mAudioTrackInterceptDusbinLock;
    private android.content.Context mContext;
    private long mDebugWriteSize;
    private Object mDebugWriteSizeLock;
    private int mStatus;
    private Object mStatusLock;
    private java.io.BufferedInputStream mTestOutputLocalAudioToVOIPUploadLinkBis;
    private java.io.FileInputStream mTestOutputLocalAudioToVOIPUploadLinkFis;

    AudioTrackListener()
    {
        this.mAudioTrackIntercept = 0;
        this.mStatus = 1;
        this.mStatusLock = new Object();
        this.mAudioTrackInterceptDusbin = new java.util.ArrayList();
        this.mAudioTrackInterceptDusbinLock = new Object();
        this.mAudioRecordInterceptController = 0;
        this.mContext = 0;
        this.mTestOutputLocalAudioToVOIPUploadLinkFis = 0;
        this.mTestOutputLocalAudioToVOIPUploadLinkBis = 0;
        this.mDebugWriteSize = 0;
        this.mDebugWriteSizeLock = new Object();
        return;
    }

    private void addDebugWriteSize(long p4)
    {
        try {
            this.mDebugWriteSize = (this.mDebugWriteSize + p4);
            return;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    private void addDustbin(com.yunke.whats4b.mydbcall.AudioTrackIntercept p3)
    {
        try {
            this.mAudioTrackInterceptDusbin.add(p3);
            return;
        } catch (Throwable v3_1) {
            throw v3_1;
        }
    }

    private void debugOutputLocalAudioToVOIPUploadLinkStart()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "debugOutputLocalAudioToVOIPUploadLinkStart: not enabled.");
        return;
    }

    private void debugOutputLocalAudioToVOIPUploadLinkStop()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "debugOutputLocalAudioToVOIPUploadLinkStop: not enabled.");
        return;
    }

    private void debugOutputLocalAudioToVOIPUploadLinkWrite(byte[] p1, int p2, int p3)
    {
        return;
    }

    private long getDebugWriteSize()
    {
        try {
            return this.mDebugWriteSize;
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

    private void initDebugWriteSize()
    {
        try {
            this.mDebugWriteSize = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private void removeDustbin()
    {
        try {
            Throwable v1_2 = this.mAudioTrackInterceptDusbin.iterator();
        } catch (Throwable v1_1) {
            throw v1_1;
        }
        while (v1_2.hasNext()) {
            boolean v2_0 = ((com.yunke.whats4b.mydbcall.AudioTrackIntercept) v1_2.next());
            if ((v2_0) && (v2_0.isFinishedIntercept())) {
                v1_2.remove();
            }
        }
        return;
    }

    private void setmStatus(int p2)
    {
        try {
            this.mStatus = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public long getCurrentKey()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.getCurrentKey: error here.");
        return -1;
    }

    public int getRunningStatus()
    {
        try {
            return this.mStatus;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public void interceptRelease()
    {
        com.yunke.util.YunkeLog.i("MyDBCall", "sip call intercept AudioTrackListener.interceptRelease");
        return;
    }

    public void interceptStart(long p3)
    {
        com.yunke.util.YunkeLog.i("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.interceptStart: key=").append(p3).toString());
        return;
    }

    public void interceptStop(long p3)
    {
        com.yunke.util.YunkeLog.i("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.interceptStop: write total size ").append(this.getDebugWriteSize()).toString());
        return;
    }

    public void play()
    {
        com.yunke.util.YunkeLog.i("MyDBCall", "sip call intercept AudioTrackListener.play:");
        if (com.yunke.whats4b.mydbcall.AudioRecordIntercept.getIsAudioInterceptEnabled()) {
            if (this.mContext != null) {
                if (this.mAudioRecordInterceptController != null) {
                    String v1_1 = this.getmStatus();
                    if (v1_1 == 1) {
                        String v1_2 = this.mAudioTrackIntercept;
                        if (v1_2 != null) {
                            if (!v1_2.isAudioInterceptStopped()) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.play: the recording has already started.");
                                return;
                            } else {
                                this.mAudioTrackIntercept = 0;
                            }
                        }
                        String v1_7 = com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker.getInstance().requestKey(2);
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.play: got key ").append(v1_7).toString());
                        this.initDebugWriteSize();
                        this.mAudioTrackIntercept = new com.yunke.whats4b.mydbcall.AudioTrackIntercept(this.mContext);
                        if (com.yunke.whats4b.mydbcall.AudioTrackIntercept.getIsAudioInterceptEnabled()) {
                            this.setmStatus(2);
                            this.mAudioTrackIntercept.start(v1_7);
                        }
                        return;
                    } else {
                        if (v1_1 == 2) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.interceptStart: the record has already started. ");
                            return;
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.interceptStart: invalid status. ").append(v1_1).toString());
                            return;
                        }
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.play: invalid audio record controller.");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.play: invalid context.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.play: recording is not enabled");
            return;
        }
    }

    public void release()
    {
        com.yunke.util.YunkeLog.i("MyDBCall", "sip call intercept AudioTrackListener.release:");
        String v1_4 = this.getmStatus();
        if (v1_4 == 1) {
            this.removeDustbin();
            return;
        } else {
            if (v1_4 == 2) {
                com.yunke.util.YunkeLog.i("MyDBCall", "sip call intercept AudioTrackListener.interceptRelease: the record is started, not stopped. ");
                return;
            } else {
                com.yunke.util.YunkeLog.i("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.interceptRelease: invalid status. ").append(v1_4).toString());
                return;
            }
        }
    }

    void setAudioRecordInterceptController(com.yunke.whats4b.MyDBCallManager$AudioRecordInterceptControl p1)
    {
        this.mAudioRecordInterceptController = p1;
        return;
    }

    public void setContext(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public void stop()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioTrackListener.stop: ");
        long v1_4 = this.getmStatus();
        if ((v1_4 == 1) || (v1_4 == 2)) {
            this.setmStatus(1);
            if ((this.mAudioTrackIntercept != null) && (com.yunke.whats4b.mydbcall.AudioTrackIntercept.getIsAudioInterceptEnabled())) {
                this.mAudioTrackIntercept.stop(System.currentTimeMillis());
                this.addDustbin(this.mAudioTrackIntercept);
                this.mAudioTrackIntercept = 0;
            }
            this.debugOutputLocalAudioToVOIPUploadLinkStop();
            return;
        } else {
            com.yunke.util.YunkeLog.i("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.interceptStop: invalid status. ").append(v1_4).toString());
            return;
        }
    }

    public void write(byte[] p5, int p6, int p7)
    {
        if ((p5 != null) && (p5.length != 0)) {
            if ((p6 >= null) && (p6 <= p5.length)) {
                if ((p7 >= null) && (p7 <= p5.length)) {
                    int v2_0 = (p6 + p7);
                    if (v2_0 <= p5.length) {
                        int v1_0 = this.getmStatus();
                        if (v1_0 != 1) {
                            if (v1_0 == 2) {
                                long v0_1 = this.mAudioTrackIntercept;
                                if (v0_1 != 0) {
                                    v0_1.interceptRecordAudioData(1, p6, p7, p5);
                                }
                                this.addDebugWriteSize(((long) p7));
                                this.debugOutputLocalAudioToVOIPUploadLinkWrite(p5, p6, p7);
                            } else {
                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.write: invalid status. ").append(v1_0).toString());
                                return;
                            }
                        }
                        return;
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.write: offsetInBytes + sizeInBytes invalid. offsetInBytes + sizeInBytes=").append(v2_0).append(" len=").append(p5.length).toString());
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.write: sizeInBytes invalid. sizeInBytes=").append(p7).append(" len=").append(p5.length).toString());
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioTrackListener.write: offsetInBytes invalid. offsetInBytes=").append(p6).append(" len=").append(p5.length).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioTrackListener.write: audio data invalid.");
            return;
        }
    }
}
