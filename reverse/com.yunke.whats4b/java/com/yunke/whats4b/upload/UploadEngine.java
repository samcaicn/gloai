package com.yunke.whats4b.upload;
public abstract class UploadEngine extends java.lang.Thread {
    protected static final int UPLOAD_ENGINE_CREATED = 1;
    protected static final int UPLOAD_ENGINE_RUNNING = 4;
    protected static final int UPLOAD_ENGINE_STARTED = 2;
    protected static final int UPLOAD_ENGINE_STOPPED = 3;
    private android.content.Context mContext;
    private android.os.Bundle mPara;
    private int mRunningStatus;
    private Object mRunningStatusLock;

    public UploadEngine(android.content.Context p2, android.os.Bundle p3)
    {
        this.mContext = 0;
        this.mPara = 0;
        this.mRunningStatus = 1;
        this.mRunningStatusLock = new Object();
        this.mContext = p2;
        this.mPara = p3;
        return;
    }

    protected void doRun()
    {
        this.uploadEngineLogE("sip call intercept UploadEngine.doRun: do nothing.");
        return;
    }

    protected abstract String getCallerLogTAG();

    protected abstract int getCallerLogType();

    protected android.content.Context getContext()
    {
        return this.mContext;
    }

    protected android.os.Bundle getPara()
    {
        return this.mPara;
    }

    protected int getRunningStatus()
    {
        try {
            return this.mRunningStatus;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    protected String getWorkPath()
    {
        String v0_2;
        String v0_0 = this.mPara;
        if (v0_0 == null) {
            this.uploadEngineLogE("sip call intercept UploadEngine.getWorkPath: invalid para.");
            v0_2 = "";
        } else {
            v0_2 = v0_0.getString("mydb.upload.para.workpath");
        }
        return v0_2;
    }

    public boolean isCreated()
    {
        try {
            int v2 = 1;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
        if (this.mRunningStatus != 1) {
            v2 = 0;
        } else {
        }
        return v2;
    }

    public boolean isStarted()
    {
        try {
            int v1_1;
            int v1_0 = this.mRunningStatus;
        } catch (int v1_2) {
            throw v1_2;
        }
        if (v1_0 == 4) {
            v1_1 = 1;
        } else {
            if (v1_0 != 2) {
                v1_1 = 0;
            } else {
            }
        }
        return v1_1;
    }

    public boolean isStopped()
    {
        try {
            int v1_1;
            if (this.mRunningStatus != 3) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
        } catch (int v1_2) {
            throw v1_2;
        }
        return v1_1;
    }

    protected boolean postprocess()
    {
        this.uploadEngineLogE("sip call intercept UploadEngine.postprocess: do nothing.");
        return 1;
    }

    protected boolean preprocess()
    {
        this.uploadEngineLogE("sip call intercept UploadEngine.preprocess: do nothing.");
        return 1;
    }

    public void run()
    {
        this.uploadEngineLogV("sip call intercept UploadEngine.run: start");
        this.setRunningStatus(4);
        if (this.preprocess()) {
            this.doRun();
            if (!this.postprocess()) {
                this.uploadEngineLogE("sip call intercept UploadEngine.run: postprocess failed.");
                this.setRunningStatus(3);
            }
            this.setRunningStatus(3);
            this.uploadEngineLogV("sip call intercept UploadEngine.run: end");
            return;
        } else {
            this.uploadEngineLogE("sip call intercept UploadEngine.run: preprocess failed.");
            this.setRunningStatus(3);
            return;
        }
    }

    protected void setRunningStatus(int p2)
    {
        try {
            this.mRunningStatus = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    protected abstract void uploadEngineLogE(String p0);

    protected abstract void uploadEngineLogE(String p0, Exception p1);

    protected abstract void uploadEngineLogV(String p0);

    protected abstract void uploadEngineLogW(String p0);
}
