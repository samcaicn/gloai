package com.yunke.whats4b.upload;
abstract class MyDBUploadFileBase extends com.yunke.whats4b.upload.OSSUploadEngine {

    public MyDBUploadFileBase(android.content.Context p1, android.os.Bundle p2)
    {
        super(p1, p2);
        return;
    }

    private String getFileInDirectory(String p10)
    {
        if (!android.text.TextUtils.isEmpty(p10)) {
            String v0_9 = new java.io.File(p10);
            if (v0_9.exists()) {
                String v0_1 = v0_9.listFiles();
                if ((v0_1 != null) && (v0_1.length != 0)) {
                    String v2_1 = v0_1.length;
                    int v3 = 0;
                    int v4 = 0;
                    while (v3 < v2_1) {
                        String v5_0 = v0_1[v3];
                        if (v5_0.isFile()) {
                            String v5_1 = v5_0.getAbsolutePath();
                            boolean v6_1 = this.canDoUpload(v5_1);
                            if (v6_1) {
                                String v7_1 = v6_1.getString("file_path_name");
                                boolean v6_2 = v6_1.getBoolean("is_effective_file");
                                if (!android.text.TextUtils.isEmpty(v7_1)) {
                                    return v7_1;
                                } else {
                                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.hasNext: found file not to upload. ").append(v5_1).append(" isEffective=").append(v6_2).toString());
                                    if (v6_2) {
                                        v4 = 1;
                                    }
                                }
                            }
                        }
                        v3++;
                    }
                    if (v4 == 0) {
                        this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.hasNext: no effective file exist. ").append(p10).toString());
                        com.yunke.whats4b.util.FileUtil.deleteFile(p10, this.getCallerLogTAG());
                    }
                    return 0;
                } else {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.getFileInDirectory: path contains nothing. ").append(p10).toString());
                    com.yunke.whats4b.util.FileUtil.deleteFile(p10, this.getCallerLogTAG());
                    return 0;
                }
            } else {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.getFileInDirectory: path not exist. ").append(p10).toString());
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.getFileInDirectory: invalid path.");
            return 0;
        }
    }

    protected boolean checkExist(String p12, boolean p13)
    {
        boolean v0_0 = this.getPara();
        if (v0_0) {
            boolean v0_1 = com.yunke.whats4b.util.OtherUtils.getIntFromString(v0_0.getString("mydb.upload.para.check_exit", "2"), -1);
            if (!v0_1) {
                return 0;
            } else {
                if (v0_1 == 1) {
                    if (p13 != null) {
                        com.yunke.whats4b.util.FileUtil.removeOSSUploadFile(p12, this.getCallerLogTAG());
                    }
                    return 1;
                } else {
                    boolean v0_3 = com.yunke.whats4b.util.FileUtil.readOSSUploadFileCheckExistInfo(p12, this.getCallerLogTAG());
                    if (v0_3) {
                        try {
                            String v6 = v0_3.getString("mydb.upload.para.msgsvrid");
                        } catch (String v12_6) {
                            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: caught exception. ", v12_6);
                            return 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v6)) {
                            String v3_4 = v0_3.getString("mydb.upload.para.check_exit_file_type");
                            if (!android.text.TextUtils.isEmpty(v3_4)) {
                                int v7 = com.yunke.whats4b.util.OtherUtils.getIntFromString(v3_4, -1);
                                String v8 = v0_3.getString("mydb.upload.para.check_exit_wechat_id");
                                if (!android.text.TextUtils.isEmpty(v8)) {
                                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.checkExist: msgsvrid=").append(v6).append(" str_file_type=").append(v3_4).append(" wechatId=").append(v8).toString());
                                    boolean v0_15 = com.yunke.whats4b.NetRequest.getNetRequest().checkOSSUploadFileExist(p12, v6, v7, v8, this.getContext(), this.getCallerLogTAG());
                                    if ((v0_15) && (p13 != null)) {
                                        this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.checkExist: remove existed file. ").append(p12).toString());
                                        com.yunke.whats4b.util.FileUtil.removeOSSUploadFile(p12, this.getCallerLogTAG());
                                    }
                                    return v0_15;
                                } else {
                                    this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: invalid wechatId.");
                                    return 0;
                                }
                            } else {
                                this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: str_file_type.");
                                return 0;
                            }
                        } else {
                            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: invalid msgsvrid.");
                            return 0;
                        }
                    } else {
                        this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: fail to get check exist info.");
                        return 0;
                    }
                }
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.checkExist: invalid para.");
            return 0;
        }
    }

    protected void doUploadCallback(android.os.Bundle p17, Object p18)
    {
        String v9 = p17.getString("objName");
        String v11 = p17.getString("md5");
        String v13 = p17.getString("uploadFilePathName");
        long v14 = p17.getLong("mydb.upload.para.file_data_key", -1);
        com.yunke.whats4b.NetRequest.getNetRequest().getidno(this.getContext());
        android.os.Bundle v0_2 = com.yunke.whats4b.NetRequest.getNetRequest().ossUploadFileCallback(this.getContext(), v9, v11, this.getClassifyType(), v13, this.getCallerLogTAG());
        this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.doUploadCallback: objName=").append(v9).append(" md5=").append(v11).append(" res_code=").append(v0_2).append(" file_data_key=").append(v14).toString());
        if ((!android.text.TextUtils.isEmpty(v0_2)) && (v0_2.equals("-1"))) {
            android.os.Bundle v0_5 = new android.os.Bundle();
            v0_5.putString("reupload_action_type", this.getClassifyType());
            v0_5.putString("objName", v9);
            v0_5.putString("md5", v11);
            v0_5.putString("uploadFilePathName", v13);
            com.yunke.whats4b.upload.OSSReuploadEngine.getInstance(this.getContext()).startReupload(v0_5, this.getCallerLogTAG());
        }
        return;
    }

    protected String getCallerLogTAG()
    {
        return "Weixin";
    }

    protected int getCallerLogType()
    {
        return 2;
    }

    protected String getObjectNamePath(android.os.Bundle p9)
    {
        String v9_1 = com.yunke.whats4b.util.YunkeUtil.getCompanyCodeAndIdno(this.getContext());
        String v1 = v9_1[0];
        String v9_6 = v9_1[1];
        if (!android.text.TextUtils.isEmpty(v9_6)) {
            if (!android.text.TextUtils.isEmpty(v1)) {
                int v3_1 = java.util.Calendar.getInstance();
                int v4_1 = v3_1.get(1);
                Integer v6_1 = (v3_1.get(2) + 1);
                int v3_2 = v3_1.get(5);
                Object[] v5_1 = new Object[2];
                v5_1[0] = Integer.valueOf(v6_1);
                v5_1[1] = Integer.valueOf(v3_2);
                String v0_2 = String.format("%02d%02d", v5_1);
                StringBuffer v2_1 = new StringBuffer();
                v2_1.append(v9_6);
                v2_1.append("/");
                v2_1.append(v1);
                v2_1.append("/");
                v2_1.append(v4_1);
                v2_1.append("/");
                v2_1.append(v0_2);
                v2_1.append("/");
                v2_1.append(this.getClassifyType());
                v2_1.append("/");
                return v2_1.toString();
            } else {
                this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.getObjectNamePath: invalid idno.");
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.getObjectNamePath: invalid company code.");
            return 0;
        }
    }

    protected String hasNext()
    {
        int v0_0 = this.getWorkPath();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            StringBuilder v1_9 = new java.io.File(v0_0);
            if (v1_9.exists()) {
                StringBuilder v1_0 = v1_9.listFiles();
                if ((v1_0 != null) && (v1_0.length != 0)) {
                    int v0_1 = v1_0.length;
                    int v3_1 = 0;
                    while (v3_1 < v0_1) {
                        String v4_0 = v1_0[v3_1];
                        if (v4_0.isDirectory()) {
                            String v4_1 = v4_0.getAbsolutePath();
                            if (com.yunke.whats4b.util.OtherUtils.isStrDigital(com.yunke.whats4b.util.FileUtil.parseFileName(v4_1))) {
                                String v4_2 = this.getFileInDirectory(v4_1);
                                if (!android.text.TextUtils.isEmpty(v4_2)) {
                                    return v4_2;
                                }
                            }
                        }
                        v3_1++;
                    }
                    return 0;
                } else {
                    this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.hasNext: work path contains nothing. ").append(v0_0).toString());
                    return 0;
                }
            } else {
                this.uploadEngineLogV(new StringBuilder().append("sip call intercept MyDBUploadFileBase.hasNext: work path does not exists. ").append(v0_0).toString());
                return 0;
            }
        } else {
            this.uploadEngineLogE("sip call intercept MyDBUploadFileBase.hasNext: invalid work path.");
            return 0;
        }
    }

    protected void uploadEngineLogE(String p2)
    {
        com.yunke.util.YunkeLog.e("Weixin", p2);
        return;
    }

    protected void uploadEngineLogE(String p2, Exception p3)
    {
        com.yunke.util.YunkeLog.e("Weixin", p2, p3);
        return;
    }

    protected void uploadEngineLogV(String p2)
    {
        com.yunke.util.YunkeLog.v("Weixin", p2);
        return;
    }

    protected void uploadEngineLogW(String p2)
    {
        com.yunke.util.YunkeLog.w("Weixin", p2);
        return;
    }
}
