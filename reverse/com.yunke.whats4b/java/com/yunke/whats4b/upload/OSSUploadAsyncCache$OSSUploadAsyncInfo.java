package com.yunke.whats4b.upload;
final class OSSUploadAsyncCache$OSSUploadAsyncInfo {
    private com.alibaba.sdk.android.oss.callback.OSSCompletedCallback mCB;
    private String mID;
    private String mObjectName;
    private int mStatus;
    private com.alibaba.sdk.android.oss.internal.OSSAsyncTask mTask;
    private String mUploadFilePath;

    public OSSUploadAsyncCache$OSSUploadAsyncInfo(String p2, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p3, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p4, String p5, String p6, int p7)
    {
        this.mCB = 0;
        this.mTask = 0;
        this.mID = 0;
        this.mUploadFilePath = 0;
        this.mObjectName = 0;
        this.mStatus = 1;
        this.mCB = p3;
        this.mTask = p4;
        this.mID = p2;
        this.mUploadFilePath = p5;
        this.mObjectName = p6;
        this.mStatus = p7;
        return;
    }

    public com.alibaba.sdk.android.oss.callback.OSSCompletedCallback getmCB()
    {
        return this.mCB;
    }

    public String getmID()
    {
        return this.mID;
    }

    public String getmObjectName()
    {
        return this.mObjectName;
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
