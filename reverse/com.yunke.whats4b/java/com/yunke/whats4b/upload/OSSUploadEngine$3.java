package com.yunke.whats4b.upload;
 class OSSUploadEngine$3 implements com.alibaba.sdk.android.oss.callback.OSSProgressCallback {
    final synthetic com.yunke.whats4b.upload.OSSUploadEngine this$0;

    OSSUploadEngine$3(com.yunke.whats4b.upload.OSSUploadEngine p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onProgress(com.alibaba.sdk.android.oss.model.ResumableUploadRequest p3, long p4, long p6)
    {
        this.this$0.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject.process callback: native store break point. ").append(p4).append(" totalSize: ").append(p6).toString());
        return;
    }

    public bridge synthetic void onProgress(Object p1, long p2, long p4)
    {
        this.onProgress(((com.alibaba.sdk.android.oss.model.ResumableUploadRequest) p1), p2, p4);
        return;
    }
}
