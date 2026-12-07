package com.yunke.whats4b.upload;
public class MyDBFileOSSUploadRecallback extends com.yunke.whats4b.upload.ReuploadAction {
    private String mCallerLogTag;

    MyDBFileOSSUploadRecallback(android.content.Context p1, android.os.Bundle p2, String p3)
    {
        super(p1, p2);
        super.mCallerLogTag = "";
        super.mCallerLogTag = p3;
        return;
    }

    private void setRedoThisAction()
    {
        Exception v2_15 = this.getmParaString("objName");
        if (!android.text.TextUtils.isEmpty(v2_15)) {
            String v3_0 = this.getmParaString("md5");
            if (!android.text.TextUtils.isEmpty(v3_0)) {
                String v4_2 = this.getmParaString("reupload_action_type");
                if (!android.text.TextUtils.isEmpty(v4_2)) {
                    String v5_2 = this.getmParaString("uploadFilePathName");
                    if (!android.text.TextUtils.isEmpty(v5_2)) {
                        String v6_1 = com.yunke.whats4b.other.MyDBConsts.MYDB_REUPLOAD_PATH;
                        com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: parent work path=").append(v6_1).append(" type=").append(v4_2).append(" object name=").append(v2_15).append(" md5=").append(v3_0).append(" uploadFileName=").append(v5_2).toString());
                        long v7_1 = System.currentTimeMillis();
                        String v9_14 = new StringBuilder().append(v6_1).append(v4_2).append("/").append(v7_1).append("_").append("tmp").append("/").toString();
                        java.io.RandomAccessFile v11_7 = new java.io.File(v9_14);
                        if (!v11_7.exists()) {
                            v11_7.mkdirs();
                        }
                        java.io.File v12_3 = new java.io.File(new StringBuilder().append(v9_14).append("readme.dat").toString());
                        if (!v12_3.exists()) {
                            try {
                                v12_3.createNewFile();
                            } catch (String v0_1) {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: create tmp readme caught exception. ", v0_1);
                                return;
                            }
                        }
                        java.io.RandomAccessFile v11_0 = 0;
                        try {
                            java.io.RandomAccessFile v13_1 = new java.io.RandomAccessFile(v12_3, "rw");
                            try {
                                v13_1.writeInt(v4_2.length());
                                v13_1.write(v4_2.getBytes("UTF-8"));
                                v13_1.writeLong(v7_1);
                                v13_1.writeInt(v2_15.length());
                                v13_1.write(v2_15.getBytes("UTF-8"));
                                v13_1.writeInt(v3_0.length());
                                v13_1.write(v3_0.getBytes("UTF-8"));
                                v13_1.writeInt(v5_2.length());
                                v13_1.write(v5_2.getBytes("UTF-8"));
                                try {
                                    v13_1.close();
                                } catch (Exception v1_6) {
                                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v1_6);
                                }
                                String v0_9 = new StringBuilder().append(v6_1).append(v4_2).append("/").append(v7_1).append("/").toString();
                                com.yunke.whats4b.util.FileUtil.renameFile(v9_14, v0_9);
                                com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: end. rename from ").append(v9_14).append(" to ").append(v0_9).toString());
                                return;
                            } catch (Exception v1_2) {
                                v11_0 = v13_1;
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: write tmp readme caught exception. ", v1_2);
                                if (v11_0 != null) {
                                    try {
                                        v11_0.close();
                                    } catch (Exception v1_5) {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v1_5);
                                    }
                                }
                                return;
                            } catch (Exception v1_4) {
                                v11_0 = v13_1;
                                if (v11_0 != null) {
                                    try {
                                        v11_0.close();
                                    } catch (Exception v2_6) {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: close tmp readme caught exception. ", v2_6);
                                    }
                                }
                                throw v1_4;
                            }
                        } catch (Exception v1_2) {
                        } catch (Exception v1_4) {
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: invalid upload file path name.");
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: invalid type.");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: invalid md5.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept MyDBFileOSSUploadRecallback.setRedoThisAction: invalid file name.");
            return;
        }
    }

    public boolean doAction()
    {
        int v0_1 = this.getmParaString("objName");
        String v8 = this.getmParaString("md5");
        String v1_1 = com.yunke.whats4b.NetRequest.getNetRequest().ossUploadFileCallback(this.getmContext(), v0_1, v8, this.getmParaString("reupload_action_type"), this.getmParaString("uploadFilePathName"), this.mCallerLogTag);
        com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("oss upload MyDBFileOSSUploadRecallback.doAction: objectName=").append(v0_1).append(" md5=").append(v8).append(" res_code=").append(v1_1).toString());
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
