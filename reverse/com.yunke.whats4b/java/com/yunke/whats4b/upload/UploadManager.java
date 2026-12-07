package com.yunke.whats4b.upload;
public class UploadManager {
    private static Object mInstanceLock;
    private android.content.Context mContext;
    private java.util.HashMap mEngines;
    private Object mEnginesLock;
    private com.yunke.whats4b.upload.OSSUploadAsyncCache mOSSUploadAsynCache;
    private com.yunke.whats4b.upload.OSSUploadFileCache mOSSUploadFileCache;
    private com.yunke.whats4b.upload.OSSResumeUploadCache mResumeUploadCache;

    static UploadManager()
    {
        com.yunke.whats4b.upload.UploadManager.mInstanceLock = new Object();
        return;
    }

    private UploadManager()
    {
        this.mContext = 0;
        this.mEngines = 0;
        this.mEnginesLock = new Object();
        this.mResumeUploadCache = 0;
        this.mOSSUploadAsynCache = 0;
        this.mOSSUploadFileCache = new com.yunke.whats4b.upload.OSSUploadFileCache();
        return;
    }

    synthetic UploadManager(com.yunke.whats4b.upload.UploadManager$1 p1)
    {
        return;
    }

    private com.yunke.whats4b.upload.UploadEngine getEngine(String p5, android.os.Bundle p6, String p7)
    {
        try {
            if (this.mEngines == null) {
                this.mEngines = new java.util.HashMap();
            }
        } catch (int v5_4) {
            throw v5_4;
        }
        String v1_21 = ((com.yunke.whats4b.upload.UploadEngine) this.mEngines.get(p5));
        int v2_0 = 0;
        if (v1_21 == null) {
            if (v1_21 != null) {
                if (!v1_21.isStopped()) {
                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("sip call intercept UploadManager.getEngine: do not know why create engine for action ").append(p5).toString());
                } else {
                    com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("sip call intercept UploadManager.getEngine: create replace engine for action ").append(p5).toString());
                }
            } else {
                com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("sip call intercept UploadManager.getEngine: create new engine for action ").append(p5).toString());
            }
            v1_21 = com.yunke.whats4b.upload.UploadEngineFactory.getInstance().createUploadEngine(p5, this.mContext, p6, p7);
            if (v1_21 != null) {
                v2_0 = 1;
            } else {
                com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("sip call intercept UploadManager.getEngine: cannot create engine for action ").append(p5).toString());
                return 0;
            }
        } else {
            if (!v1_21.isStopped()) {
                com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("sip call intercept UploadManager.getEngine: engine has existed for action ").append(p5).toString());
            } else {
            }
        }
        if (v2_0 != 0) {
            this.mEngines.put(p5, v1_21);
        }
        return v1_21;
    }

    private com.yunke.whats4b.upload.UploadEngine getEngine(String p5, String p6)
    {
        try {
            java.util.HashMap v1_0 = this.mEngines;
        } catch (String v5_5) {
            throw v5_5;
        }
        if (v1_0 != null) {
            java.util.HashMap v1_10 = ((com.yunke.whats4b.upload.UploadEngine) v1_0.get(p5));
            if (v1_10 != null) {
                if (v1_10.isStopped()) {
                    com.yunke.whats4b.upload.UploadEngine v6_1 = com.yunke.whats4b.upload.UploadEngineFactory.getInstance().createUploadEngine(p5, this.mContext, v1_10.getPara(), p6);
                    this.mEngines.put(p5, v6_1);
                    return v6_1;
                } else {
                    com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadManager.getEngine: engine is not stopped. ").append(p5).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadManager.getEngine: no para cannot get engine. ").append(p5).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.whats4b.upload.UploadManager getInstance(android.content.Context p4, String p5)
    {
        try {
            com.yunke.whats4b.upload.UploadManager v1 = com.yunke.whats4b.upload.UploadManager$UploadManagerHolder.access$000();
        } catch (String v4_1) {
            throw v4_1;
        }
        if (p4 == null) {
            if (p4 == null) {
                com.yunke.util.YunkeLog.e(p5, "sip call intercept UploadManager.getInstance: invalid context. ", new Exception("sip call intercept UploadManager.getInstance: invalid context."));
            }
        } else {
            if (v1.mContext == null) {
                v1.mContext = p4;
            }
            if (v1.mResumeUploadCache == null) {
                v1.mResumeUploadCache = new com.yunke.whats4b.upload.OSSResumeUploadCache(p4);
            }
            if (v1.mOSSUploadAsynCache == null) {
                v1.mOSSUploadAsynCache = new com.yunke.whats4b.upload.OSSUploadAsyncCache(p4);
            }
        }
        return v1;
    }

    public void addOSSUploadFileCache(long p7, Object p9, String p10, String p11)
    {
        this.mOSSUploadFileCache.addOSSUploadFile(p7, p9, p10, p11);
        return;
    }

    public void addResumeUploadAsyncData(String p11, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p12, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p13, String p14, String p15, String p16, int p17, String p18)
    {
        if (p12 != null) {
            if (p13 != null) {
                this.mResumeUploadCache.addOSSResumeUploadData(p11, p12, p13, p14, p15, p16, p17, p18);
                return;
            } else {
                com.yunke.util.YunkeLog.v(p18, "sip call intercept UploadManager.addResumeUploadAsyncData: invalid task.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v(p18, "sip call intercept UploadManager.addResumeUploadAsyncData: invalid cb.");
            return;
        }
    }

    public void addUploadAyncData(String p9, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p10, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p11, String p12, String p13, int p14, String p15)
    {
        this.mOSSUploadAsynCache.addUploadAyncData(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public boolean canStartResumeUpload(String p2, String p3)
    {
        return this.mResumeUploadCache.canStartResumeUpload(p2, p3);
    }

    public boolean canStartUploadAsync(String p2, String p3)
    {
        return this.mOSSUploadAsynCache.canStartUploadAsync(p2, p3);
    }

    public String[] getOSSResumeUploadRecordPath(String p2, boolean p3, String p4)
    {
        return this.mResumeUploadCache.getOSSResumeUploadRecordPath(p2, p3, p4);
    }

    public Object getOSSUploadFileData(long p2, String p4)
    {
        return this.mOSSUploadFileCache.getOSSUploadFileData(p2, p4);
    }

    public String getOSSUploadFileType(long p2, String p4)
    {
        return this.mOSSUploadFileCache.getOSSUploadFileType(p2, p4);
    }

    public void removeOSSUploadFileCache(long p2)
    {
        this.mOSSUploadFileCache.removeOSSUploadFile(p2);
        return;
    }

    public void removeResumeUploadAsyncData(String p2, String p3)
    {
        this.mResumeUploadCache.removeOSSResumeUploadData(p2, p3);
        return;
    }

    public void removeUploadAyncData(String p2, String p3)
    {
        this.mOSSUploadAsynCache.removeUploadAyncData(p2, p3);
        return;
    }

    public void restartAction(String p3, String p4)
    {
        com.yunke.util.YunkeLog.v(p4, new StringBuilder().append("sip call intercept UploadManager.restartAction: action=").append(p3).toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            StringBuilder v0_3 = this.getEngine(p3, p4);
            if (v0_3 == null) {
                com.yunke.util.YunkeLog.e(p4, new StringBuilder().append("sip call intercept UploadManager.restartAction: cannot get engine for action ").append(p3).toString());
            } else {
                v0_3.start();
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e(p4, "sip call intercept UploadManager.restartAction: invalid action.");
            return;
        }
    }

    public void setResumeUploadStatus(String p2, int p3)
    {
        this.mResumeUploadCache.setResumeUploadStatus(p2, p3);
        return;
    }

    public void startAction(String p3, android.os.Bundle p4, String p5)
    {
        com.yunke.util.YunkeLog.v(p5, new StringBuilder().append("sip call intercept UploadManager.startAction: action=").append(p3).toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            StringBuilder v4_1 = this.getEngine(p3, p4, p5);
            if (v4_1 == null) {
                com.yunke.util.YunkeLog.e(p5, new StringBuilder().append("sip call intercept UploadManager.startAction: cannot get engine for action ").append(p3).toString());
            } else {
                v4_1.start();
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e(p5, "sip call intercept UploadManager.startAction: invalid action.");
            return;
        }
    }
}
