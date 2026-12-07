package com.yunke.whats4b.upload;
 class OSSUploadEngine$4 implements com.alibaba.sdk.android.oss.callback.OSSCompletedCallback {
    final synthetic com.yunke.whats4b.upload.OSSUploadEngine this$0;
    final synthetic String val$finalObjName;

    OSSUploadEngine$4(com.yunke.whats4b.upload.OSSUploadEngine p1, String p2)
    {
        this.this$0 = p1;
        this.val$finalObjName = p2;
        return;
    }

    public bridge synthetic void onFailure(com.alibaba.sdk.android.oss.model.OSSRequest p1, com.alibaba.sdk.android.oss.ClientException p2, com.alibaba.sdk.android.oss.ServiceException p3)
    {
        this.onFailure(((com.alibaba.sdk.android.oss.model.ResumableUploadRequest) p1), p2, p3);
        return;
    }

    public void onFailure(com.alibaba.sdk.android.oss.model.ResumableUploadRequest p6, com.alibaba.sdk.android.oss.ClientException p7, com.alibaba.sdk.android.oss.ServiceException p8)
    {
        android.content.Context v0_1 = this.this$0.getContext();
        this.this$0.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject: failed. clientExcepion-> ").append(p6.getUploadFilePath()).append(" err message=").append(p7.getMessage()).append(" context=").append(v0_1).toString(), p7);
        this.this$0.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject: failed. serviceException-> ").append(p6.getUploadFilePath()).append(" err message=").append(p8.getMessage()).toString(), p8);
        String v7_3 = com.yunke.whats4b.upload.OSSUploadEngine.access$000(this.this$0, p8, "", p6.getUploadFilePath());
        if (v7_3 == 1) {
            com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).removeResumeUploadAsyncData(p6.getUploadId(), this.this$0.getCallerLogTAG());
        } else {
            if (v7_3 == 2) {
                this.this$0.handleResumeUploadObjectFail(p6);
                com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).setResumeUploadStatus(p6.getUploadId(), 1);
            }
        }
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).restartAction("mydb.upload.yunyin_record", this.this$0.getCallerLogTAG());
        return;
    }

    public bridge synthetic void onSuccess(com.alibaba.sdk.android.oss.model.OSSRequest p1, com.alibaba.sdk.android.oss.model.OSSResult p2)
    {
        this.onSuccess(((com.alibaba.sdk.android.oss.model.ResumableUploadRequest) p1), ((com.alibaba.sdk.android.oss.model.ResumableUploadResult) p2));
        return;
    }

    public void onSuccess(com.alibaba.sdk.android.oss.model.ResumableUploadRequest p4, com.alibaba.sdk.android.oss.model.ResumableUploadResult p5)
    {
        String v5_1 = this.this$0.getContext();
        this.this$0.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject: success. ").append(p4.getUploadFilePath()).toString());
        this.this$0.handleResumeUploadObjectSuccess(p4, this.val$finalObjName);
        com.yunke.whats4b.upload.UploadManager.getInstance(v5_1, this.this$0.getCallerLogTAG()).removeResumeUploadAsyncData(p4.getUploadId(), this.this$0.getCallerLogTAG());
        com.yunke.whats4b.upload.UploadManager.getInstance(v5_1, this.this$0.getCallerLogTAG()).restartAction("mydb.upload.yunyin_record", this.this$0.getCallerLogTAG());
        return;
    }
}
