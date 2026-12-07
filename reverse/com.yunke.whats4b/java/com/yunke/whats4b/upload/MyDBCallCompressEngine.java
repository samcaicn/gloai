package com.yunke.whats4b.upload;
public class MyDBCallCompressEngine extends com.yunke.whats4b.upload.UploadEngine {
    private static final String TAG = "MyDBCallCompressEngine";
    private int mDoNothingTimes;

    public MyDBCallCompressEngine(android.content.Context p1, android.os.Bundle p2)
    {
        super(p1, p2);
        super.mDoNothingTimes = 0;
        return;
    }

    private void addDoNothingTimes()
    {
        this.mDoNothingTimes = (this.mDoNothingTimes + 1);
        return;
    }

    private void closeGzipMP3File()
    {
        com.clam314.lamemp3library.SimpleLame.close();
        return;
    }

    private boolean compressInterceptFiles(String p17, String p18)
    {
        void v1 = this;
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  resTmpPath=").append(p17).append(" compressedFileName=").append(p18).toString());
        if (!android.text.TextUtils.isEmpty(p17)) {
            java.io.File v9_1 = new java.io.File(p18);
            java.util.zip.ZipOutputStream v10 = 0;
            try {
                if (v9_1.exists()) {
                    java.util.zip.ZipOutputStream v11_1 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(v9_1));
                    try {
                        int v0_28 = com.yunke.whats4b.util.FileUtil.getAllFileList(p17);
                        String v6_6 = com.yunke.whats4b.util.YunkeUtil.getMyDBCallRecordFormatType(this.getContext());
                    } catch (int v0_2) {
                        v10 = v11_1;
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles: compress ").append(p18).append(" caught exception -> ").toString(), v0_2);
                        if (v10 != null) {
                            try {
                                v10.close();
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  compressed result file ").append(v9_1.getAbsolutePath()).append(" size=").append(v9_1.length()).toString());
                            } catch (int v0_22) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.compressInterceptFiles: close zip output stream caught exception -> ", v0_22);
                            }
                        }
                        return 0;
                    } catch (int v0_1) {
                        long v2_1 = v0_1;
                        v10 = v11_1;
                    }
                    if ((v0_28 != 0) && (v0_28.length > 0)) {
                        int v12_1 = v0_28.length;
                        int v13 = 0;
                        while (v13 < v12_1) {
                            String v14_1 = v0_28[v13];
                            if (v14_1 == null) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  invalid compressSourceFile.");
                            } else {
                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  compress source file ").append(v14_1.getAbsolutePath()).append(" compressFormat=").append(v6_6).toString());
                                if (!v14_1.getName().equals("addion.json")) {
                                    if (!v6_6.equals("myd_call_record_format_type_amr")) {
                                        if (!v6_6.equals("myd_call_record_format_type_mp3")) {
                                            v1 = v1.gzipFile(v14_1, v11_1, v14_1.getName(), 0);
                                        } else {
                                            void v16_1 = this.initGzipMP3File();
                                            v1 = v1.gzipMP3File(v14_1, v11_1, v14_1.getName(), 0);
                                            this = v16_1.closeGzipMP3File();
                                        }
                                    } else {
                                        v1 = v1.gzipAMRFile(v14_1, v11_1, v14_1.getName(), 0);
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  do not compress addition info ").append(v14_1.getAbsolutePath()).toString());
                                }
                            }
                            v13++;
                        }
                    }
                    try {
                        v11_1.close();
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  compressed result file ").append(v9_1.getAbsolutePath()).append(" size=").append(v9_1.length()).toString());
                    } catch (int v0_38) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.compressInterceptFiles: close zip output stream caught exception -> ", v0_38);
                    }
                    return 1;
                } else {
                    v9_1.createNewFile();
                }
            } catch (int v0_2) {
            } catch (int v0_3) {
                v2_1 = v0_3;
            }
            if (v10 != null) {
                try {
                    v10.close();
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  compressed result file ").append(v9_1.getAbsolutePath()).append(" size=").append(v9_1.length()).toString());
                } catch (int v0_13) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.compressInterceptFiles: close zip output stream caught exception -> ", v0_13);
                }
            }
            throw v2_1;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.compressInterceptFiles:  invalid source.");
            return 0;
        }
    }

    private void doEndNotify()
    {
        String v0_0 = this.getContext();
        if (v0_0 == null) {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.doEndNotify: invalid context.");
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept: MyDBCallCompressEngine.doEndNotify: ");
            android.content.Intent v1_0 = new android.content.Intent("mydb.call.record.end");
            v1_0.setPackage("com.android.mydb");
            v0_0.sendBroadcast(v1_0);
        }
        return;
    }

    private void doNextMyDBCallRes(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            String v0_10 = new String[2];
            v0_10[0] = p5;
            String v2_3 = com.yunke.whats4b.util.FileUtil.getLowestDir(p5);
            if (com.yunke.whats4b.util.OtherUtils.isStrDigital(v2_3)) {
                if (this.isValidMyDBCallPath(p5)) {
                    v0_10[1] = v2_3;
                    this.doNextMyDBCallRes(v0_10);
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: invalid next mydbcall path,delete it. ").append(p5).toString());
                    com.yunke.whats4b.util.FileUtil.deleteFile(p5, "MyDBCall");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: invalid next mydbcall key. ").append(p5).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: invalid next mydbcall.");
            return;
        }
    }

    private void doNextMyDBCallRes(String[] p10)
    {
        android.content.Context v0_0 = 0;
        String v1 = p10[0];
        String v10_9 = p10[1];
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: get res path ").append(v1).toString());
        String[] v3_2 = this.getCompressFileName(v1, v10_9, 0);
        if ((v3_2 != null) && (v3_2.length != 0)) {
            if (android.text.TextUtils.isEmpty(v3_2[0])) {
                v3_2[0] = this.getDefaultCompressFileName(v1, v10_9)[v0_0];
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: get default compress name ").append(v3_2[0]).toString());
            }
            if (!this.compressInterceptFiles(v1, v3_2[0])) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: fail to compress ").append(v3_2[0]).toString());
            } else {
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: finish compress ").append(v3_2[0]).append(" delete path ").append(v1).toString());
                if (com.yunke.whats4b.util.YunkeUtil.getConfigStringValueInt("MYDB_CALL_UPLOAD_USE_OSS", this.getContext(), 0) != 1) {
                    if (com.yunke.whats4b.mydbcall.AudioInterceptTools.getFileSize(v3_2[0]) <= 94371840) {
                        com.yunke.whats4b.util.FileUtil.renameCompressInterceptFiles(v3_2[0], 1, this.getContext());
                    } else {
                        this.splitCompressInterceptFiles(v3_2[v0_0], com.yunke.whats4b.util.FileUtil.renameCompressInterceptFiles(v3_2[0], v0_0, this.getContext()));
                    }
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: use oss upload engine. ").append(v3_2[0]).toString());
                    com.yunke.whats4b.util.FileUtil.renameCompressInterceptFiles(v3_2[0], 1, this.getContext());
                }
            }
            com.yunke.whats4b.util.FileUtil.deleteFile(v1, "MyDBCall");
            this.doEndNotify();
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: fail to get compress file name. ");
            com.yunke.whats4b.util.FileUtil.deleteFile(v1, "MyDBCall");
            return;
        }
    }

    private boolean doNextMyDBCallRes()
    {
        String v0_1 = new String[] {0, 0});
        int v1_1 = this.getWorkPath();
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            String v2_1 = new java.io.File(v1_1);
            if (v2_1.exists()) {
                String v2_2 = v2_1.listFiles();
                if ((v2_2 != null) && (v2_2.length != 0)) {
                    int v1_0 = v2_2.length;
                    int v5_2 = 0;
                    String v6 = 0;
                    while (v5_2 < v1_0) {
                        String v7_0 = v2_2[v5_2];
                        if (v7_0.isDirectory()) {
                            String v7_1 = v7_0.getAbsolutePath();
                            StringBuilder v8_1 = com.yunke.whats4b.util.FileUtil.getLowestDir(v7_1);
                            if (com.yunke.whats4b.util.OtherUtils.isStrDigital(v8_1)) {
                                if (!this.isNextMyDBCallResOnWorking(v7_1)) {
                                    v0_1[0] = v7_1;
                                    v0_1[1] = v8_1;
                                    this.doNextMyDBCallRes(v0_1);
                                    v6 = 1;
                                } else {
                                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: res path is still on working. ").append(v7_1).toString());
                                }
                            }
                        }
                        v5_2++;
                    }
                    return v6;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: work path contains nothing. ").append(v1_1).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: work path does not exists. ").append(v1_1).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.doNextMyDBCallRes: invalid work path.");
            return 0;
        }
    }

    private void findDirRecordingRecordFiles(String p7, java.util.ArrayList p8, java.util.ArrayList p9)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.io.File[] v0_3 = new java.io.File(p7);
            if (v0_3.isDirectory()) {
                java.io.File[] v0_1 = v0_3.listFiles();
                if ((v0_1 != null) && (v0_1.length != 0)) {
                    int v7_1 = v0_1.length;
                    int v2_1 = 0;
                    while (v2_1 < v7_1) {
                        String v3_0 = v0_1[v2_1];
                        if (!v3_0.isDirectory()) {
                            String v3_1 = v3_0.getAbsolutePath();
                            if (!com.yunke.whats4b.util.FileUtil.isMyDBCallRecord(v3_1)) {
                                if (!com.yunke.whats4b.util.FileUtil.parseExtFileName(v3_1, 1).equalsIgnoreCase(".recording")) {
                                    StringBuilder v4_5 = com.yunke.whats4b.util.FileUtil.parseFileName(v3_1);
                                    if ((android.text.TextUtils.isEmpty(v4_5)) || (!v4_5.equals("addion.json"))) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isNextMyDBCallResOnWorking: found unknown file type. ").append(v3_1).toString());
                                    }
                                } else {
                                    p8.add(v3_1);
                                }
                            } else {
                                p9.add(v3_1);
                            }
                        } else {
                            this.findDirRecordingRecordFiles(v3_0.getAbsolutePath(), p8, p9);
                        }
                        v2_1++;
                    }
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.findDirRecordingRecordFiles: empty dir. ").append(p7).toString());
                    return;
                }
            } else {
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.findDirRecordingRecordFiles: invalid dir path. ");
            return;
        }
    }

    private int flushAndRelease(java.util.zip.ZipOutputStream p4, java.io.BufferedOutputStream p5)
    {
        String v0_1 = new byte[640];
        com.yunke.whats4b.util.OtherUtils.clearByteBuffer(v0_1);
        int v1 = com.clam314.lamemp3library.SimpleLame.flush(v0_1);
        if (v1 > 0) {
            try {
                if (p5 == null) {
                    p4.write(v0_1, 0, v1);
                } else {
                    p5.write(v0_1, 0, v1);
                }
            } catch (java.io.IOException v4_1) {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.flushAndRelease: caught exception -> ", v4_1);
            }
            return v1;
        }
        return 0;
    }

    private String[] getCompressFileName(String p8, String p9, boolean p10)
    {
        if (!p8.endsWith("/")) {
            p8 = new StringBuilder().append(p8).append("/").toString();
        }
        String v0_5 = new StringBuilder().append(p8).append("addion.json").toString();
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: addition file ").append(v0_5).toString());
        if (!com.yunke.whats4b.util.FileUtil.isFileExist(v0_5)) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: addition file not exist. ").append(v0_5).toString());
            String v8_6 = this.getDefaultCompressFileName(p8, p9);
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: end with key ").append(p9).append(" res=").append(v8_6[0]).append(" backup res=").append(v8_6[1]).toString());
            return v8_6;
        } else {
            String v1_14 = com.yunke.whats4b.util.FileUtil.readJsonStringFromFile(v0_5);
            if (!android.text.TextUtils.isEmpty(v1_14)) {
                String[] v5_0 = com.yunke.whats4b.util.OtherUtils.parseStringFromJson(v1_14, new String[] {"compress_res_file_name", "compress_res_backup_file_name"}));
                if ((v5_0 != null) && (v5_0.length != 0)) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: addition info ").append(v1_14).append(" compressFileName=(").append(v5_0[0]).append(" , ").append(v5_0[1]).append(")").toString());
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: parse addition info failed. ").append(v1_14).toString());
                    v5_0 = this.getDefaultCompressFileName(p8, p9);
                }
                if (p10 != null) {
                    com.yunke.whats4b.util.FileUtil.deleteFile(v0_5, "MyDBCall");
                }
                return v5_0;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.getCompressFileName: cannot get addtion info. addition file ").append(v0_5).toString());
                com.yunke.whats4b.util.FileUtil.deleteFile(v0_5, "MyDBCall");
                return this.getDefaultCompressFileName(p8, p9);
            }
        }
    }

    private String[] getDefaultCompressFileName(String p4, String p5)
    {
        String[] v4_1 = new String[2];
        int v0_4 = System.currentTimeMillis();
        StringBuffer v2_1 = new StringBuffer();
        v2_1.append(p5);
        v2_1.append("_");
        v2_1.append(v0_4);
        v2_1.append("_");
        v2_1.append("wxid");
        v2_1.append("_");
        v2_1.append("0-1");
        v2_1.append(".tmpzip");
        v4_1[0] = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.YUYIN_RECORD_PATH).append(v2_1.toString()).toString();
        v4_1[1] = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.YUYIN_RECORD_BACKUP_PATH).append(v2_1.toString()).toString();
        return v4_1;
    }

    private void gzipAMRFile(java.io.File p9, java.util.zip.ZipOutputStream p10, String p11, java.io.BufferedOutputStream p12)
    {
        if (p10 != null) {
            int v4 = 0;
            if (!p9.isDirectory()) {
                if (!p9.isFile()) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: invalid source");
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipAMRFile: found file ").append(p9.getAbsolutePath()).toString());
                    String v3_0 = 0;
                    try {
                        if (!this.isPCMFile(p11)) {
                            p10.putNextEntry(new java.util.zip.ZipEntry(p11));
                            String v11_7 = new java.io.FileInputStream(p9);
                            try {
                                String v5_11 = new com.yunke.whats4b.mydbcall.AmrInputStream(v11_7);
                                v3_0 = 35;
                                try {
                                    p10.write(35);
                                    p10.write(33);
                                    p10.write(65);
                                    p10.write(77);
                                    p10.write(82);
                                    p10.write(10);
                                    String v3_19 = new byte[640];
                                    int v6 = 0;
                                } catch (Exception v9_4) {
                                    v3_0 = v5_11;
                                }
                                while(true) {
                                    int v7 = v5_11.read(v3_19);
                                    if (v7 <= 0) {
                                        break;
                                    }
                                    if (p12 == null) {
                                        p10.write(v3_19, 0, v7);
                                    } else {
                                        p12.write(v3_19, 0, v7);
                                    }
                                    v6 += v7;
                                }
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipAMRFile: read_total_len=").append(v6).append(" read source total size=").append(v5_11.getReadSourceTotalSize()).append(" source file size=").append(p9.length()).append(" ").append(p9.getAbsolutePath()).toString());
                                p10.closeEntry();
                                try {
                                    v5_11.close();
                                    try {
                                        v11_7.close();
                                    } catch (Exception v9_2) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: close input source stream caught exception -> ", v9_2);
                                    }
                                    return;
                                } catch (Exception v9_1) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: close amr input stream caught exception -> ", v9_1);
                                }
                            } catch (Exception v9_4) {
                            }
                        } else {
                            p11 = new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p11)).append(".amr").toString();
                        }
                    } catch (Exception v9_4) {
                        v11_7 = 0;
                    }
                    if (v3_0 != null) {
                        try {
                            v3_0.close();
                        } catch (Exception v10_1) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: close amr input stream caught exception -> ", v10_1);
                        }
                    }
                    if (v11_7 != null) {
                        try {
                            v11_7.close();
                        } catch (Exception v10_2) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: close input source stream caught exception -> ", v10_2);
                        }
                    }
                    throw v9_4;
                }
            } else {
                int v0_6;
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipAMRFile: found directory ").append(p9.getAbsolutePath()).toString());
                Exception v9_5 = p9.listFiles();
                if (v9_5 == null) {
                    v0_6 = 0;
                } else {
                    v0_6 = v9_5.length;
                }
                if ((p11 != null) && (!p11.endsWith("/"))) {
                    p11 = new StringBuilder().append(p11).append("/").toString();
                }
                p10.putNextEntry(new java.util.zip.ZipEntry(p11));
                p10.closeEntry();
                while (v4 < v0_6) {
                    this.gzipAMRFile(v9_5[v4], p10, new StringBuilder().append(p11).append("/").append(v9_5[v4].getName()).toString(), p12);
                    v4++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipAMRFile: invalid out");
            return;
        }
    }

    private void gzipFile(java.io.File p12, java.util.zip.ZipOutputStream p13, String p14, java.io.BufferedOutputStream p15)
    {
        if (p13 != null) {
            int v4 = 0;
            if (!p12.isDirectory()) {
                if (!p12.isFile()) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: invalid source");
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipFile: found file ").append(p12.getAbsolutePath()).toString());
                    String v3_7 = 0;
                    try {
                        p13.putNextEntry(new java.util.zip.ZipEntry(p14));
                        String v14_4 = new java.io.FileInputStream(p12);
                        try {
                            java.io.BufferedInputStream v5_5 = new java.io.BufferedInputStream(v14_4);
                            v3_7 = 1024;
                            try {
                                byte[] v6 = new byte[1024];
                                long v7 = 0;
                            } catch (Exception v12_3) {
                                v3_7 = v5_5;
                                if (v3_7 != null) {
                                    try {
                                        v3_7.close();
                                    } catch (Exception v13_1) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: close bufferd input stream caught exception -> ", v13_1);
                                    }
                                }
                                if (v14_4 != null) {
                                    try {
                                        v14_4.close();
                                    } catch (Exception v13_2) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: close input source stream caught exception -> ", v13_2);
                                    }
                                }
                                throw v12_3;
                            }
                            while(true) {
                                long v9_0 = v5_5.read(v6, 0, 1024);
                                if (v9_0 <= 0) {
                                    break;
                                }
                                if (p15 == null) {
                                    p13.write(v6, 0, v9_0);
                                } else {
                                    p15.write(v6, 0, v9_0);
                                }
                                v7 += ((long) v9_0);
                            }
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipFile: source=").append(p12.getAbsolutePath()).append(" read total size=").append(v7).toString());
                            p13.closeEntry();
                            try {
                                v5_5.close();
                                try {
                                    v14_4.close();
                                } catch (Exception v12_10) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: close input source stream caught exception -> ", v12_10);
                                }
                            } catch (Exception v12_9) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: close bufferd input stream caught exception -> ", v12_9);
                            }
                        } catch (Exception v12_3) {
                        }
                    } catch (Exception v12_3) {
                        v14_4 = 0;
                    }
                }
            } else {
                int v0_6;
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipFile: found directory ").append(p12.getAbsolutePath()).toString());
                Exception v12_11 = p12.listFiles();
                if (v12_11 == null) {
                    v0_6 = 0;
                } else {
                    v0_6 = v12_11.length;
                }
                if ((p14 != null) && (!p14.endsWith("/"))) {
                    p14 = new StringBuilder().append(p14).append("/").toString();
                }
                p13.putNextEntry(new java.util.zip.ZipEntry(p14));
                p13.closeEntry();
                while (v4 < v0_6) {
                    this.gzipFile(v12_11[v4], p13, new StringBuilder().append(p14).append(v12_11[v4].getName()).toString(), p15);
                    v4++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipFile: invalid out");
            return;
        }
    }

    private void gzipMP3File(java.io.File p17, java.util.zip.ZipOutputStream p18, String p19, java.io.BufferedOutputStream p20)
    {
        void v1 = this;
        Exception v2_3 = p19;
        if (p18 != null) {
            long v8_0 = 0;
            if (!p17.isDirectory()) {
                if (!p17.isFile()) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: invalid source");
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipMP3File: found file ").append(p17.getAbsolutePath()).toString());
                    int v7_5 = 0;
                    try {
                        p18.putNextEntry(new java.util.zip.ZipEntry(p19));
                        Exception v2_5 = new java.io.FileInputStream(p17);
                        try {
                            java.io.BufferedInputStream v10_1 = new java.io.BufferedInputStream(v2_5);
                            v7_5 = 640;
                            try {
                                byte[] v11 = new byte[640];
                                byte[] v12 = new byte[640];
                                long v13_0 = 0;
                            } catch (Exception v0_1) {
                                Exception v3_0 = v0_1;
                                v7_5 = v10_1;
                                if (v7_5 != 0) {
                                    try {
                                        v7_5.close();
                                    } catch (Exception v0_2) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: close bufferd input stream caught exception -> ", v0_2);
                                    }
                                }
                                if (v2_5 != null) {
                                    try {
                                        v2_5.close();
                                    } catch (Exception v0_3) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: close input source stream caught exception -> ", v0_3);
                                    }
                                }
                                throw v3_0;
                            }
                            while(true) {
                                short[] v15_0 = v10_1.read(v11, v8_0, v7_5);
                                if (v15_0 <= null) {
                                    break;
                                }
                                short[] v15_1 = com.yunke.whats4b.util.OtherUtils.bufferByte2ShortLittle(v11, v15_0);
                                if (v15_1 == null) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: invalid mp3 in buffer. source=").append(p17.getAbsolutePath()).toString());
                                } else {
                                    if (v15_1.length != 0) {
                                        com.yunke.whats4b.util.OtherUtils.clearByteBuffer(v12);
                                        int v7_30 = com.clam314.lamemp3library.SimpleLame.encode(v15_1, v15_1, v15_1.length, v12);
                                        if (v7_30 > 0) {
                                            if (p20 == null) {
                                                p18.write(v12, v8_0, v7_30);
                                            } else {
                                                p20.write(v12, v8_0, v7_30);
                                            }
                                            v13_0 += ((long) v7_30);
                                        }
                                    } else {
                                    }
                                }
                                v7_5 = 640;
                                v8_0 = 0;
                            }
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipMP3File: source=").append(p17.getAbsolutePath()).append(" read total size=").append((v13_0 + ((long) this.flushAndRelease(p18, p20)))).append(" source size=").append(p17.length()).toString());
                            p18.closeEntry();
                            try {
                                v10_1.close();
                                try {
                                    v2_5.close();
                                } catch (Exception v0_9) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: close input source stream caught exception -> ", v0_9);
                                }
                            } catch (Exception v0_8) {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: close bufferd input stream caught exception -> ", v0_8);
                            }
                        } catch (Exception v0_7) {
                            v3_0 = v0_7;
                        }
                    } catch (Exception v0_6) {
                        v3_0 = v0_6;
                        v2_5 = 0;
                    }
                }
            } else {
                int v5_2;
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.gzipMP3File: found directory ").append(p17.getAbsolutePath()).toString());
                java.io.File[] v4_5 = p17.listFiles();
                if (v4_5 == null) {
                    v5_2 = 0;
                } else {
                    v5_2 = v4_5.length;
                }
                if ((p19 != null) && (!p19.endsWith("/"))) {
                    v2_3 = new StringBuilder().append(p19).append("/").toString();
                }
                p18.putNextEntry(new java.util.zip.ZipEntry(v2_3));
                p18.closeEntry();
                while (v8_0 < v5_2) {
                    v1 = v1.gzipMP3File(v4_5[v8_0], p18, new StringBuilder().append(v2_3).append(v4_5[v8_0].getName()).toString(), p20);
                    v8_0++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallCompressEngine.gzipMP3File: invalid out");
            return;
        }
    }

    private android.os.Bundle hasNextMyDBCallRes()
    {
        android.os.Bundle v0_0 = this.getWorkPath();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            String v1_16 = new java.io.File(v0_0);
            if (v1_16.exists()) {
                String v1_0 = v1_16.listFiles();
                if ((v1_0 != null) && (v1_0.length != 0)) {
                    android.os.Bundle v0_2 = new android.os.Bundle();
                    String v2_0 = v1_0.length;
                    int v4_2 = 0;
                    int v5 = 0;
                    while (v4_2 < v2_0) {
                        String v6_0 = v1_0[v4_2];
                        if (v6_0.isDirectory()) {
                            String v6_1 = v6_0.getAbsolutePath();
                            if (com.yunke.whats4b.util.OtherUtils.isStrDigital(com.yunke.whats4b.util.FileUtil.getLowestDir(v6_1))) {
                                if (!this.isNextMyDBCallResOnWorking(v6_1)) {
                                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.hasNextMyDBCallRes: found res path. ").append(v6_1).toString());
                                    v0_2.putString("uploadFilePathName", v6_1);
                                    break;
                                } else {
                                    v5 = 1;
                                }
                            }
                        }
                        v4_2++;
                    }
                    v0_2.putBoolean("hasUploadFileOnWorking", v5);
                    return v0_2;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.hasNextMyDBCallRes: work path contains nothing. ").append(v0_0).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.hasNextMyDBCallRes: work path does not exists. ").append(v0_0).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.hasNextMyDBCallRes: invalid work path.");
            return 0;
        }
    }

    private boolean hasTooManyDoNothingTimes()
    {
        int v0_1;
        if (this.mDoNothingTimes <= 5) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    private void initDoNothingTimes()
    {
        this.mDoNothingTimes = 0;
        return;
    }

    private void initGzipMP3File()
    {
        com.clam314.lamemp3library.SimpleLame.init(16000, 1, 16000, 32);
        return;
    }

    private boolean isMyDBCallOwnerOppositeMatch(String p21)
    {
        if (!android.text.TextUtils.isEmpty(p21)) {
            if (com.yunke.whats4b.util.FileUtil.isExist(p21)) {
                String v1_4 = new java.io.File(p21).listFiles();
                if ((v1_4 != null) && (v1_4.length != 0)) {
                    int v0_12 = v1_4.length;
                    long v4_3 = "";
                    long v14_0 = 0;
                    String v8_6 = -1;
                    long v10_0 = -1;
                    String v12_1 = -1;
                    String v6_1 = -1;
                    String v5_8 = "";
                    while (v14_0 < v0_12) {
                        long[] v16_0 = v1_4[v14_0];
                        if (v16_0 != null) {
                            String v15 = v16_0.getName();
                            if (!v15.equalsIgnoreCase("owner")) {
                                if (v15.equalsIgnoreCase("opposite")) {
                                    String v2_5 = com.yunke.whats4b.util.FileUtil.getCallRecordFileInPath(v16_0.getAbsolutePath(), "MyDBCall");
                                    if (!android.text.TextUtils.isEmpty(v2_5)) {
                                        String v8_1;
                                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: opposite path got record files. ").append(v2_5).toString());
                                        String v5_7 = com.yunke.whats4b.util.FileUtil.parseStartTimeAndEndTimeForMyDBCallRecord(com.yunke.whats4b.util.FileUtil.parseFileName(v2_5), "MyDBCall");
                                        if (v5_7 != null) {
                                            v8_1 = 0;
                                        } else {
                                            v8_1 = 1;
                                        }
                                        int v9_1;
                                        if (v5_7.length != 0) {
                                            v9_1 = 0;
                                        } else {
                                            v9_1 = 1;
                                        }
                                        if ((v8_1 | v9_1) == 0) {
                                            v5_8 = v2_5;
                                            v8_6 = v5_7[0];
                                            v12_1 = v5_7[1];
                                        } else {
                                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: failed to parse start time and end time of the opposite. ").append(v16_0.getAbsolutePath()).toString());
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: opposite path has not record files. ").append(v16_0.getAbsolutePath()).toString());
                                        return 0;
                                    }
                                }
                            } else {
                                String v2_7 = com.yunke.whats4b.util.FileUtil.getCallRecordFileInPath(v16_0.getAbsolutePath(), "MyDBCall");
                                if (!android.text.TextUtils.isEmpty(v2_7)) {
                                    String v6_2;
                                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: owner path got record files. ").append(v2_7).toString());
                                    long v4_11 = com.yunke.whats4b.util.FileUtil.parseStartTimeAndEndTimeForMyDBCallRecord(com.yunke.whats4b.util.FileUtil.parseFileName(v2_7), "MyDBCall");
                                    if (v4_11 != 0) {
                                        v6_2 = 0;
                                    } else {
                                        v6_2 = 1;
                                    }
                                    int v7_1;
                                    if (v4_11.length != 0) {
                                        v7_1 = 0;
                                    } else {
                                        v7_1 = 1;
                                    }
                                    if ((v6_2 | v7_1) == 0) {
                                        v4_3 = v2_7;
                                        v6_1 = v4_11[0];
                                        v10_0 = v4_11[1];
                                    } else {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: failed to parse start time and end time of the owner. ").append(v16_0.getAbsolutePath()).toString());
                                        return 0;
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: owner path has not record files. ").append(v16_0.getAbsolutePath()).toString());
                                    return 0;
                                }
                            }
                        }
                        v14_0++;
                    }
                    int v0_36;
                    if (v6_1 <= v8_6) {
                        v0_36 = (v8_6 - v6_1);
                    } else {
                        v0_36 = (v6_1 - v8_6);
                    }
                    long v14_1;
                    if (v10_0 <= v12_1) {
                        v14_1 = (v12_1 - v10_0);
                    } else {
                        v14_1 = (v10_0 - v12_1);
                    }
                    long[] v16_1 = v5_8;
                    long[] v17 = v4_3;
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: owner(").append(v6_1).append(",").append(v10_0).append("),opposite(").append(v8_6).append(",").append(v12_1).append(")").toString());
                    if ((v6_1 >= 0) && ((v10_0 >= 0) && ((v8_6 >= 0) && (v12_1 >= 0)))) {
                        long v4_19 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("MYDBCALL_OWNER_OPPOSITE_TIME_DIFF_MAX", this.getContext(), 300000);
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: diff start=").append(v0_36).append(" diff end=").append(v14_1).append(" diff max=").append(v4_19).toString());
                        if (v0_36 <= v4_19) {
                            if (v14_1 <= v4_19) {
                                return 1;
                            } else {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: end time not match.");
                                return 0;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: start time not match.");
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: start time or end time invalid. owner=").append(v17).append(" opposite=").append(v16_1).toString());
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: the path has nothing. ").append(p21).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: the path does not exist. ").append(p21).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isMyDBCallOwnerOppositeMatch: invalid path. ").append(p21).toString());
            return 0;
        }
    }

    private boolean isNextMyDBCallResOnWorking(String p5)
    {
        String v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        int v2_2 = new java.io.File(p5);
        if (v2_2.exists()) {
            if (!v2_2.isDirectory()) {
                return v2_2.getAbsolutePath().endsWith(".recording");
            } else {
                this.findDirRecordingRecordFiles(v2_2.getAbsolutePath(), v0_1, v1_1);
                if ((v0_1.size() <= 0) || (v1_1.size() <= 0)) {
                    if ((v0_1.size() <= 0) || (v1_1.size() != 0)) {
                        if ((v0_1.size() != 0) || (v1_1.size() <= 0)) {
                            // Both branches of the condition point to the same code.
                            // if ((v0_1.size() == 0) && (v1_1.size() != 0)) {
                                return 1;
                            // }
                        } else {
                            return 0;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    private boolean isPCMFile(String p4)
    {
        if (p4) {
            int v1_1 = p4.length();
            if (v1_1 > 4) {
                boolean v4_2 = p4.substring((v1_1 - 4), v1_1);
                if ((v4_2) && (v4_2.length() > 0)) {
                    return v4_2.equals(".pcm");
                }
            }
        }
        return 0;
    }

    private boolean isValidMyDBCallPath(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if (!p5.endsWith("/")) {
                p5 = new StringBuilder().append(p5).append("/").toString();
            }
            StringBuilder v0_6 = new StringBuilder().append(p5).append("owner").toString();
            if (com.yunke.whats4b.util.FileUtil.isExist(v0_6)) {
                if (com.yunke.whats4b.util.FileUtil.hasMyDBCallRecord(v0_6, "MyDBCall")) {
                    StringBuilder v0_11 = new StringBuilder().append(p5).append("opposite").toString();
                    if (com.yunke.whats4b.util.FileUtil.isExist(v0_11)) {
                        if (com.yunke.whats4b.util.FileUtil.hasMyDBCallRecord(v0_11, "MyDBCall")) {
                            if (this.isMyDBCallOwnerOppositeMatch(p5)) {
                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: got valid next mydbcall path. ").append(p5).toString());
                                return 1;
                            } else {
                                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: owner and opposite are not match. ");
                                return 0;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: opposite has not mydb call record. ").append(v0_11).toString());
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: opposite path not exist. ").append(p5).toString());
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: owner has not mydb call record. ").append(v0_6).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: owner path not exist. ").append(p5).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.isValidMyDBCallPath: invalid path. ");
            return 0;
        }
    }

    private void renameSplitCompressInterceptTmpFile(String p5, String p6)
    {
        String v0_1 = new java.io.File(p5);
        if (v0_1.exists()) {
            String v6_2 = new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p5)).append(".z").append(p6).toString();
            v0_1.renameTo(new java.io.File(v6_2));
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.renameSplitCompressInterceptTmpFile: org file ").append(p5).append(" new file ").append(v6_2).toString());
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.renameSplitCompressInterceptTmpFile: split tmp file ").append(p5).append(" does not exist.").toString());
            return;
        }
    }

    private void splitCompressInterceptFiles(String p39, String p40)
    {
        void v1 = this;
        Exception v8_3 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: compressedFileOrgName=").append(p39).toString());
        Exception v10_0 = com.yunke.whats4b.mydbcall.AudioInterceptTools.getFileSize(p39);
        if (v10_0 >= 0) {
            if (v10_0 > 94371840) {
                String v18 = " caught exception -> ";
                String v0_48 = ((int) (v10_0 / 94371840));
                if ((v10_0 % 94371840) != 0) {
                    v0_48++;
                }
                Exception v5_8 = v0_48;
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: the file ").append(p39).append(" split size ").append(v10_0).append(" into ").append(v5_8).append(" count.").toString());
                try {
                    Throwable v3_0;
                    String v11_0;
                    String v4_0;
                    String v0_139 = new java.io.File(p39);
                } catch (String v0_0) {
                    v4_0 = p39;
                    v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                    Exception v5_0 = " buffer caught exception -> ";
                    v11_0 = " caught exception -> ";
                    Exception v6_0 = 0;
                    int v24_0 = 0;
                    try {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: split ").append(v4_0).append(v11_0).toString(), v0_0);
                    } catch (String v0_84) {
                        Throwable v2_4 = v0_84;
                        if (v6_0 != null) {
                            try {
                                v6_0.close();
                            } catch (String v0_85) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v5_0).toString(), v0_85);
                            }
                        }
                        if (v24_0 != 0) {
                            try {
                                v24_0.close();
                            } catch (String v0_93) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v11_0).toString(), v0_93);
                            }
                        }
                        throw v2_4;
                    }
                    if (v6_0 != null) {
                        try {
                            v6_0.close();
                        } catch (String v0_101) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v5_0).toString(), v0_101);
                        }
                    }
                    if (v24_0 == 0) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: remove ").append(v4_0).toString());
                        String v0_121 = new java.io.File(v4_0);
                        if ((v0_121.exists()) && (v0_121.isFile())) {
                            v0_121.delete();
                        }
                        return;
                    } else {
                        try {
                            v24_0.close();
                        } catch (String v0_108) {
                            Throwable v2_2 = v0_108;
                            String v0_11 = new StringBuilder();
                            com.yunke.util.YunkeLog.e("MyDBCall", v0_11.append(v3_0).append(v4_0).append(v11_0).toString(), v2_2);
                        }
                    }
                } catch (String v0_81) {
                    v4_0 = p39;
                    v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                    v5_0 = " buffer caught exception -> ";
                    v11_0 = " caught exception -> ";
                    v2_4 = v0_81;
                    v6_0 = 0;
                    v24_0 = 0;
                }
                if (v0_139.exists()) {
                    if (v0_139.isFile()) {
                        int v12_6 = new java.io.FileInputStream(v0_139);
                        try {
                            v6_0 = new java.io.BufferedInputStream(v12_6);
                            try {
                                String v14_3 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p40);
                                int v15_1 = (com.yunke.whats4b.mydbcall.AudioInterceptTools.getDigNumber(v5_8) + 1);
                                int v13_1 = 0;
                                long v22 = 0;
                            } catch (String v0_0) {
                                v4_0 = p39;
                                v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                                v24_0 = v12_6;
                                v5_0 = 0;
                                v11_0 = " caught exception -> ";
                            } catch (String v0_84) {
                                v4_0 = p39;
                                v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                                v24_0 = v12_6;
                                v5_0 = 0;
                                v11_0 = " caught exception -> ";
                            }
                            while (v13_1 < v5_8) {
                                v24_0 = v12_6;
                                int v12_0 = (v13_1 + 1);
                                try {
                                    Throwable v2_3 = com.yunke.whats4b.mydbcall.AudioInterceptTools.getDigtalStr(v12_0, v15_1);
                                    int v25 = v12_0;
                                    int v12_3 = new StringBuilder().append(v14_3).append("_").append(v5_8).append(".tmpz").append(v2_3).toString();
                                    try {
                                        String v26 = v5_8;
                                        try {
                                            Exception v5_3 = new java.io.FileOutputStream(new java.io.File(v12_3));
                                            String v27 = v14_3;
                                            try {
                                                String v14_1 = new java.io.BufferedOutputStream(v5_3);
                                                int v28 = v15_1;
                                                try {
                                                    long v16_0;
                                                    long v33;
                                                    long v31_0;
                                                    Exception v10_2;
                                                    int v15_0 = new byte[10485760];
                                                    long v29_0 = (v10_0 - v22);
                                                    try {
                                                        if (v29_0 >= 94371840) {
                                                            v31_0 = v10_0;
                                                            try {
                                                                v33 = (94371840 / ((long) 10485760));
                                                                v16_0 = 0;
                                                            } catch (String v0_24) {
                                                                Exception v35_1 = v8_3;
                                                                long v16 = 0;
                                                                try {
                                                                    v11_0 = v18;
                                                                    try {
                                                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: split No.").append(v13_1).append(v11_0).toString(), v0_24);
                                                                    } catch (String v0_30) {
                                                                        Exception v8_0 = v0_30;
                                                                        if (v14_1 != null) {
                                                                            try {
                                                                                v14_1.close();
                                                                            } catch (String v0_49) {
                                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip buffer caught exception -> ").toString(), v0_49);
                                                                            }
                                                                        }
                                                                        if (v5_3 != null) {
                                                                            try {
                                                                                v5_3.close();
                                                                            } catch (String v0_56) {
                                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip caught exception -> ").toString(), v0_56);
                                                                            }
                                                                        }
                                                                        v1.renameSplitCompressInterceptTmpFile(v12_3, v2_3);
                                                                        throw v8_0;
                                                                    }
                                                                    if (v14_1 != null) {
                                                                        try {
                                                                            v14_1.close();
                                                                        } catch (String v0_63) {
                                                                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip buffer caught exception -> ").toString(), v0_63);
                                                                        }
                                                                    }
                                                                    if (v5_3 != null) {
                                                                        try {
                                                                            v5_3.close();
                                                                        } catch (String v0_71) {
                                                                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip caught exception -> ").toString(), v0_71);
                                                                        }
                                                                    }
                                                                    v1 = v1.renameSplitCompressInterceptTmpFile(v12_3, v2_3);
                                                                    v18 = v11_0;
                                                                    v12_6 = v24_0;
                                                                    v13_1 = v25;
                                                                    v5_8 = v26;
                                                                    v14_3 = v27;
                                                                    v15_1 = v28;
                                                                    v10_0 = v31_0;
                                                                    v8_3 = v35_1;
                                                                } catch (String v0_30) {
                                                                    v11_0 = v18;
                                                                }
                                                            }
                                                            if ((94371840 % ((long) 10485760)) <= 0) {
                                                                v10_2 = 0;
                                                            } else {
                                                                try {
                                                                    v10_2 = ((int) (94371840 % ((long) 10485760)));
                                                                } catch (String v0_24) {
                                                                    v35_1 = v8_3;
                                                                }
                                                            }
                                                            v22 += 94371840;
                                                        } else {
                                                            v31_0 = v10_0;
                                                            try {
                                                                v33 = (v29_0 / ((long) 10485760));
                                                            } catch (String v0_24) {
                                                                v35_1 = v8_3;
                                                                v16 = 0;
                                                            }
                                                            if ((v29_0 % ((long) 10485760)) <= 0) {
                                                                v10_2 = 0;
                                                            } else {
                                                                v10_2 = ((int) (v29_0 % ((long) 10485760)));
                                                            }
                                                            v22 = v31_0;
                                                            v16_0 = 0;
                                                        }
                                                        long v29_3 = v16_0;
                                                        try {
                                                            while (v29_3 < v33) {
                                                                v35_1 = v8_3;
                                                                try {
                                                                    Exception v8_2 = v6_0.read(v15_0, 0, 10485760);
                                                                } catch (String v0_24) {
                                                                }
                                                                if (v8_2 > null) {
                                                                    v14_1.write(v15_0, 0, v8_2);
                                                                }
                                                                v29_3++;
                                                                v8_3 = v35_1;
                                                            }
                                                        } catch (String v0_29) {
                                                            v8_0 = v0_29;
                                                            v11_0 = v18;
                                                        }
                                                        v35_1 = v8_3;
                                                        if (v10_2 > null) {
                                                            try {
                                                                String v0_32 = v6_0.read(v15_0, 0, v10_2);
                                                            } catch (String v0_24) {
                                                            }
                                                            if (v0_32 > null) {
                                                                v14_1.write(v15_0, 0, v0_32);
                                                            }
                                                        }
                                                        try {
                                                            v14_1.close();
                                                            try {
                                                                v5_3.close();
                                                            } catch (String v0_40) {
                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip caught exception -> ").toString(), v0_40);
                                                            }
                                                            v1 = v1.renameSplitCompressInterceptTmpFile(v12_3, v2_3);
                                                            v11_0 = v18;
                                                        } catch (String v0_33) {
                                                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close No.").append(v13_1).append(" split zip buffer caught exception -> ").toString(), v0_33);
                                                        } catch (String v0_47) {
                                                            v4_0 = p39;
                                                            v2_4 = v0_47;
                                                            v11_0 = v18;
                                                            v5_0 = " buffer caught exception -> ";
                                                            v3_0 = v35_1;
                                                        } catch (String v0_0) {
                                                            v4_0 = p39;
                                                            v11_0 = v18;
                                                            v5_0 = " buffer caught exception -> ";
                                                            v3_0 = v35_1;
                                                        }
                                                    } catch (String v0_30) {
                                                        v35_1 = v8_3;
                                                    }
                                                } catch (String v0_24) {
                                                    v35_1 = v8_3;
                                                    v31_0 = v10_0;
                                                } catch (String v0_29) {
                                                    v35_1 = v8_3;
                                                }
                                            } catch (String v0_24) {
                                                v35_1 = v8_3;
                                                v31_0 = v10_0;
                                                v28 = v15_1;
                                                v16 = 0;
                                                v14_1 = 0;
                                            } catch (String v0_27) {
                                                v35_1 = v8_3;
                                                v8_0 = v0_27;
                                                v11_0 = v18;
                                                v14_1 = 0;
                                            }
                                        } catch (String v0_24) {
                                            v35_1 = v8_3;
                                            v31_0 = v10_0;
                                            v27 = v14_3;
                                            v28 = v15_1;
                                            v16 = 0;
                                            v5_3 = 0;
                                        }
                                    } catch (String v0_24) {
                                        v26 = v5_8;
                                    } catch (String v0_25) {
                                        v35_1 = v8_3;
                                        v8_0 = v0_25;
                                        v11_0 = v18;
                                        v5_3 = 0;
                                    } catch (String v0_79) {
                                        v4_0 = p39;
                                        v2_4 = v0_79;
                                    } catch (String v0_0) {
                                        v4_0 = p39;
                                    }
                                } catch (String v0_0) {
                                    v11_0 = v18;
                                    v4_0 = p39;
                                    v3_0 = v8_3;
                                    v5_0 = " buffer caught exception -> ";
                                } catch (String v0_20) {
                                    v11_0 = v18;
                                    v4_0 = p39;
                                    v2_4 = v0_20;
                                    v3_0 = v8_3;
                                    v5_0 = " buffer caught exception -> ";
                                }
                            }
                            Exception v35_0 = v8_3;
                            int v24_1 = v12_6;
                            v11_0 = v18;
                            try {
                                v6_0.close();
                                v4_0 = p39;
                                v3_0 = v35_0;
                                try {
                                    v24_1.close();
                                } catch (String v0_9) {
                                    v2_2 = v0_9;
                                    v0_11 = new StringBuilder();
                                }
                            } catch (String v0_1) {
                                v3_0 = v35_0;
                                v4_0 = p39;
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(p39).append(" buffer caught exception -> ").toString(), v0_1);
                            }
                        } catch (String v0_0) {
                            v4_0 = p39;
                            v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                            v24_0 = v12_6;
                            v5_0 = " buffer caught exception -> ";
                            v11_0 = " caught exception -> ";
                            v6_0 = 0;
                        } catch (String v0_140) {
                            v4_0 = p39;
                            v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                            v24_0 = v12_6;
                            v5_0 = " buffer caught exception -> ";
                            v11_0 = " caught exception -> ";
                            v2_4 = v0_140;
                            v6_0 = 0;
                        }
                    } else {
                    }
                }
                v4_0 = p39;
                v3_0 = "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: close ";
                v5_0 = " buffer caught exception -> ";
                v11_0 = " caught exception -> ";
                try {
                    com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: invalid org compressed file.");
                    return;
                } catch (String v0_0) {
                } catch (String v0_81) {
                }
            } else {
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: the file ").append(p39).append(" need not be splitted with size ").append(v10_0).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallCompressEngine.splitCompressInterceptFiles: the size of ").append(p39).append(" is invalid.").toString());
            return;
        }
    }

    public void doRun()
    {
        boolean v1_2;
        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.doRun: start.");
        boolean v1_7 = this.hasNextMyDBCallRes();
        String v4 = v1_7.getString("uploadFilePathName", "");
        boolean v1_1 = v1_7.getBoolean("hasUploadFileOnWorking", 0);
        if ((!android.text.TextUtils.isEmpty(v4)) || (v1_1)) {
            do {
                v1_2 = 1;
                if (!v1_2) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.doRun: end.");
                    return;
                } else {
                    if (!android.text.TextUtils.isEmpty(v4)) {
                        this.doNextMyDBCallRes(v4);
                    }
                    boolean v1_5 = this.hasNextMyDBCallRes();
                    v4 = v1_5.getString("uploadFilePathName", "");
                    boolean v1_6 = v1_5.getBoolean("hasUploadFileOnWorking", 0);
                }
            } while((android.text.TextUtils.isEmpty(v4)) && (!v1_6));
        }
        v1_2 = 0;
    }

    protected String getCallerLogTAG()
    {
        return "MyDBCall";
    }

    protected int getCallerLogType()
    {
        return 1;
    }

    public void start()
    {
        if (!this.isCreated()) {
            if (!this.isStarted()) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBCallCompressEngine.start: invalid status. ").append(this.getRunningStatus()).toString());
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.start: has started. ");
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallCompressEngine.start: start.");
            super.start();
        }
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
