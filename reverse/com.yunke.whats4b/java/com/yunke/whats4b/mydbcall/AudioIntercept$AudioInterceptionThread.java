package com.yunke.whats4b.mydbcall;
 class AudioIntercept$AudioInterceptionThread extends java.lang.Thread {
    private static final long COMPRESS_END_SLEEP_TIME = 1500;
    private static final long INTERCEPT_SAVE_FILE_SIZE_THRESHOLD = 104857600;
    private static final int MAX_WAIT_RECORD_AUDIO_DATA_TIMES = 1000;
    private static final int WAIT_RECORD_AUDIO_DATA_TIME = 100;
    private long mEndTime;
    private Object mEndTimeLock;
    private long mInterceptSavedSize;
    private boolean mIsRecordEnd;
    private Object mIsRecordEndLock;
    private long mKey;
    private Object mKeyLock;
    private long mOppositeEndTime;
    private Object mOppositeEndTimeLock;
    private java.util.ArrayList mRecordBuffers;
    private Object mRecordBuffersLock;
    private int mRecordBuffersLockWaitCount;
    private Object mRecordBuffersLockWaitCountLock;
    private int mRunStatus;
    private Object mRunStatusLock;
    private int m_i_interception_type;
    private String m_interception_type;
    final synthetic com.yunke.whats4b.mydbcall.AudioIntercept this$0;

    AudioIntercept$AudioInterceptionThread(com.yunke.whats4b.mydbcall.AudioIntercept p3, int p4, long p5)
    {
        String v3_17;
        this.this$0 = p3;
        this.mRecordBuffers = new java.util.ArrayList();
        this.mRecordBuffersLock = new Object();
        this.mRecordBuffersLockWaitCount = 0;
        this.mRecordBuffersLockWaitCountLock = new Object();
        this.mIsRecordEnd = 0;
        this.mIsRecordEndLock = new Object();
        this.mInterceptSavedSize = 0;
        this.m_i_interception_type = -1;
        this.mRunStatus = 2;
        this.mRunStatusLock = new Object();
        this.mKey = -1;
        this.mKeyLock = new Object();
        this.mEndTime = -1;
        this.mEndTimeLock = new Object();
        this.mOppositeEndTime = -1;
        this.mOppositeEndTimeLock = new Object();
        this.setKey(p5);
        this.initInterceptSavedSize();
        this.m_i_interception_type = p4;
        if ((p4 < null) || (p4 >= com.yunke.whats4b.mydbcall.AudioIntercept.INTERCEPTION_TYPE_NAME.length)) {
            v3_17 = "";
        } else {
            v3_17 = com.yunke.whats4b.mydbcall.AudioIntercept.INTERCEPTION_TYPE_NAME[p4];
        }
        this.m_interception_type = v3_17;
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioInterceptionThread.AudioInterceptionThread: interception_type=").append(p4).append(" ").append(this.m_interception_type).toString());
        return;
    }

    private void addInterceptSavedSize(long p3)
    {
        this.mInterceptSavedSize = (this.mInterceptSavedSize + p3);
        return;
    }

    private void addRecordBufferLockWaitCount()
    {
        try {
            this.mRecordBuffersLockWaitCount = (this.mRecordBuffersLockWaitCount + 1);
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    private void bufferPCM2MP3(com.yunke.whats4b.mydbcall.AudioInterceptBuffer p7)
    {
        int v0_0 = p7.getAudioData();
        String v1_0 = p7.getSize();
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.bufferPCM2MP3: size=").append(v0_0.length).append(" len=").append(v1_0).toString());
        if ((v0_0 != 0) && (v0_0.length != 0)) {
            if ((v1_0 <= null) || (v1_0 > v0_0.length)) {
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.bufferPCM2MP3: invalid buffer len. ").append(v1_0).toString());
                v1_0 = v0_0.length;
            }
            String v1_3 = com.yunke.whats4b.util.OtherUtils.bufferByte2ShortLittle(v0_0, v1_0);
            if ((v1_3 != null) && (v1_3.length != 0)) {
                int v0_1 = v0_0.length;
                byte[] v2_11 = new byte[v0_1];
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.bufferPCM2MP3: mp3 out buffer=").append(v0_1).append(" mp3 in buffer size=").append(v1_3.length).toString());
                com.yunke.whats4b.util.OtherUtils.clearByteBuffer(v2_11);
                int v0_7 = com.clam314.lamemp3library.SimpleLame.encode(v1_3, v1_3, v1_3.length, v2_11);
                if (v0_7 <= 0) {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.bufferPCM2MP3: got mp3 buffer has invalid size. ").append(v0_7).toString());
                } else {
                    p7.setAudioData(v2_11, v0_7);
                }
                return;
            } else {
                com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioIntercept.bufferPCM2MP3: invalid mp3 in buffer.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioIntercept.bufferPCM2MP3: invalid buffer.");
            return;
        }
    }

    private String checkInterceptionSavedFileSize(String p8)
    {
        if (com.yunke.whats4b.mydbcall.AudioIntercept.access$200(this.this$0)) {
            if (this.getInterceptSavedSize() >= 104857600) {
                String v8_1 = p8.substring(0, (p8.length() - 4));
                int v3_0 = v8_1.split("_");
                if ((v3_0 != 0) && (v3_0.length != 0)) {
                    String v8_6;
                    String v1_2 = v3_0[(v3_0.length - 1)];
                    int v3_2 = (this.getSplitFileIndex(v1_2) + 1);
                    if (1 != v3_2) {
                        v8_6 = new StringBuilder().append(v8_1.substring(0, (v8_1.length() - v1_2.length()))).append(v3_2).append(".pcm").toString();
                    } else {
                        v8_6 = new StringBuilder().append(v8_1).append("_").append(v3_2).append(".pcm").toString();
                    }
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.checkInterceptionSavedFileSize: next file name -> ").append(v8_6).toString());
                    return v8_6;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.checkInterceptionSavedFileSize: split ").append(v8_1).append(" failed.").toString());
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private boolean compressInterceptFiles(String p8, String p9)
    {
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: compressPath=").append(p8).append(" compressedFileName=").append(p9).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
        int v4_0 = 0;
        try {
            java.io.File v5_1 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(new java.io.File(p9)));
            try {
                int v2_17 = new java.io.BufferedOutputStream(v5_1);
                try {
                    int v4_2 = new java.io.File(p8);
                    this.gzipFile(v4_2, v5_1, v4_2.getName(), v2_17);
                    try {
                        v2_17.close();
                        try {
                            v5_1.close();
                        } catch (Exception v9_4) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_4);
                        }
                        return 1;
                    } catch (Exception v9_3) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output buffered stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_3);
                    }
                } catch (Throwable v8_2) {
                    v4_0 = v5_1;
                    try {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: compress ").append(p9).append(" caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v8_2);
                    } catch (Throwable v8_1) {
                        v5_1 = v4_0;
                        v4_0 = v2_17;
                        if (v4_0 != 0) {
                            try {
                                v4_0.close();
                            } catch (Exception v9_9) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output buffered stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_9);
                            }
                        }
                        if (v5_1 != null) {
                            try {
                                v5_1.close();
                            } catch (Exception v9_10) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_10);
                            }
                        }
                        throw v8_1;
                    }
                    if (v2_17 != 0) {
                        try {
                            v2_17.close();
                        } catch (Exception v9_1) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output buffered stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_1);
                        }
                    }
                    if (v4_0 != 0) {
                        try {
                            v4_0.close();
                        } catch (Exception v9_2) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressInterceptFiles: close zip output stream caught exception -> mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_2);
                        }
                    }
                    return 0;
                } catch (Throwable v8_1) {
                }
            } catch (Throwable v8_2) {
                v2_17 = 0;
            } catch (Throwable v8_1) {
            }
        } catch (Throwable v8_2) {
            v2_17 = 0;
        } catch (Throwable v8_1) {
            v5_1 = 0;
        }
    }

    private boolean compressInterceptFiles(String[] p17, String p18)
    {
        void v1 = this;
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compressedFileName=").append(p18).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
        if ((p17 != null) && (p17.length != 0)) {
            java.io.File v9_2 = new java.io.File(p18);
            try {
                if (v9_2.exists()) {
                    String v11_3 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(v9_2));
                    try {
                        String v12_4 = com.yunke.whats4b.util.YunkeUtil.getMyDBCallRecordFormatType(this.this$0.mContext);
                        int v13 = p17.length;
                        int v14 = 0;
                    } catch (int v0_2) {
                        String v10_18 = v11_3;
                        try {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles: compress ").append(p18).append(" caught exception ->  mInterceptType=").append(v1.this$0.mInterceptType).toString(), v0_2);
                        } catch (int v0_3) {
                            String v2_0 = v0_3;
                        }
                        if (v10_18 != null) {
                            try {
                                v10_18.close();
                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compressed result file ").append(v9_2.getAbsolutePath()).append(" size=").append(v9_2.length()).append(" mInterceptType=").append(v1.this$0.mInterceptType).toString());
                            } catch (int v0_23) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles: close zip output stream caught exception ->  mInterceptType=").append(v1.this$0.mInterceptType).toString(), v0_23);
                            }
                        }
                        return 0;
                    } catch (int v0_1) {
                        v2_0 = v0_1;
                        v10_18 = v11_3;
                    }
                    while (v14 < v13) {
                        int v15_10 = p17[v14];
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compressPath=").append(v15_10).append(" mInterceptType=").append(v1.this$0.mInterceptType).toString());
                        if ((v15_10 != 0) && (v15_10.length() > 0)) {
                            java.io.File v6_7 = new java.io.File(v15_10);
                            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compress source file ").append(v6_7.getAbsolutePath()).append(" compressFormat=").append(v12_4).append(" mInterceptType=").append(v1.this$0.mInterceptType).toString());
                            if (!v12_4.equals("myd_call_record_format_type_amr")) {
                                if (!v12_4.equals("myd_call_record_format_type_mp3")) {
                                    v1 = v1.gzipFile(v6_7, v11_3, v6_7.getName(), 0);
                                } else {
                                    this = this.initGzipMP3File();
                                    v1 = v1.gzipMP3File(v6_7, v11_3, v6_7.getName(), 0);
                                }
                            } else {
                                v1 = v1.gzipAMRFile(v6_7, v11_3, v6_7.getName(), 0);
                            }
                        }
                        v14++;
                    }
                    try {
                        v11_3.close();
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compressed result file ").append(v9_2.getAbsolutePath()).append(" size=").append(v9_2.length()).append(" mInterceptType=").append(v1.this$0.mInterceptType).toString());
                    } catch (int v0_40) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles: close zip output stream caught exception ->  mInterceptType=").append(v1.this$0.mInterceptType).toString(), v0_40);
                    }
                    return 1;
                } else {
                    try {
                        v9_2.createNewFile();
                    } catch (int v0_2) {
                        v10_18 = 0;
                    } catch (int v0_29) {
                        v2_0 = v0_29;
                        v10_18 = 0;
                    }
                }
            } catch (int v0_2) {
                v10_18 = 0;
            } catch (int v0_30) {
                v2_0 = v0_30;
                v10_18 = 0;
            }
            if (v10_18 != null) {
                try {
                    v10_18.close();
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  compressed result file ").append(v9_2.getAbsolutePath()).append(" size=").append(v9_2.length()).append(" mInterceptType=").append(v1.this$0.mInterceptType).toString());
                } catch (int v0_13) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles: close zip output stream caught exception ->  mInterceptType=").append(v1.this$0.mInterceptType).toString(), v0_13);
                }
            }
            throw v2_0;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.compressInterceptFiles:  invalid source. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return 0;
        }
    }

    private void compressOwnAndOpposite(String p6, String p7, String p8)
    {
        if ((p7 == null) || (p7.length() == 0)) {
            p7 = this.this$0.getInterceptionPath("mydbcall/");
        }
        if ((p7 != null) && (p7.length() != 0)) {
            String[] v7_11 = new StringBuilder().append(p7).append(this.getKey()).append("/").append("audio_track_stop_notify").toString();
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressOwnAndOpposite:  ").append(v7_11).toString());
            String[] v7_13 = this.waitForTrackStopNotify(v7_11, System.currentTimeMillis());
            if (v7_13 != null) {
                if (v7_13.length() != 0) {
                    String[] v1_13 = new String[2];
                    v1_13[0] = p6;
                    v1_13[1] = v7_13;
                    String[] v7_14 = this.getAudioInterceptCompressedFileName(p8);
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressOwnAndOpposite:  ").append(v1_13[0]).append(",").append(v1_13[1]).append(String v2_2).append(v7_14[0]).append(",").append(v7_14[1]).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    this.compressAllRecord(v1_13, v7_14);
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressOwnAndOpposite: invalid opposite record file path. mInterceptType=").append(this.this$0.mInterceptType).toString());
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.compressOwnAndOpposite: the audio track is not stopped. mInterceptType=").append(this.this$0.mInterceptType).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBInterceptionThread.compressOwnAndOpposite: invalid root path. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return;
        }
    }

    private String createInterceptTmpPath(String p3, boolean p4)
    {
        int v3_2 = new StringBuilder().append(p3).append(com.yunke.whats4b.mydbcall.AudioIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH[this.m_i_interception_type]).append("/").toString();
        int v0_3 = new java.io.File(v3_2);
        if (!v0_3.exists()) {
            if (!v0_3.mkdirs()) {
                v3_2 = 0;
            }
            return v3_2;
        } else {
            if (p4 != null) {
                this.this$0.deleteFile(v3_2, 0);
            }
            return v3_2;
        }
    }

    private void decreaseRecordBufferLockWaitCount()
    {
        try {
            String v1_0 = this.mRecordBuffersLockWaitCount;
        } catch (String v1_2) {
            throw v1_2;
        }
        if (v1_0 <= null) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.decreaseRecordBufferLockWaitCount: too few reocrd buffer lock wait count.").toString());
        } else {
            this.mRecordBuffersLockWaitCount = (v1_0 - 1);
        }
        return;
    }

    private void doEndNotify(String p3)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.doEndNotify: rootPath=").append(p3).append(this.getKey()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
        android.content.Intent v3_6 = new android.content.Intent("mydb.call.record.end");
        v3_6.setPackage("com.android.mydb");
        this.this$0.mContext.sendBroadcast(v3_6);
        return;
    }

    private String finishRenameInterceptSavedFile(String p5, long p6)
    {
        String[] v0_3 = p5.substring(0, (p5.length() - 10)).split("_");
        StringBuffer v3_0 = new StringBuffer();
        v3_0.append(v0_3[0]);
        v3_0.append("_");
        v3_0.append(p6);
        String v6_1 = v0_3.length;
        String v7_0 = 1;
        while (v7_0 < v6_1) {
            v3_0.append("_");
            v3_0.append(v0_3[v7_0]);
            v7_0++;
        }
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.finishRenameInterceptSavedFile: org name=").append(p5).append(" new file name=").append(v3_0.toString()).toString());
        com.yunke.whats4b.util.FileUtil.renameFile(p5, v3_0.toString());
        return v3_0.toString();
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
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipMP3File: caught exception -> ", v4_1);
            }
            return v1;
        }
        return 0;
    }

    private void flushAndRelease(java.io.RandomAccessFile p4, java.nio.channels.FileChannel p5)
    {
        byte[] v5_1 = new byte[640];
        com.yunke.whats4b.util.OtherUtils.clearByteBuffer(v5_1);
        long v4_1 = this.saveInterceptAudioData(new com.yunke.whats4b.mydbcall.AudioInterceptBuffer(0, com.clam314.lamemp3library.SimpleLame.flush(v5_1), v5_1), p4);
        if (v4_1 > 0) {
            this.addInterceptSavedSize(v4_1);
        }
        return;
    }

    private String[] getAudioInterceptCompressedFileName(String p12)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.getAudioInterceptCompressedFileName: owner_file_name=").append(p12).toString());
        String v12_1 = p12.split("/");
        if (v12_1 != null) {
            String v12_13 = v12_1[(v12_1.length - 1)];
            String v5_0 = v12_13.split("_");
            if ((v5_0 != null) && (v5_0.length >= 3)) {
                String[] v0_5 = new String[2];
                v0_5[0] = this.this$0.getInterceptionPath("mydbcallres/");
                v0_5[1] = this.this$0.getInterceptionPath("mydbcallbackupres/");
                String v6_6 = (v5_0.length - 1);
                int v8_0 = 0;
                while (v8_0 < v6_6) {
                    v0_5[0] = new StringBuilder().append(v0_5[0]).append(v5_0[v8_0]).toString();
                    v0_5[1] = new StringBuilder().append(v0_5[1]).append(v5_0[v8_0]).toString();
                    if (v8_0 < (v6_6 - 1)) {
                        v0_5[0] = new StringBuilder().append(v0_5[0]).append("_").toString();
                        v0_5[1] = new StringBuilder().append(v0_5[1]).append("_").toString();
                    }
                    v8_0++;
                }
                v0_5[0] = new StringBuilder().append(v0_5[0]).append(".tmpzip").toString();
                v0_5[1] = new StringBuilder().append(v0_5[1]).append(".tmpzip").toString();
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.getAudioInterceptCompressedFileName: res=").append(v0_5[0]).append(",").append(v0_5[1]).append(" owner record file=").append(v12_13).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                return v0_5;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.getAudioInterceptCompressedFileName: invalid splits. ").append(v5_0).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.getAudioInterceptCompressedFileName: invalid splits 1. ").append(v12_1).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
            return 0;
        }
    }

    private long getEndTime()
    {
        try {
            return this.mEndTime;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private long getInterceptSavedSize()
    {
        return this.mInterceptSavedSize;
    }

    private long getKey()
    {
        try {
            return this.mKey;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private String getOppositeRecordResPathName(String p9)
    {
        int v2_12 = new java.io.File(p9);
        int v3_0 = 0;
        if (v2_12.exists()) {
            try {
                Exception v9_1 = new java.io.RandomAccessFile(v2_12, "rw");
                try {
                    v9_1.readLong();
                    int v2_10 = v9_1.readInt();
                    int v4_0 = new byte[v2_10];
                } catch (int v2_5) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v2_5);
                    if (v9_1 != null) {
                        try {
                            v9_1.close();
                        } catch (Exception v9_2) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: close file caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_2);
                        }
                    }
                    return 0;
                }
                if (v2_10 == v9_1.read(v4_0)) {
                    String v5_2 = new String(v4_0);
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: opposite path=").append(v5_2).append(" len=").append(v2_10).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    try {
                        v9_1.close();
                    } catch (Exception v9_4) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: close file caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_4);
                    }
                    return v5_2;
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: read bytes failed.  len=").append(v2_10).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    try {
                        v9_1.close();
                    } catch (Exception v9_3) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: close file caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_3);
                    }
                    return 0;
                }
            } catch (int v2_5) {
                v9_1 = 0;
            } catch (int v2_2) {
                if (v3_0 != 0) {
                    try {
                        v3_0.close();
                    } catch (Exception v9_7) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.getOppositeRecordResPathName: close file caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v9_7);
                    }
                }
                throw v2_2;
            } catch (int v2_2) {
                v3_0 = v9_1;
            }
        } else {
            return 0;
        }
    }

    private long getOppositeSideEndTime()
    {
        try {
            return this.mOppositeEndTime;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    private int getSplitFileIndex(String p4)
    {
        try {
            int v4_5 = new Integer(p4).intValue();
            return v4_5;
        } catch (Exception v0_2) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.getSplitFileIndex: get integer value of ").append(v4_5).append(" caught exception: ").toString(), v0_2);
            return 0;
        }
    }

    private void gzipAMRFile(java.io.File p9, java.util.zip.ZipOutputStream p10, String p11, java.io.BufferedOutputStream p12)
    {
        if (p10 != null) {
            int v5 = 0;
            if (!p9.isDirectory()) {
                if (!p9.isFile()) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: invalid source");
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipAMRFile: found file ").append(p9.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    String v3_1 = 0;
                    try {
                        if (!this.isPCMFile(p11)) {
                            p10.putNextEntry(new java.util.zip.ZipEntry(p11));
                            String v11_7 = new java.io.FileInputStream(p9);
                            try {
                                String v4_11 = new com.yunke.whats4b.mydbcall.AmrInputStream(v11_7);
                                v3_1 = 35;
                                try {
                                    p10.write(35);
                                    p10.write(33);
                                    p10.write(65);
                                    p10.write(77);
                                    p10.write(82);
                                    p10.write(10);
                                    String v3_22 = new byte[1024];
                                    int v6_0 = 0;
                                } catch (Exception v9_1) {
                                    v3_1 = v4_11;
                                }
                                while(true) {
                                    int v7 = v4_11.read(v3_22);
                                    if (v7 <= 0) {
                                        break;
                                    }
                                    if (p12 == null) {
                                        p10.write(v3_22, 0, v7);
                                    } else {
                                        p12.write(v3_22, 0, v7);
                                    }
                                    v6_0 += v7;
                                }
                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipAMRFile: read_total_len=").append(v6_0).append(" ").append(p9.getAbsolutePath()).toString());
                                p10.closeEntry();
                                try {
                                    v4_11.close();
                                    try {
                                        v11_7.close();
                                    } catch (Exception v9_9) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: close input source stream caught exception -> ", v9_9);
                                    }
                                    return;
                                } catch (Exception v9_8) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: close amr input stream caught exception -> ", v9_8);
                                }
                            } catch (Exception v9_1) {
                            }
                        } else {
                            p11 = new StringBuilder().append(com.yunke.whats4b.util.FileUtil.parseFileName(p11)).append(".amr").toString();
                        }
                    } catch (Exception v9_1) {
                        v11_7 = 0;
                    }
                    if (v3_1 != null) {
                        try {
                            v3_1.close();
                        } catch (Exception v10_1) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: close amr input stream caught exception -> ", v10_1);
                        }
                    }
                    if (v11_7 != null) {
                        try {
                            v11_7.close();
                        } catch (Exception v10_2) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: close input source stream caught exception -> ", v10_2);
                        }
                    }
                    throw v9_1;
                }
            } else {
                int v0_8;
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipAMRFile: found directory ").append(p9.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                Exception v9_3 = p9.listFiles();
                if (v9_3 == null) {
                    v0_8 = 0;
                } else {
                    v0_8 = v9_3.length;
                }
                if ((p11 != null) && (!p11.endsWith("/"))) {
                    p11 = new StringBuilder().append(p11).append("/").toString();
                }
                p10.putNextEntry(new java.util.zip.ZipEntry(p11));
                p10.closeEntry();
                while (v5 < v0_8) {
                    this.gzipAMRFile(v9_3[v5], p10, new StringBuilder().append(p11).append("/").append(v9_3[v5].getName()).toString(), p12);
                    v5++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.gzipAMRFile: invalid out");
            return;
        }
    }

    private void gzipFile(java.io.File p17, java.util.zip.ZipOutputStream p18, String p19, java.io.BufferedOutputStream p20)
    {
        void v1 = this;
        Exception v2_5 = p19;
        if (p18 != null) {
            int v9_0 = 0;
            if (!p17.isDirectory()) {
                if (!p17.isFile()) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: invalid source mInterceptType=").append(this.this$0.mInterceptType).toString());
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: found file ").append(p17.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    int v7_0 = 0;
                    try {
                        p18.putNextEntry(new java.util.zip.ZipEntry(p19));
                        Exception v2_12 = new java.io.FileInputStream(p17);
                        try {
                            java.io.BufferedInputStream v11_1 = new java.io.BufferedInputStream(v2_12);
                            v7_0 = 1024;
                            try {
                                byte[] v12 = new byte[1024];
                                long v13 = 0;
                            } catch (String v0_9) {
                                int v3_2 = v0_9;
                                v7_0 = v11_1;
                                if (v7_0 != 0) {
                                    try {
                                        v7_0.close();
                                    } catch (String v0_10) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: close bufferd input stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_10);
                                    }
                                }
                                if (v2_12 != null) {
                                    try {
                                        v2_12.close();
                                    } catch (String v0_16) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: close input source stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_16);
                                    }
                                }
                                throw v3_2;
                            }
                            while(true) {
                                int v15 = v11_1.read(v12, v9_0, 1024);
                                if (v15 <= 0) {
                                    break;
                                }
                                if (p20 == null) {
                                    p18.write(v12, v9_0, v15);
                                } else {
                                    p20.write(v12, v9_0, v15);
                                }
                                v13 += ((long) v15);
                                v9_0 = 0;
                            }
                            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: source=").append(p17.getAbsolutePath()).append(" read total size=").append(v13).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                            p18.closeEntry();
                            try {
                                v11_1.close();
                                try {
                                    v2_12.close();
                                } catch (String v0_3) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: close input source stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_3);
                                }
                            } catch (String v0_34) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: close bufferd input stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_34);
                            }
                        } catch (String v0_33) {
                            v3_2 = v0_33;
                        }
                    } catch (String v0_32) {
                        v3_2 = v0_32;
                        v2_12 = 0;
                    }
                }
            } else {
                int v5_6;
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: found directory ").append(p17.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                int v4_9 = p17.listFiles();
                if (v4_9 == 0) {
                    v5_6 = 0;
                } else {
                    v5_6 = v4_9.length;
                }
                if ((p19 != null) && (!p19.endsWith("/"))) {
                    v2_5 = new StringBuilder().append(p19).append("/").toString();
                }
                p18.putNextEntry(new java.util.zip.ZipEntry(v2_5));
                p18.closeEntry();
                while (v9_0 < v5_6) {
                    v1 = v1.gzipFile(v4_9[v9_0], p18, new StringBuilder().append(v2_5).append(v4_9[v9_0].getName()).toString(), p20);
                    v9_0++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipFile: invalid out mInterceptType=").append(this.this$0.mInterceptType).toString());
            return;
        }
    }

    private void gzipMP3File(java.io.File p17, java.util.zip.ZipOutputStream p18, String p19, java.io.BufferedOutputStream p20)
    {
        void v1 = this;
        Exception v2_3 = p19;
        if (p18 != null) {
            long v9_0 = 0;
            if (!p17.isDirectory()) {
                if (!p17.isFile()) {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: invalid source mInterceptType=").append(this.this$0.mInterceptType).toString());
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: found file ").append(p17.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    int v7_11 = 0;
                    try {
                        p18.putNextEntry(new java.util.zip.ZipEntry(p19));
                        Exception v2_12 = new java.io.FileInputStream(p17);
                        try {
                            java.io.BufferedInputStream v11_1 = new java.io.BufferedInputStream(v2_12);
                            v7_11 = 640;
                            try {
                                byte[] v12 = new byte[640];
                                byte[] v13 = new byte[640];
                                long v14_0 = 0;
                            } catch (String v0_14) {
                                int v3_3 = v0_14;
                                v7_11 = v11_1;
                                if (v7_11 != 0) {
                                    try {
                                        v7_11.close();
                                    } catch (String v0_16) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: close bufferd input stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_16);
                                    }
                                }
                                if (v2_12 != null) {
                                    try {
                                        v2_12.close();
                                    } catch (String v0_22) {
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: close input source stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_22);
                                    }
                                }
                                throw v3_3;
                            }
                            while(true) {
                                short[] v10_8 = v11_1.read(v12, v9_0, v7_11);
                                if (v10_8 <= null) {
                                    break;
                                }
                                short[] v10_0 = com.yunke.whats4b.util.OtherUtils.bufferByte2ShortLittle(v12, v10_8);
                                if (v10_0 == null) {
                                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: invalid mp3 in buffer. source=").append(p17.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                                } else {
                                    if (v10_0.length != 0) {
                                        com.yunke.whats4b.util.OtherUtils.clearByteBuffer(v13);
                                        int v7_2 = com.clam314.lamemp3library.SimpleLame.encode(v10_0, v10_0, v10_0.length, v13);
                                        if (v7_2 > 0) {
                                            if (p20 == null) {
                                                p18.write(v13, v9_0, v7_2);
                                            } else {
                                                p20.write(v13, v9_0, v7_2);
                                            }
                                            v14_0 += ((long) v7_2);
                                        }
                                    } else {
                                    }
                                }
                                v7_11 = 640;
                                v9_0 = 0;
                            }
                            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: source=").append(p17.getAbsolutePath()).append(" read total size=").append((v14_0 + ((long) this.flushAndRelease(p18, p20)))).append(" source size=").append(p17.length()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                            p18.closeEntry();
                            try {
                                v11_1.close();
                                try {
                                    v2_12.close();
                                } catch (String v0_7) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: close input source stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_7);
                                }
                            } catch (String v0_1) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: close bufferd input stream caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_1);
                            }
                        } catch (String v0_37) {
                            v3_3 = v0_37;
                        }
                    } catch (String v0_36) {
                        v3_3 = v0_36;
                        v2_12 = 0;
                    }
                }
            } else {
                int v5_8;
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: found directory ").append(p17.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                int v4_9 = p17.listFiles();
                if (v4_9 == 0) {
                    v5_8 = 0;
                } else {
                    v5_8 = v4_9.length;
                }
                if ((p19 != null) && (!p19.endsWith("/"))) {
                    v2_3 = new StringBuilder().append(p19).append("/").toString();
                }
                p18.putNextEntry(new java.util.zip.ZipEntry(v2_3));
                p18.closeEntry();
                while (v9_0 < v5_8) {
                    v1 = v1.gzipMP3File(v4_9[v9_0], p18, new StringBuilder().append(v2_3).append(v4_9[v9_0].getName()).toString(), p20);
                    v9_0++;
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.gzipMP3File: invalid out mInterceptType=").append(this.this$0.mInterceptType).toString());
            return;
        }
    }

    private void handleRecordInterceptEnd(String p3, String p4, String p5, String p6)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.handleRecordInterceptEnd: recordTmpPath=").append(p3).append(" rootPath=").append(p4).append(" pcm file name=").append(p5).append(" tmpBasePath=").append(p6).toString());
        this.compressOwnAndOpposite(p3, p4, p5);
        this.removeInterceptTmpPath(p6);
        this.doEndNotify(p4);
        return;
    }

    private void handleRecordInterceptEndEngine(String p4, String p5, String p6, String p7)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.handleRecordInterceptEndEngine: workPath=").append(p4).append(" pcm file name=").append(p7).append(" recordTmpPath=").append(p5).toString());
        android.os.Bundle v0_7 = new android.os.Bundle();
        v0_7.putString("mydb.upload.para.workpath", p4);
        String[] v5_1 = this.prepareCompressOwnAndOpposite(p5, p6, p7);
        if ((v5_1 != null) && (v5_1.length != 0)) {
            this.storeAdditionInfo(p4, v5_1);
            this.startCompress(v0_7);
            return;
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioIntercept.handleRecordInterceptEndEngine: failed to get compress tmp res file name.");
            return;
        }
    }

    private boolean hasRecordBufferLockWait()
    {
        try {
            int v1_1;
            if (this.mRecordBuffersLockWaitCount <= 0) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
        } catch (int v1_2) {
            throw v1_2;
        }
        return v1_1;
    }

    private void initGzipMP3File()
    {
        com.clam314.lamemp3library.SimpleLame.init(16000, 1, 16000, 32);
        return;
    }

    private void initInterceptSavedSize()
    {
        this.mInterceptSavedSize = 0;
        return;
    }

    private boolean isInterceptBuffersEmpty()
    {
        try {
            int v1_2;
            if (this.mRecordBuffers.size() != 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
        } catch (int v1_3) {
            throw v1_3;
        }
        return v1_2;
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

    private void notifyAudioTrackStop(String p8, String p9)
    {
        if ((p9 == null) || (p9.length() == 0)) {
            p9 = this.this$0.getInterceptionPath("mydbcall/");
        }
        if ((p9 != null) && (p9.length() != 0)) {
            String v9_15 = new StringBuilder().append(p9).append(this.getKey()).append("/").append("audio_track_stop_notify").toString();
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBInterceptionThread.notifyAudioTrackStop: notify_stop_file ").append(v9_15).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
            Exception v3_17 = new java.io.File(v9_15);
            if (v3_17.exists()) {
                v3_17.delete();
            }
            StringBuilder v4_5 = 0;
            try {
                v3_17.createNewFile();
                int v5_1 = new java.io.RandomAccessFile(v3_17, "rw");
                try {
                    v5_1.writeLong(System.currentTimeMillis());
                    Exception v8_8 = p8.getBytes();
                    v5_1.writeInt(v8_8.length);
                    v5_1.write(v8_8);
                    try {
                        v5_1.close();
                    } catch (Exception v8_1) {
                        Exception v3_1 = new StringBuilder();
                        com.yunke.util.YunkeLog.e("MyDBCall", v3_1.append("sip call intercept: AudioIntercept.createSecondNotify: close notify file ").append(v9_15).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v8_1);
                    }
                    return;
                } catch (Exception v8_7) {
                    v4_5 = v5_1;
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: create notify file ").append(v9_15).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v8_7);
                    if (v4_5 == null) {
                        return;
                    } else {
                        try {
                            v4_5.close();
                        } catch (Exception v8_1) {
                            v3_1 = new StringBuilder();
                        }
                        return;
                    }
                } catch (Exception v8_9) {
                    v4_5 = v5_1;
                    if (v4_5 != null) {
                        try {
                            v4_5.close();
                        } catch (Exception v3_27) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: close notify file ").append(v9_15).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v3_27);
                        }
                    }
                    throw v8_9;
                }
            } catch (Exception v8_7) {
            } catch (Exception v8_9) {
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBInterceptionThread.notifyAudioTrackStop: invalid root path. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return;
        }
    }

    private java.io.RandomAccessFile openInterceptSavedFile(String p6)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: filePathName -> ").append(p6).toString());
        String v0_6 = new java.io.File(p6);
        java.io.RandomAccessFile v3 = 0;
        try {
            if ((v0_6.exists()) || (v0_6.createNewFile())) {
                v3 = new java.io.RandomAccessFile(p6, "rws");
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: create new file ").append(p6).append(" failed.").toString());
                return 0;
            }
        } catch (String v6_4) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: create f caught exception -> ").toString(), v6_4);
        }
        return v3;
    }

    private Object[] openInterceptSavedFileLock(String p11)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFileLock: filePathName -> ").append(p11).toString());
        Exception v0_20 = new Object[3];
        v0_20[0] = 0;
        v0_20[1] = 0;
        v0_20[2] = 0;
        java.io.RandomAccessFile v7_2 = new java.io.File(p11);
        try {
            if ((v7_2.exists()) || (v7_2.createNewFile())) {
                java.io.RandomAccessFile v7_0 = new java.io.RandomAccessFile(p11, "rws");
                try {
                    Exception v11_8 = v7_0.getChannel();
                    java.nio.channels.FileLock v8_0 = 0;
                } catch (Exception v11_1) {
                    Exception v0_5 = 0;
                    v8_0 = 0;
                }
                while (v8_0 == null) {
                    v8_0 = v11_8.tryLock();
                }
                v0_20[0] = v7_0;
                v0_20[1] = v11_8;
                v0_20[2] = v8_0;
                return v0_20;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFileLock: create new file ").append(p11).append(" failed.").toString());
                return 0;
            }
        } catch (Exception v11_1) {
            v0_5 = 0;
            v7_0 = 0;
            v8_0 = 0;
        }
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: create f caught exception -> ").toString(), v11_1);
        if (v8_0 != null) {
            try {
                v8_0.release();
            } catch (Exception v11_5) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: close lock caught exception -> ").toString(), v11_5);
            }
        }
        if (v0_5 != null) {
            try {
                v0_5.close();
            } catch (Exception v11_6) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: close channel caught exception -> ").toString(), v11_6);
            }
        }
        if (v7_0 != null) {
            try {
                v7_0.close();
            } catch (Exception v11_7) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.openInterceptSavedFile: close file caught exception -> ").toString(), v11_7);
            }
        }
        return 0;
    }

    private String[] parseRequestId(String p9)
    {
        String v0_1 = p9.replaceAll(".zip", "");
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.parseRequestId:  compressedFileName=").append(p9).append(" fileName=").append(v0_1).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
        String[] v9_8 = v0_1.split("_");
        if ((v9_8 != null) && (v9_8.length != 0)) {
            String v4_1 = v9_8.length;
            int v5_0 = 0;
            while ((v5_0 < v4_1) && (!v9_8[v5_0].equals("wxid"))) {
                v5_0++;
            }
            if (v5_0 < (v4_1 - 1)) {
                return v9_8[(v5_0 + 1)].split("-");
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.parseRequestId:  cannot find wxid request id. ").append(v0_1).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.parseRequestId:  invalid split result. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return 0;
        }
    }

    private com.yunke.whats4b.mydbcall.AudioInterceptBuffer popTopEleBuffer()
    {
        try {
            com.yunke.whats4b.mydbcall.AudioInterceptBuffer v2_0 = 0;
        } catch (Object v1_9) {
            throw v1_9;
        }
        if (this.mRecordBuffers.size() == 0) {
            try {
                if (!this.getIsRecordEnd()) {
                    this.addRecordBufferLockWaitCount();
                    this.mRecordBuffersLock.wait();
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.popTopEleBuffer: the record has finished. ").toString());
                    return 0;
                }
            } catch (Object v1_3) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.popTopEleBuffer: wait caught exception.  mInterceptType=").append(this.this$0.mInterceptType).toString(), v1_3);
            }
        }
        if (this.mRecordBuffers.size() > 0) {
            v2_0 = ((com.yunke.whats4b.mydbcall.AudioInterceptBuffer) this.mRecordBuffers.remove(0));
        }
        return v2_0;
    }

    private String[] prepareCompressOwnAndOpposite(String p2, String p3, String p4)
    {
        if ((p3 == null) || (p3.length() == 0)) {
            p3 = this.this$0.getInterceptionPath("mydbcall/");
        }
        if ((p3 != null) && (p3.length() != 0)) {
            String[] v3_2 = this.getAudioInterceptCompressedFileName(p4);
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.prepareCompressOwnAndOpposite: ").append(v3_2[0]).append(",").append(v3_2[1]).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
            return v3_2;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept MyDBInterceptionThread.prepareCompressOwnAndOpposite: invalid root path. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return 0;
        }
    }

    private void removeInterceptTmpPath(String p3)
    {
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.removeInterceptTmpPath: tmpPath=").append(p3).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
        this.this$0.deleteFile(p3, 0);
        return;
    }

    private String renameCompressInterceptFiles(String p9, boolean p10)
    {
        String v0_3 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p9).split("_");
        if ((v0_3 != null) && (v0_3.length != 0)) {
            long v5_1 = com.yunke.whats4b.mydbcall.AudioIntercept.access$400(this.this$0, this.parseRequestId(p9));
            if ((v5_1 != 0) && (v5_1.length() != 0)) {
                v0_3[(v0_3.length - 1)] = v5_1;
                StringBuffer v2_3 = new StringBuffer();
                long v5_2 = v0_3.length;
                int v6_0 = 0;
                while (v6_0 < v5_2) {
                    v2_3.append(v0_3[v6_0]);
                    if (v6_0 < (v5_2 - 1)) {
                        v2_3.append("_");
                    }
                    v6_0++;
                }
                v2_3.append(".zip");
                if (p10 != 0) {
                    int v10_6 = new java.io.File(p9);
                    if (v10_6.exists()) {
                        String v9_13 = new java.io.File(v2_3.toString());
                        v10_6.renameTo(v9_13);
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.renameCompressInterceptFiles:  rename compressed intercept file  from -> ").append(v10_6.getAbsolutePath()).append(" to ").append(v9_13.getAbsolutePath()).append(" size=").append(v9_13.length()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.renameCompressInterceptFiles:  org compressed intercept file not eixts. ").append(v10_6.getAbsolutePath()).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                        return "";
                    }
                }
                return v2_3.toString();
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.renameCompressInterceptFiles:  invalid splits. mInterceptType=").append(this.this$0.mInterceptType).toString());
                return "";
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.renameCompressInterceptFiles:  invalid splits. mInterceptType=").append(this.this$0.mInterceptType).toString());
            return "";
        }
    }

    private void renameSplitCompressInterceptTmpFile(String p5, String p6)
    {
        String v0_1 = new java.io.File(p5);
        if (v0_1.exists()) {
            String v6_2 = new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p5)).append(".z").append(p6).toString();
            v0_1.renameTo(new java.io.File(v6_2));
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.renameSplitCompressInterceptTmpFile: org file ").append(p5).append(" new file ").append(v6_2).toString());
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.renameSplitCompressInterceptTmpFile: split tmp file ").append(p5).append(" does not exist.").toString());
            return;
        }
    }

    private long saveInterceptAudioData(com.yunke.whats4b.mydbcall.AudioInterceptBuffer p6, java.io.RandomAccessFile p7)
    {
        if (p7 != null) {
            java.io.IOException v6_9 = p6.getAudioData();
            if ((v6_9 != null) && (v6_9.length != 0)) {
                try {
                    p7.write(v6_9);
                    com.yunke.whats4b.mydbcall.AudioIntercept.access$000(this.this$0);
                    com.yunke.whats4b.mydbcall.AudioIntercept.access$100(this.this$0, v6_9.length);
                    return ((long) v6_9.length);
                } catch (java.io.IOException v6_3) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: write exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v6_3);
                    return -1;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: invalid audio data.  mInterceptType=").append(this.this$0.mInterceptType).toString());
                return -1;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: invalid f.  mInterceptType=").append(this.this$0.mInterceptType).toString());
            return -1;
        }
    }

    private long saveInterceptAudioData(com.yunke.whats4b.mydbcall.AudioInterceptBuffer p6, java.nio.channels.FileChannel p7)
    {
        if (p7 != null) {
            java.io.IOException v6_9 = p6.getAudioData();
            if ((v6_9 != null) && (v6_9.length != 0)) {
                try {
                    p7.write(java.nio.ByteBuffer.wrap(v6_9));
                    com.yunke.whats4b.mydbcall.AudioIntercept.access$000(this.this$0);
                    com.yunke.whats4b.mydbcall.AudioIntercept.access$100(this.this$0, v6_9.length);
                    return ((long) v6_9.length);
                } catch (java.io.IOException v6_3) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: write exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v6_3);
                    return -1;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: invalid audio data.  mInterceptType=").append(this.this$0.mInterceptType).toString());
                return -1;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" saveInterceptAudioData: invalid f.  mInterceptType=").append(this.this$0.mInterceptType).toString());
            return -1;
        }
    }

    private void setRunStatus(int p2)
    {
        try {
            this.mRunStatus = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    private void splitCompressInterceptFiles(String p35)
    {
        String v1_0 = this;
        Exception v8_1 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: compressedFileOrgName=").append(p35).toString());
        java.io.FileInputStream v10_1 = com.yunke.whats4b.mydbcall.AudioInterceptTools.getFileSize(p35);
        if (v10_1 >= 0) {
            if (v10_1 > 94371840) {
                int v13_1 = " buffer caught exception -> ";
                int v18 = " caught exception -> ";
                Throwable v0_50 = ((int) (v10_1 / 94371840));
                if ((v10_1 % 94371840) != 0) {
                    v0_50++;
                }
                String v5_7 = v0_50;
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: the file ").append(p35).append(" split size ").append(v10_1).append(" into ").append(v5_7).append(" count.").toString());
                try {
                    String v4_0;
                    Exception v3_0;
                    int v13_0;
                    Throwable v0_142 = new java.io.File(p35);
                } catch (Throwable v0_0) {
                    v4_0 = p35;
                    v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                    String v5_0 = " buffer caught exception -> ";
                    v13_0 = " caught exception -> ";
                    java.io.BufferedInputStream v6_0 = 0;
                    java.io.FileInputStream v21_0 = 0;
                    try {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: split ").append(v4_0).append(v13_0).toString(), v0_0);
                    } catch (Throwable v0_88) {
                        String v1_1 = v0_88;
                        if (v6_0 != null) {
                            try {
                                v6_0.close();
                            } catch (Throwable v0_90) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v5_0).toString(), v0_90);
                            }
                        }
                        if (v21_0 != null) {
                            try {
                                v21_0.close();
                            } catch (Throwable v0_97) {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v13_0).toString(), v0_97);
                            }
                        }
                        throw v1_1;
                    }
                    if (v6_0 != null) {
                        try {
                            v6_0.close();
                        } catch (Throwable v0_105) {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(v4_0).append(v5_0).toString(), v0_105);
                        }
                    }
                    if (v21_0 == null) {
                        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: remove ").append(v4_0).toString());
                        Throwable v0_125 = new java.io.File(v4_0);
                        if ((v0_125.exists()) && (v0_125.isFile())) {
                            v0_125.delete();
                        }
                        return;
                    } else {
                        try {
                            v21_0.close();
                        } catch (Throwable v0_112) {
                            String v1_3 = v0_112;
                            Throwable v0_12 = new StringBuilder();
                            com.yunke.util.YunkeLog.e("MyDBCall", v0_12.append(v3_0).append(v4_0).append(v13_0).toString(), v1_3);
                        }
                    }
                } catch (Throwable v0_85) {
                    v4_0 = p35;
                    v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                    v5_0 = " buffer caught exception -> ";
                    v13_0 = " caught exception -> ";
                    v1_1 = v0_85;
                    v6_0 = 0;
                    v21_0 = 0;
                }
                if (v0_142.exists()) {
                    if (v0_142.isFile()) {
                        java.io.FileInputStream v10_2 = new java.io.FileInputStream(v0_142);
                        try {
                            java.io.BufferedInputStream v11_1 = new java.io.BufferedInputStream(v10_2);
                            try {
                                String v12_4 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p35);
                                java.io.BufferedInputStream v6_4 = (com.yunke.whats4b.mydbcall.AudioInterceptTools.getDigNumber(v5_7) + 1);
                                int v15 = 0;
                            } catch (Throwable v0_0) {
                                v4_0 = p35;
                                v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                                v21_0 = v10_2;
                                v5_0 = " buffer caught exception -> ";
                                v13_0 = " caught exception -> ";
                                v6_0 = v11_1;
                            } catch (Throwable v0_147) {
                                v4_0 = p35;
                                v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                                v21_0 = v10_2;
                                v5_0 = " buffer caught exception -> ";
                                v13_0 = " caught exception -> ";
                                v1_1 = v0_147;
                                v6_0 = v11_1;
                            }
                            while (v15 < v5_7) {
                                byte[] v14_0 = (v15 + 1);
                                v21_0 = v10_2;
                                try {
                                    java.io.FileInputStream v10_0 = com.yunke.whats4b.mydbcall.AudioInterceptTools.getDigtalStr(v14_0, v6_4);
                                    java.io.BufferedInputStream v22 = v6_4;
                                    java.io.BufferedInputStream v6_3 = new StringBuilder().append(v12_4).append("_").append(v5_7).append(".tmpz").append(v10_0).toString();
                                    try {
                                        String v23 = v5_7;
                                        try {
                                            String v5_3 = new java.io.FileOutputStream(new java.io.File(v6_3));
                                            String v24 = v12_4;
                                            try {
                                                String v12_1 = new java.io.BufferedOutputStream(v5_3);
                                                int v25 = v14_0;
                                                try {
                                                    byte[] v14_1 = new byte[10485760];
                                                    try {
                                                        long v26 = (94371840 / ((long) 10485760));
                                                        long v28_0 = 0;
                                                        try {
                                                            while (v28_0 < v26) {
                                                                Exception v31_1 = v8_1;
                                                                int v30_3 = v13_1;
                                                                try {
                                                                    v12_1.write(v14_1, 0, v11_1.read(v14_1, 0, 10485760));
                                                                    v28_0++;
                                                                    v13_1 = v30_3;
                                                                    v8_1 = v31_1;
                                                                } catch (Throwable v0_24) {
                                                                    long v19 = 94371840;
                                                                    void v2_1 = this;
                                                                    try {
                                                                        v13_0 = v18;
                                                                        try {
                                                                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: split No.").append(v15).append(v13_0).toString(), v0_24);
                                                                        } catch (Throwable v0_51) {
                                                                            String v1_4 = v0_51;
                                                                            if (v12_1 != null) {
                                                                                try {
                                                                                    v12_1.close();
                                                                                } catch (Throwable v0_52) {
                                                                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip buffer caught exception -> ").toString(), v0_52);
                                                                                }
                                                                            }
                                                                            if (v5_3 != null) {
                                                                                try {
                                                                                    v5_3.close();
                                                                                } catch (Throwable v0_59) {
                                                                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip caught exception -> ").toString(), v0_59);
                                                                                }
                                                                            }
                                                                            v2_1.renameSplitCompressInterceptTmpFile(v6_3, v10_0);
                                                                            throw v1_4;
                                                                        }
                                                                        if (v12_1 != null) {
                                                                            try {
                                                                                v12_1.close();
                                                                            } catch (Throwable v0_67) {
                                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip buffer caught exception -> ").toString(), v0_67);
                                                                            }
                                                                        }
                                                                        if (v5_3 != null) {
                                                                            try {
                                                                                v5_3.close();
                                                                            } catch (Throwable v0_75) {
                                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip caught exception -> ").toString(), v0_75);
                                                                            }
                                                                        }
                                                                        void v2_5 = v2_1.renameSplitCompressInterceptTmpFile(v6_3, v10_0);
                                                                        v1_0 = v2_5;
                                                                        v18 = v13_0;
                                                                        v10_2 = v21_0;
                                                                        v6_4 = v22;
                                                                        v5_7 = v23;
                                                                        v12_4 = v24;
                                                                        v15 = v25;
                                                                        v13_1 = v30_3;
                                                                        v8_1 = v31_1;
                                                                    } catch (Throwable v0_51) {
                                                                        v13_0 = v18;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable v0_29) {
                                                            v2_1 = this;
                                                            v1_4 = v0_29;
                                                            v13_0 = v18;
                                                        }
                                                        v31_1 = v8_1;
                                                        v30_3 = v13_1;
                                                        try {
                                                            if ((94371840 % ((long) 10485760)) != 0) {
                                                                try {
                                                                    v12_1.write(v14_1, 0, v11_1.read(v14_1, 0, ((int) (94371840 - (((long) 10485760) * v26)))));
                                                                } catch (Throwable v0_24) {
                                                                    v2_1 = this;
                                                                }
                                                                v12_1.close();
                                                                try {
                                                                    v5_3.close();
                                                                    try {
                                                                        v2_5 = this.renameSplitCompressInterceptTmpFile(v6_3, v10_0);
                                                                        v13_0 = v18;
                                                                    } catch (Throwable v0_0) {
                                                                        v4_0 = p35;
                                                                        v6_0 = v11_1;
                                                                        v13_0 = v18;
                                                                        v5_0 = v30_3;
                                                                        v3_0 = v31_1;
                                                                    } catch (Throwable v0_49) {
                                                                        v4_0 = p35;
                                                                        v1_1 = v0_49;
                                                                        v6_0 = v11_1;
                                                                        v13_0 = v18;
                                                                        v5_0 = v30_3;
                                                                        v3_0 = v31_1;
                                                                    }
                                                                } catch (Throwable v0_42) {
                                                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip caught exception -> ").toString(), v0_42);
                                                                }
                                                            }
                                                            try {
                                                            } catch (Throwable v0_35) {
                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close No.").append(v15).append(" split zip buffer caught exception -> ").toString(), v0_35);
                                                            } catch (Throwable v0_49) {
                                                            } catch (Throwable v0_0) {
                                                            }
                                                        } catch (Throwable v0_24) {
                                                            long v16 = 0;
                                                        }
                                                    } catch (Throwable v0_24) {
                                                        v2_1 = this;
                                                        v31_1 = v8_1;
                                                        v30_3 = v13_1;
                                                        v16 = 0;
                                                    } catch (Throwable v0_29) {
                                                        v2_1 = this;
                                                        v31_1 = v8_1;
                                                        v30_3 = v13_1;
                                                    }
                                                } catch (Throwable v0_24) {
                                                    v2_1 = ((long) 10485760);
                                                    v31_1 = v8_1;
                                                    v30_3 = v13_1;
                                                    v16 = 0;
                                                } catch (Throwable v0_29) {
                                                    v2_1 = ((long) 10485760);
                                                }
                                            } catch (Throwable v0_24) {
                                                v2_1 = v1_0;
                                                v31_1 = v8_1;
                                                v30_3 = v13_1;
                                                v25 = v14_0;
                                                v16 = 0;
                                                v12_1 = 0;
                                            } catch (Throwable v0_27) {
                                                v2_1 = v1_0;
                                                v31_1 = v8_1;
                                                v30_3 = v13_1;
                                                v1_4 = v0_27;
                                                v13_0 = v18;
                                                v12_1 = 0;
                                            }
                                        } catch (Throwable v0_24) {
                                            v2_1 = v1_0;
                                            v31_1 = v8_1;
                                            v24 = v12_4;
                                            v30_3 = v13_1;
                                            v25 = v14_0;
                                            v16 = 0;
                                            v5_3 = 0;
                                        }
                                    } catch (Throwable v0_24) {
                                        v2_1 = v1_0;
                                        v23 = v5_7;
                                    } catch (Throwable v0_25) {
                                        v2_1 = v1_0;
                                        v31_1 = v8_1;
                                        v30_3 = v13_1;
                                        v1_4 = v0_25;
                                        v13_0 = v18;
                                        v5_3 = 0;
                                    } catch (Throwable v0_83) {
                                        v4_0 = p35;
                                        v1_1 = v0_83;
                                        v6_0 = v11_1;
                                    } catch (Throwable v0_0) {
                                        v4_0 = p35;
                                        v6_0 = v11_1;
                                    }
                                } catch (Throwable v0_0) {
                                    v13_0 = v18;
                                    v4_0 = p35;
                                    v3_0 = v8_1;
                                    v6_0 = v11_1;
                                    v5_0 = v13_1;
                                } catch (Throwable v0_21) {
                                    v13_0 = v18;
                                    v4_0 = p35;
                                    v1_1 = v0_21;
                                    v3_0 = v8_1;
                                    v6_0 = v11_1;
                                    v5_0 = v13_1;
                                }
                            }
                            Exception v31_0 = v8_1;
                            java.io.FileInputStream v21_1 = v10_2;
                            int v30_0 = v13_1;
                            v13_0 = v18;
                            try {
                                v11_1.close();
                                v4_0 = p35;
                                v3_0 = v31_0;
                                try {
                                    v21_1.close();
                                } catch (Throwable v0_9) {
                                    v1_3 = v0_9;
                                    v0_12 = new StringBuilder();
                                }
                            } catch (Throwable v0_2) {
                                v3_0 = v31_0;
                                v4_0 = p35;
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append(v3_0).append(p35).append(v30_0).toString(), v0_2);
                            }
                        } catch (Throwable v0_0) {
                            v4_0 = p35;
                            v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                            v21_0 = v10_2;
                            v5_0 = " buffer caught exception -> ";
                            v13_0 = " caught exception -> ";
                            v6_0 = 0;
                        } catch (Throwable v0_143) {
                            v4_0 = p35;
                            v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                            v21_0 = v10_2;
                            v5_0 = " buffer caught exception -> ";
                            v13_0 = " caught exception -> ";
                            v1_1 = v0_143;
                            v6_0 = 0;
                        }
                    } else {
                    }
                }
                v4_0 = p35;
                v3_0 = "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: close ";
                v5_0 = " buffer caught exception -> ";
                v13_0 = " caught exception -> ";
                try {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: invalid org compressed file.");
                    return;
                } catch (Throwable v0_0) {
                } catch (Throwable v0_85) {
                }
            } else {
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: the file ").append(p35).append(" need not be splitted with size ").append(v10_1).toString());
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioInterceptionThread.splitCompressInterceptFiles: the size of ").append(p35).append(" is invalid.").toString());
            return;
        }
    }

    private void startCompress(android.os.Bundle p3)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioIntercept.startCompress: ");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.setAction("mydb.compress.yunyin_record");
        v0_2.putExtra("mydb.upload.para", p3);
        com.yunke.whats4b.UploadService.getInstance().onStart(v0_2);
        return;
    }

    private boolean storeAdditionInfo(String p7, String[] p8)
    {
        if (!p7.endsWith("/")) {
            p7 = new StringBuilder().append(p7).append("/").toString();
        }
        long v2_1 = new org.json.JSONObject();
        try {
            v2_1.put("compress_res_file_name", p8[0]);
            v2_1.put("compress_res_backup_file_name", p8[1]);
            String v8_2 = v2_1.toString();
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.storeAdditionInfo: construt json ").append(v8_2).toString());
            boolean v7_6 = new StringBuilder().append(p7).append(this.getKey()).append("/").append("addion.json").toString();
        } catch (boolean v7_7) {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept AudioIntercept.storeAdditionInfo: construt json caught exception. ", v7_7);
            return "sip call intercept AudioIntercept.storeAdditionInfo: construt json ";
        }
        if (com.yunke.whats4b.util.FileUtil.isFileExist(v7_6)) {
            com.yunke.whats4b.util.FileUtil.deleteFile(v7_6, "MyDBCall");
        }
        return com.yunke.whats4b.util.FileUtil.saveJsonString(v8_2, v7_6);
    }

    void addAudioDataBuffer(int p3, int p4, int p5, Object p6)
    {
        try {
            Exception v3_1;
            if (p3 == 1) {
                v3_1 = new com.yunke.whats4b.mydbcall.AudioInterceptBuffer(p4, p5, ((byte[]) p6));
            } else {
                if (p3 == 2) {
                    v3_1 = new com.yunke.whats4b.mydbcall.AudioInterceptBuffer(p4, p5, ((short[]) p6));
                } else {
                    if (p3 == 3) {
                        v3_1 = new com.yunke.whats4b.mydbcall.AudioInterceptBuffer(p4, p5, ((float[]) p6));
                    } else {
                        if (p3 == 4) {
                            v3_1 = new com.yunke.whats4b.mydbcall.AudioInterceptBuffer(p5, ((java.nio.ByteBuffer) p6));
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.addAudioDataBuffer: invalid audio data buffer type.").toString());
                            return;
                        }
                    }
                }
            }
        } catch (Exception v3_9) {
            throw v3_9;
        }
        this.mRecordBuffers.add(v3_1);
        if (this.hasRecordBufferLockWait()) {
            this.decreaseRecordBufferLockWaitCount();
            try {
                this.mRecordBuffersLock.notifyAll();
            } catch (Exception v3_6) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.addAudioDataBuffer: notify all caught exception. ").toString(), v3_6);
            }
        }
        return;
    }

    protected void compressAllRecord(String[] p6, String[] p7)
    {
        this.compressInterceptFiles(p6, p7[0]);
        if (com.yunke.whats4b.mydbcall.AudioInterceptTools.getFileSize(p7[0]) <= 94371840) {
            this.renameCompressInterceptFiles(p7[0], 1);
        } else {
            this.splitCompressInterceptFiles(p7[0]);
        }
        return;
    }

    boolean getIsRecordEnd()
    {
        try {
            return this.mIsRecordEnd;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public int getRunStatus()
    {
        try {
            return this.mRunStatus;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    void releaseRecordBuffersLock()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" releaseRecordBuffersLock: ").toString());
        try {
            if (this.hasRecordBufferLockWait()) {
                this.decreaseRecordBufferLockWaitCount();
                try {
                    this.mRecordBuffersLock.notifyAll();
                } catch (Exception v1_6) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" releaseRecordBuffersLock: caught exception. ").toString(), v1_6);
                }
            }
        } catch (Exception v1_7) {
            throw v1_7;
        }
        return;
    }

    public void run()
    {
        this.setRunStatus(1);
        try {
            String v2_49 = this.this$0.getInterceptionPath("mydbcall/");
            String v3_0 = this.this$0.shouldStartIntercept(v2_49, this.getKey());
        } catch (String v2_40) {
            this.setIsRecordEnd(1);
            this.setRunStatus(2);
            throw v2_40;
        }
        if (v3_0 == null) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: should not run now mInterceptType=").append(this.this$0.mInterceptType).toString());
        } else {
            if (v3_0.length() != 0) {
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: should start intercept. ").append(v3_0).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
                String v3_30 = this.this$0.getInterceptRecordPathName(v3_0);
                if (v3_30 != null) {
                    if (v3_30.length == 4) {
                        if (v3_30[0] != null) {
                            if (v3_30[0].length() != 0) {
                                if (v3_30[1] != null) {
                                    if (v3_30[1].length() != 0) {
                                        if (v3_30[2] != null) {
                                            if (v3_30[2].length() != 0) {
                                                if (v3_30[3] != null) {
                                                    if (v3_30[3].length() != 0) {
                                                        String v7_19 = this.createInterceptTmpPath(v3_30[2], 1);
                                                        if (v7_19 != null) {
                                                            if (v7_19.length() != 0) {
                                                                String v3_32 = v3_30[0];
                                                                java.io.IOException v6_14 = this.openInterceptSavedFile(v3_32);
                                                                do {
                                                                    String v8_15 = this.popTopEleBuffer();
                                                                    if (v8_15 != null) {
                                                                        String v8_16 = this.saveInterceptAudioData(v8_15, v6_14);
                                                                    } else {
                                                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" no audio data comes,end.").toString());
                                                                        if (v6_14 != null) {
                                                                            try {
                                                                                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept mInterceptType=").append(this.this$0.mInterceptType).append(" AudioInterceptionThread.run: close ").append(v3_32).toString());
                                                                                v6_14.close();
                                                                            } catch (java.io.IOException v6_0) {
                                                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: close save file failed -> ").toString(), v6_0);
                                                                            }
                                                                        }
                                                                        String v3_1 = this.finishRenameInterceptSavedFile(v3_32, this.getEndTime());
                                                                        if (this.this$0.mInterceptType == 0) {
                                                                            this.handleRecordInterceptEndEngine(com.yunke.whats4b.other.MyDBConsts.YUYIN_CALL_PATH, v7_19, v2_49, v3_1);
                                                                        } else {
                                                                        }
                                                                        this.setIsRecordEnd(1);
                                                                        this.setRunStatus(2);
                                                                        return;
                                                                    }
                                                                } while(v8_16 <= 0);
                                                                this.addInterceptSavedSize(v8_16);
                                                            } else {
                                                            }
                                                        }
                                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.run: cannot make the tmp dir. mInterceptType=").append(this.this$0.mInterceptType).toString());
                                                        this.setIsRecordEnd(1);
                                                        this.setRunStatus(2);
                                                        return;
                                                    } else {
                                                    }
                                                }
                                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: cannot get the record gz file name. mInterceptType=").append(this.this$0.mInterceptType).toString());
                                                this.setIsRecordEnd(1);
                                                this.setRunStatus(2);
                                                return;
                                            } else {
                                            }
                                        }
                                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: cannot get the record tmp save path name. mInterceptType=").append(this.this$0.mInterceptType).toString());
                                        this.setIsRecordEnd(1);
                                        this.setRunStatus(2);
                                        return;
                                    } else {
                                    }
                                }
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: cannot get the record head file save path name. mInterceptType=").append(this.this$0.mInterceptType).toString());
                                this.setIsRecordEnd(1);
                                this.setRunStatus(2);
                                return;
                            } else {
                            }
                        }
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: cannot get the record file save path name. mInterceptType=").append(this.this$0.mInterceptType).toString());
                        this.setIsRecordEnd(1);
                        this.setRunStatus(2);
                        return;
                    } else {
                    }
                }
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept ").append(this.m_interception_type).append(" AudioInterceptionThread.run: cannot get save path name. mInterceptType=").append(this.this$0.mInterceptType).toString());
            } else {
            }
        }
        this.setIsRecordEnd(1);
        this.setRunStatus(2);
        return;
    }

    void setEndTime(long p2)
    {
        try {
            this.mEndTime = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    void setIsRecordEnd(boolean p2)
    {
        try {
            this.mIsRecordEnd = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public void setKey(long p2)
    {
        try {
            this.mKey = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    public void setOppositeSideEndTime(long p2)
    {
        try {
            this.mOppositeEndTime = p2;
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    protected String waitForTrackStopNotify(String p18, long p19)
    {
        java.io.File v5_1 = new java.io.File(p18);
        int v0_8 = v5_1.exists();
        if ((v0_8 != 0) && (!com.yunke.whats4b.mydbcall.AudioIntercept.access$300(this.this$0, v5_1, p19))) {
            try {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: first check ").append(p18).append(" is invalid mInterceptType=").append(this.this$0.mInterceptType).toString());
                v5_1.delete();
            } catch (int v0_17) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: delete ").append(p18).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_17);
            }
            v0_8 = 0;
        }
        int v11_1 = 0;
        while (v0_8 == 0) {
            if (((long) v11_1) <= 36000) {
                com.yunke.util.CommonTools.threadSleep(100);
                v0_8 = v5_1.exists();
                if ((v0_8 != 0) && (!com.yunke.whats4b.mydbcall.AudioIntercept.access$300(this.this$0, v5_1, p19))) {
                    try {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: ").append(p18).append(" is invalid mInterceptType=").append(this.this$0.mInterceptType).toString());
                        v5_1.delete();
                    } catch (int v0_7) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: delete ").append(p18).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_7);
                    }
                    v0_8 = 0;
                }
                v11_1++;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: wait too long.");
                return 0;
            }
        }
        try {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: delete ").append(p18).append(" mInterceptType=").append(this.this$0.mInterceptType).toString());
            int v0_25 = this.getOppositeRecordResPathName(p18);
            v5_1.delete();
            return v0_25;
        } catch (int v0_26) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.waitForTrackStopNotify: delete ").append(p18).append(" caught exception ->  mInterceptType=").append(this.this$0.mInterceptType).toString(), v0_26);
            return 0;
        }
    }
}
