package com.yunke.whats4b.upload;
 class MyDBCallOSSUploadRecallback extends com.yunke.whats4b.upload.ReuploadAction {
    private String mCallerLogTag;

    MyDBCallOSSUploadRecallback(android.content.Context p1, android.os.Bundle p2, String p3)
    {
        super(p1, p2);
        super.mCallerLogTag = "";
        super.mCallerLogTag = p3;
        return;
    }

    private void setRedoThisAction()
    {
        Exception v2_9 = this.getmParaString("fileName");
        if (!android.text.TextUtils.isEmpty(v2_9)) {
            String v3_4 = com.yunke.whats4b.other.MyDBConsts.MYDB_REUPLOAD_PATH;
            com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: parent work path=").append(v3_4).append(" fileName=").append(v2_9).toString());
            long v4_0 = System.currentTimeMillis();
            String v6_11 = new StringBuilder().append(v3_4).append("oss_upload_mydbcall_cb").append("/").append(v4_0).append("_").append("tmp").append("/").toString();
            java.io.RandomAccessFile v9_3 = new java.io.File(v6_11);
            if (!v9_3.exists()) {
                v9_3.mkdirs();
            }
            java.io.File v10_3 = new java.io.File(new StringBuilder().append(v6_11).append("readme.dat").toString());
            if (!v10_3.exists()) {
                try {
                    v10_3.createNewFile();
                } catch (Exception v0_15) {
                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: create tmp readme caught exception. ", v0_15);
                    return;
                }
                java.io.RandomAccessFile v11_1 = new java.io.RandomAccessFile(v10_3, "rw");
                java.io.RandomAccessFile v9_10 = 22;
                try {
                    v11_1.writeInt(22);
                    v11_1.write("oss_upload_mydbcall_cb".getBytes("UTF-8"));
                    v11_1.writeLong(v4_0);
                    v11_1.writeInt(v2_9.length());
                    v11_1.write(v2_9.getBytes("UTF-8"));
                    try {
                        v11_1.close();
                    } catch (Exception v0_3) {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v0_3);
                    }
                    Exception v0_11 = new StringBuilder().append(v3_4).append("oss_upload_mydbcall_cb").append("/").append(v4_0).append("/").toString();
                    com.yunke.whats4b.util.FileUtil.renameFile(v6_11, v0_11);
                    com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: end. rename from ").append(v6_11).append(" to ").append(v0_11).toString());
                    return;
                } catch (Exception v0_16) {
                    v9_10 = v11_1;
                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: write tmp readme caught exception. ", v0_16);
                    if (v9_10 != null) {
                        try {
                            v9_10.close();
                        } catch (Exception v0_2) {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v0_2);
                        }
                    }
                    return;
                } catch (Exception v0_1) {
                    v9_10 = v11_1;
                    if (v9_10 != null) {
                        try {
                            v9_10.close();
                        } catch (Exception v2_0) {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v2_0);
                        }
                    }
                    throw v0_1;
                }
            }
            try {
            } catch (Exception v0_16) {
            } catch (Exception v0_1) {
            }
        } else {
            com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBCallOSSUploadRecallback.setRedoThisAction: invalid file name.");
            return;
        }
    }

    public boolean doAction()
    {
        int v0_2 = this.getmParaString("fileName");
        String v1_1 = com.yunke.whats4b.NetRequest.getNetRequest().ossUploadMyDBCallCallback(this.getmContext(), v0_2, this.mCallerLogTag);
        com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("oss upload MyDBCallOSSUploadRecallback.doAction: fileName=").append(v0_2).append(" res_code=").append(v1_1).toString());
        v1_1.hashCode();
        if (v1_1.equals("-1")) {
            this.setRedoThisAction();
        }
        return 1;
    }

    public void saveReuploadInfo()
    {
        this.setRedoThisAction();
        return;
    }
}
