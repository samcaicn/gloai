package com.yunke.whats4b.upload;
public class MyDBCallUploadEngine extends com.yunke.whats4b.upload.OSSUploadEngine {
    private static final String TAG = "MyDBCallUploadEngine";

    public MyDBCallUploadEngine(android.content.Context p1, android.os.Bundle p2)
    {
        super(p1, p2);
        return;
    }

    protected boolean checkExist(String p4, boolean p5)
    {
        boolean v0_1 = com.yunke.whats4b.NetRequest.getNetRequest().checkOSSUploadMyDBCallExist(com.yunke.whats4b.util.FileUtil.parseFileName(p4), this.getContext());
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkExist: exist=").append(v0_1).append(" file name=").append(p4).toString());
        if ((v0_1) && (p5 != null)) {
            this.uploadEngineLogV(new StringBuilder().append("sip call intercept OSSUploadEngine.checkExist: delete it since exist. file name=").append(p4).toString());
            com.yunke.whats4b.util.FileUtil.deleteFile(p4, this.getCallerLogTAG());
        }
        return v0_1;
    }

    protected void doUploadCallback(android.os.Bundle p4, Object p5)
    {
        String v0_0 = p4.getString("fileName");
        p4.getString("uploadFilePathName");
        android.os.Bundle v4_1 = com.yunke.whats4b.NetRequest.getNetRequest().ossUploadMyDBCallCallback(this.getContext(), v0_0, this.getCallerLogTAG());
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.doUploadCallback: fileName=").append(v0_0).append(" res_code=").append(v4_1).toString());
        if ((!android.text.TextUtils.isEmpty(v4_1)) && (v4_1.equals("-1"))) {
            android.os.Bundle v4_4 = new android.os.Bundle();
            v4_4.putString("reupload_action_type", "oss_upload_mydbcall_cb");
            v4_4.putString("fileName", v0_0);
            com.yunke.whats4b.upload.OSSReuploadEngine.getInstance(this.getContext()).startReupload(v4_4, this.getCallerLogTAG());
        }
        return;
    }

    protected String getCallerLogTAG()
    {
        return "MyDBCall";
    }

    protected int getCallerLogType()
    {
        return 1;
    }

    protected String getClassifyType()
    {
        return "weChatCall";
    }

    protected String getObjectNamePath(android.os.Bundle p12)
    {
        if (p12 != null) {
            String v12_4 = p12.getString("KEY_UPLOAD_PATH");
            String v0_1 = -1;
            if (!android.text.TextUtils.isEmpty(v12_4)) {
                v0_1 = com.yunke.whats4b.util.FileUtil.parseMyDBCallRecordStartTimeMili(v12_4, this.getCallerLogTAG());
            }
            String v2_1 = com.yunke.whats4b.util.YunkeUtil.getCompanyCodeAndIdno(this.getContext());
            if ((v2_1 != null) && (v2_1.length != 0)) {
                String v5 = v2_1[0];
                String v2_2 = v2_1[1];
                if (!android.text.TextUtils.isEmpty(v2_2)) {
                    if (!android.text.TextUtils.isEmpty(v5)) {
                        String v3_1 = java.util.Calendar.getInstance();
                        if (v0_1 > 0) {
                            v3_1.setTimeInMillis(v0_1);
                        }
                        int v7_4 = v3_1.get(1);
                        Integer v9_1 = (v3_1.get(2) + 1);
                        String v3_2 = v3_1.get(5);
                        Object[] v8_1 = new Object[2];
                        v8_1[0] = Integer.valueOf(v9_1);
                        v8_1[1] = Integer.valueOf(v3_2);
                        String v3_5 = String.format("%02d%02d", v8_1);
                        StringBuffer v4_3 = new StringBuffer();
                        v4_3.append(v2_2);
                        v4_3.append("/");
                        v4_3.append(v5);
                        v4_3.append("/");
                        v4_3.append(v7_4);
                        v4_3.append("/");
                        v4_3.append(v3_5);
                        v4_3.append("/");
                        v4_3.append(com.yunke.whats4b.other.MyDBTypeConsts.OSS_UPLOAD_FILE_CLASSIFY_MYDB_CALL);
                        v4_3.append("/");
                        this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.getObjectNamePath: upload file=").append(v12_4).append(" record time=").append(v0_1).append(" obj name=").append(v4_3.toString()).toString());
                        return v4_3.toString();
                    } else {
                        this.uploadEngineLogE("sip call intercept MyDBCallUploadEngine.getObjectNamePath: invalid idno.");
                        return 0;
                    }
                } else {
                    this.uploadEngineLogE("sip call intercept MyDBCallUploadEngine.getObjectNamePath: invalid company code.");
                    return 0;
                }
            } else {
                this.uploadEngineLogE("sip call intercept MyDBCallUploadEngine.getObjectNamePath: failed to get company code and idno.");
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBCallUploadEngine.getObjectNamePath: invalid para.");
            return "";
        }
    }

    protected String hasNext()
    {
        String v0_0 = this.getWorkPath();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            String v1_4 = new java.io.File(v0_0);
            if (v1_4.exists()) {
                String v1_0 = v1_4.listFiles();
                if ((v1_0 != null) && (v1_0.length != 0)) {
                    String v0_1 = v1_0.length;
                    int v3_1 = 0;
                    while (v3_1 < v0_1) {
                        String v4_0 = v1_0[v3_1];
                        if (v4_0.isFile()) {
                            String v4_1 = v4_0.getAbsolutePath();
                            boolean v5_1 = com.yunke.whats4b.util.FileUtil.parseFileName(v4_1);
                            if (com.yunke.whats4b.util.FileUtil.isMyDBCallTooLongTmpCompressFile(v4_1)) {
                                this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.hasNext: found too long tmp res file ").append(v4_1).toString());
                                com.yunke.whats4b.util.FileUtil.renameCompressInterceptFiles(v4_1, 1, this.getContext());
                            }
                            if (com.yunke.whats4b.util.FileUtil.isValidFileByExtName(v5_1, ".zip", 1)) {
                                String v4_3 = this.canDoUpload(v4_1).getString("file_path_name");
                                if (!android.text.TextUtils.isEmpty(v4_3)) {
                                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.hasNext: found file to upload. ").append(v4_3).toString());
                                    return v4_3;
                                } else {
                                    this.uploadEngineLogV("sip call intercept MyDBCallUploadEngine.hasNext: found file not to upload. ");
                                }
                            }
                        }
                        v3_1++;
                    }
                    return 0;
                } else {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.hasNext: work path contains nothing. ").append(v0_0).toString());
                    return 0;
                }
            } else {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBCallUploadEngine.hasNext: work path does not exists. ").append(v0_0).toString());
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBCallUploadEngine.hasNext: invalid work path.");
            return 0;
        }
    }

    public void start()
    {
        this.uploadEngineLogV("sip call intercept MyDBCallUploadEngine.start: ");
        super.start();
        return;
    }

    protected void uploadEngineLogE(String p2)
    {
        com.yunke.util.YunkeLog.e("MyDBCall", p2);
        return;
    }

    protected void uploadEngineLogE(String p2, Exception p3)
    {
        com.yunke.util.YunkeLog.e("MyDBCall", p2, p3);
        return;
    }

    protected void uploadEngineLogV(String p2)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", p2);
        return;
    }

    protected void uploadEngineLogW(String p2)
    {
        com.yunke.util.YunkeLog.w("MyDBCall", p2);
        return;
    }
}
