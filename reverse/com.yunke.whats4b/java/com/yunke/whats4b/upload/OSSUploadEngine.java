package com.yunke.whats4b.upload;
abstract class OSSUploadEngine extends com.yunke.whats4b.upload.UploadEngine {
    private static final String TAG = "OSSUploadEngine";
    private String mBucketName;
    private com.alibaba.sdk.android.oss.OSS mOSS;

    OSSUploadEngine(android.content.Context p1, android.os.Bundle p2)
    {
        super(p1, p2);
        super.mOSS = 0;
        super.mBucketName = 0;
        super.mBucketName = p2.getString("mydb.upload.para.bucketname");
        return;
    }

    static synthetic int access$000(com.yunke.whats4b.upload.OSSUploadEngine p0, com.alibaba.sdk.android.oss.ServiceException p1, String p2, String p3)
    {
        return p0.checkUploadObjectServiceException(p1, p2, p3);
    }

    private android.os.Bundle canDoUpload(StringBuffer p8)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        boolean[] v1 = this.checkReuploadFile(p8);
        if (!v1[0]) {
            if (!this.checkExist(p8.toString(), 1)) {
                v0_1.putBoolean("can_do", 1);
                v0_1.putBoolean("is_effective_file", 1);
                return v0_1;
            } else {
                v0_1.putBoolean("can_do", 0);
                v0_1.putBoolean("is_effective_file", 0);
                return v0_1;
            }
        } else {
            v0_1.putBoolean("can_do", v1[1]);
            v0_1.putBoolean("is_effective_file", 1);
            return v0_1;
        }
    }

    private boolean[] checkReuploadFile(StringBuffer p17)
    {
        boolean[] v2_1 = new boolean[2];
        v2_1[0] = 1;
        String v5_2 = p17.toString();
        StringBuilder v6_0 = com.yunke.whats4b.util.FileUtil.parseFileName(v5_2);
        String v7_2 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("OSS_UPLOAD_RETRY_INTERVAL_TIME", this.getContext(), 3600000);
        long v10_0 = com.yunke.whats4b.util.FileUtil.parseReuploadTime(v6_0, "reupload");
        if (v10_0 <= 0) {
            long v10_1 = com.yunke.whats4b.util.FileUtil.parseReuploadTime(v6_0, "resumeupload");
            if (v10_1 <= 0) {
                v2_1[0] = 0;
                return v2_1;
            } else {
                long v13_5 = (System.currentTimeMillis() - v10_1);
                if (v13_5 >= v7_2) {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkReuploadFile: resume file time up. elapse=").append(v13_5).append(" lastResumeuploadTime=").append(v10_1).append(" fileName=").append(v6_0).toString());
                    String v5_1 = com.yunke.whats4b.util.FileUtil.getReuploadToOrg(v5_2, "resumeupload", 1);
                    p17.setLength(0);
                    p17.append(v5_1);
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkReuploadFile: resume file time up. elapse=").append(v13_5).append(" lastResumeuploadTime=").append(v10_1).append(" fileName=").append(v6_0).toString());
                    v2_1[1] = 1;
                    return v2_1;
                } else {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkReuploadFile: resume file not time up. elapse=").append(v13_5).append(" lastResumeuploadTime=").append(v10_1).append(" frim ").append(v5_2).append(" to ").append(p17.toString()).toString());
                    v2_1[1] = 0;
                    return v2_1;
                }
            }
        } else {
            long v13_1 = (System.currentTimeMillis() - v10_0);
            if (v13_1 >= v7_2) {
                StringBuilder v6_1 = com.yunke.whats4b.util.FileUtil.getReuploadToOrg(v5_2, "reupload", 1);
                p17.setLength(0);
                p17.append(v6_1);
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkReuploadFile: reupload file time up. elapse=").append(v13_1).append(" lastReuploadTime=").append(v10_0).append(" from ").append(v5_2).append(" to ").append(p17.toString()).toString());
                v2_1[1] = 1;
                return v2_1;
            } else {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkReuploadFile: reupload file not time up. elapse=").append(v13_1).append(" lastReuploadTime=").append(v10_0).append(" fileName=").append(v6_0).toString());
                v2_1[1] = 0;
                return v2_1;
            }
        }
    }

    private int checkUploadObjectServiceException(com.alibaba.sdk.android.oss.ServiceException p3, String p4, String p5)
    {
        int v3_1 = p3.getErrorCode();
        this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.checkUploadObjectServiceException: errCode=").append(v3_1).append(" object name=").append(p4).append(" uploadPathName=").append(p5).toString());
        if ((!v3_1.equals("InvalidAccessKeyId")) && (!v3_1.equals("SecurityTokenExpired"))) {
            return 2;
        } else {
            com.yunke.whats4b.net.OSSInfoCenter.getInstance(this.getContext()).informIneffectiveOSSAccessKey(this.getCallerLogTAG());
            return 1;
        }
    }

    private android.os.Bundle getCallbackPara(String p5, String p6)
    {
        String v0_0 = this.getClassifyType();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("reupload_action_type", this.getClassifyType());
        v0_0.hashCode();
        int v3_0 = -1;
        switch (v0_0.hashCode()) {
            case -577741570:
                if (v0_0.equals("picture")) {
                    v3_0 = 0;
                } else {
                }
                break;
            case 3143036:
                if (v0_0.equals("file")) {
                    v3_0 = 1;
                } else {
                }
                break;
            case 112202875:
                if (v0_0.equals("video")) {
                    v3_0 = 2;
                } else {
                }
                break;
            case 112386354:
                if (v0_0.equals("voice")) {
                    v3_0 = 3;
                } else {
                }
                break;
            case 1721948868:
                if (v0_0.equals("weChatCall")) {
                    v3_0 = 4;
                } else {
                }
                break;
            default:
        }
        switch (v3_0) {
            case 0:
            case 1:
            case 2:
            case 3:
                try {
                    String v0_3 = com.yunke.whats4b.util.MD5Utils.getFileMD5String(new java.io.File(p5));
                    v1_1.putString("objName", p6);
                    v1_1.putString("md5", v0_3);
                    v1_1.putString("uploadFilePathName", p5);
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.getCallbackPara: objName=").append(p6).append(" md5=").append(v0_3).toString());
                    return v1_1;
                } catch (Exception v5_9) {
                    this.uploadEngineLogE("sip call intercept OSSUploadEngine.getCallbackPara: get md5 caught exception. ", v5_9);
                    return "sip call intercept OSSUploadEngine.getCallbackPara: objName=";
                }
            case 4:
                v1_1.putString("fileName", com.yunke.whats4b.util.FileUtil.parseFileName(p5));
                return v1_1;
            default:
                this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.getCallbackPara: invalid type ").append(v0_0).toString());
                return 0;
        }
    }

    private String getDownloadUrl(String p5, String p6)
    {
        com.alibaba.sdk.android.oss.OSS v0 = this.mOSS;
        if (v0 != null) {
            try {
                return v0.presignConstrainedObjectURL(p5, p6, 3600);
            } catch (Exception v5_3) {
                this.uploadEngineLogE("sip call intercept OSSUploadEngine.getDonwloadUrl: caught exception. ", v5_3);
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.getDonwloadUrl: invalid oss. ");
            return 0;
        }
    }

    private void initBucketName()
    {
        String v0_0 = this.getClassifyType();
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.initBucketName: type=").append(v0_0).toString());
        this.mBucketName = com.yunke.whats4b.util.YunkeUtil.getBucketName(this.getContext(), v0_0, this.getCallerLogTAG());
        return;
    }

    private boolean initOSS(boolean p4)
    {
        int v4_1;
        int v4_2 = com.yunke.whats4b.upload.OSSClientFactory.getInstance().buildOSSClient(this.getContext(), p4, this.getCallerLogTAG());
        this.mOSS = v4_2;
        if (v4_2 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        return v4_1;
    }

    private boolean[] resumeUploadObject(String p12, String p13)
    {
        boolean[] v9 = new boolean[2];
        v9 = {0, 1};
        if (!android.text.TextUtils.isEmpty(p12)) {
            if (!android.text.TextUtils.isEmpty(p13)) {
                int v7_2;
                String v1_3 = com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).getOSSResumeUploadRecordPath(p13, 0, this.getCallerLogTAG());
                String v4_5 = 0;
                if ((v1_3 == null) || (v1_3.length != 2)) {
                    v7_2 = p12;
                } else {
                    v4_5 = v1_3[0];
                    com.yunke.whats4b.upload.UploadManager v0_4 = v1_3[1];
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject: get last resume upload info: record path=").append(v4_5).append(" objectName=").append(v0_4).toString());
                    v7_2 = v0_4;
                }
                if (android.text.TextUtils.isEmpty(v4_5)) {
                    v4_5 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.RESUME_UPLOAD_FILE_RECORD_DIR).append(com.yunke.whats4b.util.FileUtil.removeExtFileName(v7_2)).append("/").toString();
                }
                com.yunke.whats4b.upload.UploadManager v0_10 = new java.io.File(v4_5);
                if (!v0_10.exists()) {
                    v0_10.mkdirs();
                }
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.resumeUploadObject: mBucketName=").append(this.mBucketName).append(" objectName=").append(v7_2).append(" uploadFilePath=").append(p13).append(" recordPath=").append(v4_5).toString());
                String v1_30 = new com.alibaba.sdk.android.oss.model.ResumableUploadRequest(this.mBucketName, v7_2, p13);
                v1_30.setProgressCallback(new com.yunke.whats4b.upload.OSSUploadEngine$2(this));
                com.yunke.whats4b.upload.OSSUploadEngine$4 v2_11 = new com.yunke.whats4b.upload.OSSUploadEngine$4(this, v7_2);
                com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).addResumeUploadAsyncData(v1_30.getUploadFilePath(), v2_11, this.mOSS.asyncResumableUpload(v1_30, v2_11), v0_10.getAbsolutePath(), p13, v7_2, 2, this.getCallerLogTAG());
                return v9;
            } else {
                this.uploadEngineLogE("sip call intercept OSSUploadEngine.resumeUploadObject: upload path is invalid.");
                v9[1] = 0;
                return v9;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.resumeUploadObject: object name is invalid.");
            v9[1] = 0;
            return v9;
        }
    }

    private boolean[] uploadObjectAsync(String p11, String p12)
    {
        boolean[] v0_1 = new boolean[2];
        v0_1[1] = 1;
        v0_1[1] = 1;
        if (!android.text.TextUtils.isEmpty(p11)) {
            if (!android.text.TextUtils.isEmpty(p12)) {
                com.alibaba.sdk.android.oss.model.PutObjectRequest v1_1 = new com.alibaba.sdk.android.oss.model.PutObjectRequest(this.mBucketName, p11, p12);
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectAsync: do uploading mBucketName=").append(this.mBucketName).append(" objectName=").append(p11).append(" uploadFilePath=").append(p12).toString());
                com.yunke.whats4b.upload.OSSUploadEngine$1 v4_1 = new com.yunke.whats4b.upload.OSSUploadEngine$1(this, p11);
                com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).addUploadAyncData(v1_1.getUploadFilePath(), v4_1, this.mOSS.asyncPutObject(v1_1, v4_1), v1_1.getUploadFilePath(), p11, 2, this.getCallerLogTAG());
                return v0_1;
            } else {
                this.uploadEngineLogE("sip call intercept OSSUploadEngine.uploadObjectAsync: upload path is invalid.");
                v0_1[1] = 0;
                return v0_1;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.uploadObjectAsync: object name is invalid.");
            v0_1[1] = 0;
            return v0_1;
        }
    }

    private boolean uploadObjectSync(String p10, String p11)
    {
        if (!android.text.TextUtils.isEmpty(p10)) {
            if (!android.text.TextUtils.isEmpty(p11)) {
                if (this.mOSS != null) {
                    String v0_1 = new com.alibaba.sdk.android.oss.model.PutObjectRequest(this.mBucketName, p10, p11);
                    String v2_2 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("OSS_UPLOAD_CALL_BACK_YUNKE_TYPE", this.getContext(), "2");
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: do uploading. mBucketName=").append(this.mBucketName).append(" objectName=").append(p10).append(" callbackType=").append(v2_2).append(" uploadFilePath=").append(p11).toString());
                    v2_2.hashCode();
                    if (v2_2.equals("1")) {
                        String v2_9 = com.yunke.whats4b.NetRequest.getNetRequest().getOSSUploadMyDBCallCallbackEndpoint(this.getContext(), this.getCallerLogTAG());
                        com.alibaba.sdk.android.oss.ServiceException v3_22 = com.yunke.whats4b.util.FileUtil.parseFileName(p11);
                        String v5_12 = new StringBuffer();
                        v5_12.append("fileName=");
                        v5_12.append(v3_22);
                        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: construct oss call back body ").append(v5_12.toString()).append(" endpoint=").append(v2_9).toString());
                        com.alibaba.sdk.android.oss.ServiceException v3_31 = new java.util.HashMap();
                        v3_31.put("callbackUrl", v2_9);
                        v3_31.put("callbackBodyType", "application/x-www-form-urlencoded");
                        v3_31.put("callbackBody", v5_12.toString());
                        v0_1.setCallbackParam(v3_31);
                    }
                    try {
                        com.alibaba.sdk.android.oss.ServiceException v3_33 = this.mOSS.putObject(v0_1);
                        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: success. uploadFilePath=").append(p11).append(" file size=").append(com.yunke.whats4b.util.FileUtil.getFileSize(p11)).append(" ETAG=").append(v3_33.getETag()).append(" req id=").append(v3_33.getRequestId()).append(" objectName=").append(p10).append(" upload url=").append(this.getDownloadUrl(this.mBucketName, p10)).toString());
                        this.handleUploadObjectSuccess(v0_1, p10);
                        return 1;
                    } catch (String v10_4) {
                        this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: caught client exception. cause=").append(v10_4.getCause()).append(" exception=").append(v10_4.toString()).toString(), v10_4);
                        this.handleUploadObjectFailed(v0_1);
                        return 0;
                    } catch (com.alibaba.sdk.android.oss.ServiceException v3_8) {
                        this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: caught service exception. req id=").append(v3_8.getRequestId()).append(" err code=").append(v3_8.getErrorCode()).append(" host id=").append(v3_8.getHostId()).append(" raw msg=").append(v3_8.getRawMessage()).toString(), v3_8);
                        String v10_1 = this.checkUploadObjectServiceException(v3_8, p10, p11);
                        if (v10_1 != 1) {
                            if (v10_1 == 2) {
                                this.handleUploadObjectFailed(v0_1);
                            } else {
                                this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.uploadObjectSync: caught service exception. invalid handle res ").append(v10_1).toString());
                            }
                        }
                        return 0;
                    }
                } else {
                    this.uploadEngineLogE("sip call intercept OSSUploadEngine.uploadObjectSync: oss client is invalid.");
                    return 0;
                }
            } else {
                this.uploadEngineLogE("sip call intercept OSSUploadEngine.uploadObjectSync: upload path is invalid.");
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.uploadObjectSync: object name is invalid.");
            return 0;
        }
    }

    protected android.os.Bundle canDoUpload(String p8)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (!com.yunke.whats4b.util.FileUtil.isCheckExistInfoFile(p8)) {
            StringBuilder v1_16 = new StringBuffer();
            v1_16.append(p8);
            int v3_0 = this.canDoUpload(v1_16);
            if (v3_0.getBoolean("can_do")) {
                String v8_1 = v1_16.toString();
                if ((new java.io.File(v8_1).length() < 1073741824) || (this.checkCanResume(v8_1))) {
                    v0_1.putString("file_path_name", v8_1);
                    v0_1.putBoolean("is_effective_file", 1);
                    return v0_1;
                } else {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.canDoUpload: use sync cannot resume. ").append(v8_1).toString());
                    v0_1.putBoolean("is_effective_file", 1);
                    return v0_1;
                }
            } else {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.canDoUpload: use sync cannot reuplaod. ").append(p8).toString());
                v0_1.putBoolean("is_effective_file", v3_0.getBoolean("is_effective_file"));
                return v0_1;
            }
        } else {
            this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.canDoUpload: is check exist info file. ").append(p8).toString());
            v0_1.putBoolean("is_effective_file", 0);
            return v0_1;
        }
    }

    protected boolean checkCanResume(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if (new java.io.File(p5).length() < 1073741824) {
                return 1;
            } else {
                return com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).canStartResumeUpload(p5, this.getCallerLogTAG());
            }
        } else {
            return 0;
        }
    }

    protected abstract boolean checkExist(String p0, boolean p1);

    protected boolean checkUploadAsyn(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if (new java.io.File(p5).length() >= 1073741824) {
                return com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).canStartResumeUpload(p5, this.getCallerLogTAG());
            } else {
                return com.yunke.whats4b.upload.UploadManager.getInstance(this.getContext(), this.getCallerLogTAG()).canStartUploadAsync(p5, this.getCallerLogTAG());
            }
        } else {
            return 0;
        }
    }

    protected boolean[] doNext(String p12)
    {
        boolean[] v0_1 = new boolean[2];
        v0_1 = {1, 1};
        if (!android.text.TextUtils.isEmpty(p12)) {
            String v4_4 = com.yunke.whats4b.util.FileUtil.getFileSizeByte(p12);
            if (0 != v4_4) {
                boolean v1_14 = new android.os.Bundle();
                v1_14.putString("KEY_UPLOAD_PATH", p12);
                boolean v1_15 = this.getObjectNamePath(v1_14);
                if (!android.text.TextUtils.isEmpty(v1_15)) {
                    boolean v1_18 = new StringBuilder().append(v1_15).append(com.yunke.whats4b.util.FileUtil.parseFileName(p12)).toString();
                    long v8 = 1073741824;
                    boolean v6_5 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("OSS_RESUME_UPLOAD_FILE_MIN_SIZE", this.getContext(), 1073741824);
                    if (v6_5 >= 1073741824) {
                        v8 = v6_5;
                    }
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.doNext: file size=").append(v4_4).append(" resume upload min size=").append(v8).append(" objectName=").append(v1_18).append(" upload file=").append(p12).toString());
                    if (!com.yunke.whats4b.net.OSSInfoCenter.getInstance(this.getContext()).isOSSAccessKeyEffective(this.getCallerLogTAG())) {
                        this.uploadEngineLogW(new StringBuilder().append("sip call intercept OSSUploadEngine.doNext: oss access key is ineffective.  upload file=").append(p12).toString());
                        if (!this.initOSS(1)) {
                            this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.doNext: reinit oss client failed.  upload file=").append(p12).toString());
                            v0_1[0] = 0;
                            v0_1[1] = 0;
                            return v0_1;
                        }
                    }
                    if (v4_4 >= v8) {
                        boolean v12_6 = this.resumeUploadObject(v1_18, p12);
                        if (!v12_6[0]) {
                            v0_1[1] = v12_6[1];
                        } else {
                            v0_1[0] = 0;
                        }
                    } else {
                        v0_1[1] = this.uploadObjectSync(v1_18, p12);
                    }
                    return v0_1;
                } else {
                    this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.doNext: invalid object name. ").append(p12).toString());
                    v0_1[1] = 0;
                    return v0_1;
                }
            } else {
                this.uploadEngineLogE(new StringBuilder().append("sip call intercept OSSUploadEngine.doNext: empty file. ").append(p12).toString());
                com.yunke.whats4b.util.FileUtil.deleteFile(p12, this.getCallerLogTAG());
                v0_1[1] = 0;
                return v0_1;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.doNext: invalid upload file name.");
            v0_1[1] = 0;
            return v0_1;
        }
    }

    protected void doRun()
    {
        if (this.mOSS != null) {
            if (!android.text.TextUtils.isEmpty(this.mBucketName)) {
                this.uploadEngineLogV("sip call intercept OSSUploadEngine.doRun: start.");
                String v0_3 = this.hasNext();
                while ((!android.text.TextUtils.isEmpty(v0_3)) && (this.doNext(v0_3)[0])) {
                    v0_3 = this.hasNext();
                }
                this.uploadEngineLogV("sip call intercept OSSUploadEngine.doRun: end.");
                return;
            } else {
                this.uploadEngineLogE("sip call intercept OSSUploadEngine.doRun: invalid bucket name.");
                return;
            }
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.doRun: invalid oss client.");
            return;
        }
    }

    protected abstract void doUploadCallback(android.os.Bundle p0, Object p1);

    protected abstract String getClassifyType();

    protected abstract String getObjectNamePath(android.os.Bundle p0);

    protected void handleResumeUploadObjectFail(com.alibaba.sdk.android.oss.model.ResumableUploadRequest p4)
    {
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.handleResumeUploadObjectFail: ").append(p4.getUploadFilePath()).toString());
        String v4_1 = p4.getUploadFilePath();
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            String v0_5 = com.yunke.whats4b.util.FileUtil.resetLastReuploadTime(v4_1, "resumeupload");
            com.yunke.whats4b.util.FileUtil.renameFile(v4_1, v0_5);
            this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.handleResumeUploadObjectFail: reset from ").append(v4_1).append(" to ").append(v0_5).toString());
            return;
        } else {
            return;
        }
    }

    protected void handleResumeUploadObjectSuccess(com.alibaba.sdk.android.oss.model.ResumableUploadRequest p5, String p6)
    {
        String v0_0 = this.getContext();
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.handleResumeUploadObjectSuccess: ").append(p5.getUploadFilePath()).append(" context=").append(v0_0).toString());
        String v1_5 = p5.getUploadFilePath();
        com.yunke.whats4b.upload.UploadManager.getInstance(v0_0, this.getCallerLogTAG()).removeResumeUploadAsyncData(p5.getUploadFilePath(), this.getCallerLogTAG());
        String v5_3 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("OSS_UPLOAD_CALL_BACK_YUNKE_TYPE", this.getContext(), "2");
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept sip call intercept OSSUploadEngine.handleResumeUploadObjectSuccess: callbackType=").append(v5_3).toString());
        if (v5_3.equals("2")) {
            String v5_5 = this.getCallbackPara(v1_5, p6);
            if (v5_5 == null) {
                this.uploadEngineLogE("sip call intercept sip call intercept OSSUploadEngine.handleResumeUploadObjectSuccess: invalid call back para.");
            } else {
                this.doUploadCallback(v5_5, 0);
            }
        }
        com.yunke.whats4b.util.FileUtil.deleteFile(v1_5, this.getCallerLogTAG());
        return;
    }

    protected void handleUploadObjectFailed(com.alibaba.sdk.android.oss.model.PutObjectRequest p3)
    {
        String v3_1 = p3.getUploadFilePath();
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.handleUploadObjectFailed: ").append(v3_1).toString());
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            com.yunke.whats4b.util.FileUtil.renameFile(v3_1, com.yunke.whats4b.util.FileUtil.resetLastReuploadTime(v3_1, "reupload"));
            return;
        } else {
            this.uploadEngineLogE("sip call intercept OSSUploadEngine.handleUploadObjectFailed: invalid file path name.");
            return;
        }
    }

    protected void handleUploadObjectSuccess(com.alibaba.sdk.android.oss.model.PutObjectRequest p5, String p6)
    {
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.handleUploadObjectSuccess: ").append(p5.getUploadFilePath()).toString());
        String v5_1 = p5.getUploadFilePath();
        int v0_4 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("OSS_UPLOAD_CALL_BACK_YUNKE_TYPE", this.getContext(), "2");
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept sip call intercept OSSUploadEngine.handleUploadObjectSuccess: callbackType=").append(v0_4).toString());
        String v6_1 = this.getCallbackPara(v5_1, p6);
        if (v0_4.equals("2")) {
            this.doUploadCallback(v6_1, 0);
        }
        com.yunke.whats4b.util.FileUtil.deleteFile(v5_1, this.getCallerLogTAG());
        com.yunke.whats4b.util.FileUtil.deleteFile(com.yunke.whats4b.util.FileUtil.getCheckExistInfoFile(v5_1), this.getCallerLogTAG());
        return;
    }

    protected abstract String hasNext();

    protected boolean preprocess()
    {
        this.uploadEngineLogV("OSSUploadEngine.preprocess: init");
        this.initBucketName();
        this.initOSS(0);
        return 1;
    }

    public void start()
    {
        if (!this.isCreated()) {
            if (!this.isStarted()) {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.start: invalid status. ").append(this.getRunningStatus()).toString());
            } else {
                this.uploadEngineLogV("sip call intercept OSSUploadEngine.start: has started. ");
            }
        } else {
            this.uploadEngineLogV("sip call intercept OSSUploadEngine.start: start.");
            this.setRunningStatus(2);
            super.start();
        }
        return;
    }
}
