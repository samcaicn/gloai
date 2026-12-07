package com.yunke.whats4b.upload;
final class OSSResumeUploadCache$OSSResumeUploadInfo {
    private com.alibaba.sdk.android.oss.callback.OSSCompletedCallback mCB;
    private long mCreateTime;
    private String mID;
    private String mObjectName;
    private String mRecordDir;
    private int mStatus;
    private com.alibaba.sdk.android.oss.internal.OSSAsyncTask mTask;
    private String mUploadFilePath;

    public OSSResumeUploadCache$OSSResumeUploadInfo(String p3, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p4, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p5, String p6, String p7, String p8, int p9)
    {
        this.mCB = 0;
        this.mTask = 0;
        this.mID = 0;
        this.mRecordDir = 0;
        this.mUploadFilePath = 0;
        this.mObjectName = 0;
        this.mStatus = 1;
        this.mCreateTime = -1;
        this.mCB = p4;
        this.mTask = p5;
        this.mID = p3;
        this.mRecordDir = p6;
        this.mUploadFilePath = p7;
        this.mObjectName = p8;
        this.mStatus = p9;
        this.mCreateTime = System.currentTimeMillis();
        return;
    }

    public com.alibaba.sdk.android.oss.callback.OSSCompletedCallback getmCB()
    {
        return this.mCB;
    }

    public long getmCreateTime()
    {
        return this.mCreateTime;
    }

    public String getmID()
    {
        return this.mID;
    }

    public String getmObjectName()
    {
        return this.mObjectName;
    }

    public String getmRecordDir()
    {
        return this.mRecordDir;
    }

    public int getmStatus()
    {
        return this.mStatus;
    }

    public com.alibaba.sdk.android.oss.internal.OSSAsyncTask getmTask()
    {
        return this.mTask;
    }

    public String getmUploadFilePath()
    {
        return this.mUploadFilePath;
    }

    public void setmStatus(int p1)
    {
        this.mStatus = p1;
        return;
    }
}
