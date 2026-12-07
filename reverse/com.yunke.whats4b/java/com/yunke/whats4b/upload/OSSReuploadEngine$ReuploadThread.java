package com.yunke.whats4b.upload;
 class OSSReuploadEngine$ReuploadThread extends java.lang.Thread {
    private static final int STATUS_END = 2;
    private static final int STATUS_STARTED = 1;
    private String mCallerLogTag;
    private android.content.Context mContext;
    private int mStatus;
    private Object mStatusLock;
    final synthetic com.yunke.whats4b.upload.OSSReuploadEngine this$0;

    public OSSReuploadEngine$ReuploadThread(com.yunke.whats4b.upload.OSSReuploadEngine p1, android.content.Context p2, String p3)
    {
        this.this$0 = p1;
        this.mCallerLogTag = "";
        this.mStatus = 2;
        this.mStatusLock = new Object();
        this.mContext = 0;
        this.mContext = p2;
        this.mCallerLogTag = p3;
        return;
    }

    private android.os.Bundle canDo(String p12)
    {
        Exception v2_1 = 0;
        if (!android.text.TextUtils.isEmpty(p12)) {
            if (!p12.endsWith("/")) {
                p12 = new StringBuilder().append(p12).append("/").toString();
            }
            String v1_5 = new StringBuilder().append(p12).append("readme.dat").toString();
            String v3_20 = new java.io.File(v1_5);
            if (v3_20.exists()) {
                try {
                    StringBuilder v4_16 = new java.io.RandomAccessFile(v3_20, "r");
                    try {
                        String v3_21 = v4_16.readInt();
                    } catch (Exception v12_11) {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: read readme file caught exception. ").append(v1_5).toString(), v12_11);
                        if (v4_16 != null) {
                            try {
                                v4_16.close();
                            } catch (Exception v12_13) {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v12_13);
                            }
                        }
                        return 0;
                    }
                    if (v3_21 > null) {
                        String v5_13 = new byte[v3_21];
                        String v6_3 = 0;
                        if (v4_16.read(v5_13, 0, v3_21) == v3_21) {
                            String v3_23 = new String(v5_13, "UTF-8");
                            if (!android.text.TextUtils.isEmpty(v3_23)) {
                                com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: got type. ").append(v3_23).toString());
                                switch (v3_23.hashCode()) {
                                    case -2088711410:
                                        if (!v3_23.equals("oss_upload_picture_cb")) {
                                            v6_3 = -1;
                                        } else {
                                            v6_3 = 1;
                                        }
                                    case -467220120:
                                        if (!v3_23.equals("oss_upload_mydbcall_cb")) {
                                        } else {
                                        }
                                        break;
                                    case 1517731060:
                                        if (!v3_23.equals("oss_upload_file_cb")) {
                                        } else {
                                            v6_3 = 3;
                                        }
                                        break;
                                    case 1691623921:
                                        if (!v3_23.equals("oss_upload_video_cb")) {
                                        } else {
                                            v6_3 = 2;
                                        }
                                        break;
                                    default:
                                }
                                if (v6_3 == null) {
                                    Exception v12_16 = this.canDoMyDBCall(p12, v3_23, v4_16);
                                    try {
                                        v4_16.close();
                                    } catch (Exception v2_3) {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v2_3);
                                    }
                                    return v12_16;
                                } else {
                                    if ((v6_3 == 1) || ((v6_3 == 2) || (v6_3 == 3))) {
                                        Exception v12_1 = this.canDoFile(p12, v3_23, v4_16);
                                        try {
                                            v4_16.close();
                                        } catch (Exception v2_0) {
                                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v2_0);
                                        }
                                        return v12_1;
                                    } else {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: unknown type ").append(v3_23).append(" with file ").append(v1_5).toString());
                                        try {
                                            v4_16.close();
                                        } catch (Exception v12_5) {
                                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v12_5);
                                        }
                                        return 0;
                                    }
                                }
                            } else {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDo: invalid type.");
                                try {
                                    v4_16.close();
                                } catch (Exception v12_7) {
                                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v12_7);
                                }
                                return 0;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDo: read type error.");
                            try {
                                v4_16.close();
                            } catch (Exception v12_9) {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v12_9);
                            }
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: invalid type length. ").append(v3_21).toString());
                        try {
                            v4_16.close();
                        } catch (Exception v12_14) {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v12_14);
                        }
                        return 0;
                    }
                } catch (Exception v12_11) {
                    v4_16 = 0;
                } catch (Exception v12_12) {
                    if (v2_1 != null) {
                        try {
                            v2_1.close();
                        } catch (Exception v2_2) {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: close readme file caught exception. ").append(v1_5).toString(), v2_2);
                        }
                    }
                    throw v12_12;
                } catch (Exception v12_12) {
                    v2_1 = v4_16;
                }
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDo: cannot find readme file. ").append(v1_5).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private android.os.Bundle canDoFile(String p11, String p12, java.io.RandomAccessFile p13)
    {
        String v0_1 = new android.os.Bundle();
        String v1_9 = p13.readLong();
        byte[] v3_6 = System.currentTimeMillis();
        String v5_0 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("REDO_OSS_UPLOAD_MYDB_CALL_CB_INTERVAL", this.mContext, 600000);
        byte[] v3_3 = (v3_6 - v1_9);
        com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: sip call intercept mydb call cb (curTime - lastTime)=").append(v3_3).append(" interval=").append(v5_0).toString());
        if (v3_3 >= v5_0) {
            v0_1.putString("workPath", p11);
            v0_1.putString("reupload_action_type", p12);
            String v1_12 = p13.readInt();
            if (v1_12 > null) {
                byte[] v3_4 = new byte[v1_12];
                String v1_13 = p13.read(v3_4, 0, v1_12);
                if (v1_13 > null) {
                    String v1_15 = new String(v3_4, "UTF-8");
                    com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: file work path=").append(p11).append(" objectName=").append(v1_15).append(" type=").append(p12).toString());
                    if (!android.text.TextUtils.isEmpty(v1_15)) {
                        v0_1.putString("objName", v1_15);
                        String v1_16 = p13.readInt();
                        if (v1_16 > null) {
                            byte[] v3_9 = new byte[v1_16];
                            String v1_17 = p13.read(v3_9, 0, v1_16);
                            if (v1_17 > null) {
                                String v1_19 = new String(v3_9, "UTF-8");
                                com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: file work path=").append(p11).append(" md5=").append(v1_19).append(" type=").append(p12).toString());
                                if (!android.text.TextUtils.isEmpty(v1_19)) {
                                    v0_1.putString("md5", v1_19);
                                    String v1_0 = p13.readInt();
                                    if (v1_0 > null) {
                                        byte[] v3_2 = new byte[v1_0];
                                        String v13_1 = p13.read(v3_2, 0, v1_0);
                                        if (v13_1 > null) {
                                            String v13_3 = new String(v3_2, "UTF-8");
                                            if (!android.text.TextUtils.isEmpty(v13_3)) {
                                                v0_1.putString("uploadFilePathName", v13_3);
                                                com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: file work path=").append(p11).append(" upload file path name=").append(v13_3).append(" type=").append(p12).toString());
                                                return v0_1;
                                            } else {
                                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: got invalid upload file path name. ");
                                                return 0;
                                            }
                                        } else {
                                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read upload file path name error. ").append(v13_1).toString());
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read upload file path name len error. ").append(v1_0).toString());
                                        return 0;
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: got invalid md5. ");
                                    return 0;
                                }
                            } else {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read md5 error. ").append(v1_17).toString());
                                return 0;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read md5 length error. ").append(v1_16).toString());
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: got invalid file name. ");
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read object name length error. ").append(v1_13).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoFile: read file name len error. ").append(v1_12).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private android.os.Bundle canDoMyDBCall(String p11, String p12, java.io.RandomAccessFile p13)
    {
        String v0_1 = new android.os.Bundle();
        String v1_5 = p13.readLong();
        String v3_4 = System.currentTimeMillis();
        long v5_0 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("REDO_OSS_UPLOAD_MYDB_CALL_CB_INTERVAL", this.mContext, 600000);
        String v3_0 = (v3_4 - v1_5);
        com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoMyDBCall: sip call intercept mydb call cb (curTime - lastTime)=").append(v3_0).append(" interval=").append(v5_0).toString());
        if (v3_0 >= v5_0) {
            v0_1.putString("workPath", p11);
            v0_1.putString("reupload_action_type", p12);
            String v1_8 = p13.readInt();
            if (v1_8 > null) {
                String v3_1 = new byte[v1_8];
                String v13_1 = p13.read(v3_1, 0, v1_8);
                if (v13_1 > null) {
                    String v13_3 = new String(v3_1, "UTF-8");
                    com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoMyDBCall: mydb call cb work path=").append(p11).append(" file name=").append(v13_3).append(" type=").append(p12).toString());
                    if (!android.text.TextUtils.isEmpty(v13_3)) {
                        v0_1.putString("fileName", v13_3);
                        return v0_1;
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.canDoMyDBCall: got invalid file name. ");
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoMyDBCall: read file name error. ").append(v13_1).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.canDoMyDBCall: read file name len error. ").append(v1_8).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private boolean doNextResupload(android.os.Bundle p4)
    {
        if (p4 != 0) {
            com.yunke.whats4b.upload.ReuploadActionBuilder.getInstance().buildReuploadEngine(this.mContext, p4, this.mCallerLogTag);
            return 1;
        } else {
            return 0;
        }
    }

    private void doReupload()
    {
        String v0_0 = this.hasNext();
        while (v0_0 != null) {
            this.doNextResupload(v0_0);
            v0_0 = this.hasNext();
        }
        if (!this.existNext()) {
            com.yunke.util.YunkeLog.v(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.doReupload: no reupload work exist. ");
        } else {
            com.yunke.whats4b.upload.OSSReuploadEngine.access$200(this.this$0, this.mCallerLogTag);
        }
        return;
    }

    private boolean existNext()
    {
        int v0_0 = com.yunke.whats4b.other.MyDBConsts.MYDB_REUPLOAD_PATH;
        int v1_3 = new java.io.File(v0_0);
        if (v1_3.exists()) {
            int v0_2 = v1_3.listFiles();
            if ((v0_2 != 0) && (v0_2.length != 0)) {
                int v1_2 = v0_2.length;
                int v2_0 = 0;
                while (v2_0 < v1_2) {
                    int v4_0 = v0_2[v2_0];
                    if (v4_0.isDirectory()) {
                        if (this.isValideType(v4_0.getName())) {
                            String v5_3 = v4_0.listFiles();
                            if ((v5_3 != null) && (v5_3.length != 0)) {
                                int v6_1 = 0;
                                while (v6_1 < v5_3.length) {
                                    boolean v7_0 = v5_3[v6_1];
                                    if ((!v7_0.isDirectory()) || (!com.yunke.whats4b.util.OtherUtils.isStrDigital(v7_0.getName()))) {
                                        v6_1++;
                                    } else {
                                        return 1;
                                    }
                                }
                            } else {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.existNext: the reupload type path is empty. ").append(v4_0.getAbsolutePath()).toString());
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.existNext: not valid type. ").append(v4_0.getAbsolutePath()).toString());
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.existNext: not directory. ").append(v4_0.getAbsolutePath()).toString());
                    }
                    v2_0++;
                }
                return 0;
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.existNext: the work path is empty.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.existNext: the work path does not exists. ").append(v0_0).toString());
            v1_3.mkdirs();
            return 0;
        }
    }

    private boolean isValideType(String p3)
    {
        int v1 = 0;
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((p3.equals("oss_upload_mydbcall_cb")) || ((p3.equals("oss_upload_voice_cb")) || ((p3.equals("oss_upload_picture_cb")) || ((p3.equals("oss_upload_video_cb")) || (p3.equals("oss_upload_file_cb")))))) {
                v1 = 1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    private void setmStatus(int p2)
    {
        try {
            this.mStatus = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    protected android.os.Bundle hasNext()
    {
        java.io.File v0_0 = com.yunke.whats4b.other.MyDBConsts.MYDB_REUPLOAD_PATH;
        String v1_4 = new java.io.File(v0_0);
        if (v1_4.exists()) {
            java.io.File v0_6 = v1_4.listFiles();
            if ((v0_6 != null) && (v0_6.length != 0)) {
                String v1_2 = v0_6.length;
                int v4_0 = 0;
                while (v4_0 < v1_2) {
                    int v5_7 = v0_6[v4_0];
                    if (v5_7.isDirectory()) {
                        if (this.isValideType(v5_7.getName())) {
                            String v6_4 = v5_7.listFiles();
                            if ((v6_4 != null) && (v6_4.length != 0)) {
                                int v5_8 = v6_4.length;
                                int v7_4 = 0;
                                while (v7_4 < v5_8) {
                                    String v8_1 = v6_4[v7_4];
                                    if (v8_1.isDirectory()) {
                                        if (com.yunke.whats4b.util.OtherUtils.isStrDigital(v8_1.getName())) {
                                            android.os.Bundle v9_4 = this.canDo(v8_1.getAbsolutePath());
                                            if (v9_4 != null) {
                                                com.yunke.util.YunkeLog.v(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: found path ").append(v8_1.getAbsolutePath()).toString());
                                                com.yunke.whats4b.util.FileUtil.deleteFile(v8_1.getAbsoluteFile(), this.mCallerLogTag);
                                                return v9_4;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: reupload type not directory. ").append(v8_1.getAbsolutePath()).toString());
                                    }
                                    v7_4++;
                                }
                            } else {
                                com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: the reupload type path is empty. ").append(v5_7.getAbsolutePath()).toString());
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: not valid type. ").append(v5_7.getAbsolutePath()).toString());
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: not directory. ").append(v5_7.getAbsolutePath()).toString());
                    }
                    v4_0++;
                }
                return 0;
            } else {
                com.yunke.util.YunkeLog.e(this.mCallerLogTag, "sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: the work path is empty.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(this.mCallerLogTag, new StringBuilder().append("sip call intercept OSSReuploadEngine.ReuploadThread.hasNext: the work path does not exists. ").append(v0_0).toString());
            v1_4.mkdirs();
            return 0;
        }
    }

    public boolean isRunning()
    {
        try {
            int v2 = 1;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
        if (this.mStatus != 1) {
            v2 = 0;
        } else {
        }
        return v2;
    }

    public void run()
    {
        this.setmStatus(1);
        this.doReupload();
        this.setmStatus(2);
        return;
    }
}
