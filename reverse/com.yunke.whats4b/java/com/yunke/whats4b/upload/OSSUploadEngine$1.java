package com.yunke.whats4b.upload;
 class OSSUploadEngine$1 implements com.alibaba.sdk.android.oss.callback.OSSCompletedCallback {
    final synthetic com.yunke.whats4b.upload.OSSUploadEngine this$0;
    final synthetic String val$objectName;

    OSSUploadEngine$1(com.yunke.whats4b.upload.OSSUploadEngine p1, String p2)
    {
        this.this$0 = p1;
        this.val$objectName = p2;
        return;
    }

    private String getStartAction()
    {
        String v0_3 = this.this$0.getClassifyType();
        v0_3.hashCode();
        int v2 = -1;
        switch (v0_3.hashCode()) {
            case -577741570:
                if (v0_3.equals("picture")) {
                    v2 = 0;
                } else {
                }
                break;
            case 3143036:
                if (v0_3.equals("file")) {
                    v2 = 1;
                } else {
                }
                break;
            case 112202875:
                if (v0_3.equals("video")) {
                    v2 = 2;
                } else {
                }
                break;
            case 112386354:
                if (v0_3.equals("voice")) {
                    v2 = 3;
                } else {
                }
                break;
            case 1721948868:
                if (v0_3.equals("weChatCall")) {
                    v2 = 4;
                } else {
                }
                break;
            default:
        }
        switch (v2) {
            case 0:
                return "mydb.ossupload.picture";
            case 1:
                return "mydb.ossupload.file";
            case 2:
                return "mydb.ossupload.video";
            case 3:
                return "mydb.ossupload.voice";
            case 4:
                return "mydb.upload.yunyin_record";
            default:
                return "";
        }
    }

    public bridge synthetic void onFailure(com.alibaba.sdk.android.oss.model.OSSRequest p1, com.alibaba.sdk.android.oss.ClientException p2, com.alibaba.sdk.android.oss.ServiceException p3)
    {
        this.onFailure(((com.alibaba.sdk.android.oss.model.PutObjectRequest) p1), p2, p3);
        return;
    }

    public void onFailure(com.alibaba.sdk.android.oss.model.PutObjectRequest p5, com.alibaba.sdk.android.oss.ClientException p6, com.alibaba.sdk.android.oss.ServiceException p7)
    {
        android.content.Context v0_1 = this.this$0.getContext();
        this.this$0.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync: upload failed. upload file=").append(p5.getUploadFilePath()).append(" context=").append(v0_1).toString());
        this.this$0.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync: upload failed. client exception -> ").append(p6.getMessage()).toString(), p6);
        p6.printStackTrace();
        this.this$0.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync: upload failed. service exception -> ").append(p7.getMessage()).append(" err code=").append(p7.getErrorCode()).append(" host id=").append(p7.getHostId()).append(" raw msg=").append(p7.getRawMessage()).toString(), p7);
        this.this$0.handleUploadObjectFailed(p5);
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).removeUploadAyncData(p5.getUploadFilePath(), this.this$0.getCallerLogTAG());
        String v5_2 = this.getStartAction();
        this.this$0.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync.onFailure: startAction=").append(v5_2).append(" classify type=").append(this.this$0.getClassifyType()).toString());
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).restartAction(v5_2, this.this$0.getCallerLogTAG());
        return;
    }

    public bridge synthetic void onSuccess(com.alibaba.sdk.android.oss.model.OSSRequest p1, com.alibaba.sdk.android.oss.model.OSSResult p2)
    {
        this.onSuccess(((com.alibaba.sdk.android.oss.model.PutObjectRequest) p1), ((com.alibaba.sdk.android.oss.model.PutObjectResult) p2));
        return;
    }

    public void onSuccess(com.alibaba.sdk.android.oss.model.PutObjectRequest p5, com.alibaba.sdk.android.oss.model.PutObjectResult p6)
    {
        com.yunke.whats4b.upload.UploadManager v6_0 = p5.getUploadFilePath();
        String v0_1 = this.this$0.getContext();
        this.this$0.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync: upload ok. upload file=").append(v6_0).append(" context=").append(v0_1).toString());
        this.this$0.handleUploadObjectSuccess(p5, this.val$objectName);
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).removeUploadAyncData(v6_0, this.this$0.getCallerLogTAG());
        String v5_4 = this.getStartAction();
        this.this$0.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync.onSuccess: startAction=").append(v5_4).append(" classify type=").append(this.this$0.getClassifyType()).toString());
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_1, this.this$0.getCallerLogTAG()).restartAction(v5_4, this.this$0.getCallerLogTAG());
        return;
    }
}
