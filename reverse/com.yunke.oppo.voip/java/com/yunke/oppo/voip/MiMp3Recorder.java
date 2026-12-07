package com.yunke.oppo.voip;
public class MiMp3Recorder {
    private static final com.yunke.oppo.voip.PCMFormat DEFAULT_AUDIO_FORMAT = None;
    private static final int DEFAULT_AUDIO_SOURCE = 1;
    private static final int DEFAULT_CHANNEL_CONFIG = 12;
    private static final int DEFAULT_LAME_IN_CHANNEL = 2;
    private static final int DEFAULT_LAME_MP3_BIT_RATE = 32;
    private static final int DEFAULT_LAME_MP3_QUALITY = 7;
    private static final int DEFAULT_SAMPLING_RATE = 16000;
    private static final int FRAME_COUNT = 160;
    private static com.yunke.oppo.voip.MiMp3Recorder mp3Recorder;
    String TAG;
    private int mBufferSize;
    private com.yunke.oppo.voip.MiDataEncodeThread mEncodeThread;
    private boolean mIsRecording;
    private java.util.concurrent.BlockingQueue mLeftDataBeanBlockingQueue;
    private java.io.File mRecordFile;
    private java.util.concurrent.BlockingQueue mRightDataBeanBlockingQueue;

    static MiMp3Recorder()
    {
        com.yunke.oppo.voip.MiMp3Recorder.DEFAULT_AUDIO_FORMAT = com.yunke.oppo.voip.PCMFormat.PCM_16BIT;
        return;
    }

    private MiMp3Recorder()
    {
        this.TAG = "MiMp3Recorder";
        this.mIsRecording = 0;
        return;
    }

    static synthetic boolean access$000(com.yunke.oppo.voip.MiMp3Recorder p0)
    {
        return p0.mIsRecording;
    }

    static synthetic java.util.concurrent.BlockingQueue access$100(com.yunke.oppo.voip.MiMp3Recorder p0)
    {
        return p0.mLeftDataBeanBlockingQueue;
    }

    static synthetic java.util.concurrent.BlockingQueue access$200(com.yunke.oppo.voip.MiMp3Recorder p0)
    {
        return p0.mRightDataBeanBlockingQueue;
    }

    static synthetic short[] access$300(com.yunke.oppo.voip.MiMp3Recorder p0, byte[] p1, int p2)
    {
        return p0.transferByte2Short(p1, p2);
    }

    static synthetic com.yunke.oppo.voip.MiDataEncodeThread access$400(com.yunke.oppo.voip.MiMp3Recorder p0)
    {
        return p0.mEncodeThread;
    }

    public static com.yunke.oppo.voip.MiMp3Recorder getInstance()
    {
        if (com.yunke.oppo.voip.MiMp3Recorder.mp3Recorder == null) {
            try {
                if (com.yunke.oppo.voip.MiMp3Recorder.mp3Recorder == null) {
                    com.yunke.oppo.voip.MiMp3Recorder.mp3Recorder = new com.yunke.oppo.voip.MiMp3Recorder();
                }
            } catch (com.yunke.oppo.voip.MiMp3Recorder v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.oppo.voip.MiMp3Recorder.mp3Recorder;
    }

    private void initAudioRecorder()
    {
        try {
            this.mBufferSize = Math.max(android.media.AudioRecord.getMinBufferSize(16000, 16, 2), 4096);
            this.mLeftDataBeanBlockingQueue = new java.util.concurrent.LinkedBlockingQueue();
            this.mRightDataBeanBlockingQueue = new java.util.concurrent.LinkedBlockingQueue();
            com.record.lamelib.mp3.Mp3Encoder.init(16000, 2, 16000, 32, 7);
            Exception v0_6 = new com.yunke.oppo.voip.MiDataEncodeThread(this.mRecordFile, this.mBufferSize);
            this.mEncodeThread = v0_6;
            v0_6.start();
            return;
        } catch (Exception v0_7) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("initAudioRecorder caught > ").append(v0_7.toString()).toString(), v0_7);
            return;
        }
    }

    private short[] transferByte2Short(byte[] p3, int p4)
    {
        try {
            String v0_0 = (p4 / 2);
            String v4_3 = new short[v0_0];
            java.nio.ByteBuffer.wrap(p3, 0, p4).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v4_3, 0, v0_0);
            return v4_3;
        } catch (int v3_1) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("transferByte2Short caught > ").append(v3_1.toString()).toString(), v3_1);
            return 0;
        }
    }

    public void enQueueLeft(com.yunke.oppo.voip.DataBean p4)
    {
        try {
            String v0_0 = this.mLeftDataBeanBlockingQueue;
        } catch (Exception v4_1) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("enQueueLeft caught > ").append(v4_1.toString()).toString(), v4_1);
            return;
        }
        if (v0_0 != null) {
            v0_0.put(p4);
        }
        return;
    }

    public void enQueueRight(com.yunke.oppo.voip.DataBean p4)
    {
        try {
            this.mRightDataBeanBlockingQueue.put(p4);
            return;
        } catch (InterruptedException v4_1) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("enQueueRight caught > ").append(v4_1.toString()).toString(), v4_1);
            return;
        }
    }

    public java.io.File getRecordFile()
    {
        return this.mRecordFile;
    }

    public boolean isRecording()
    {
        return this.mIsRecording;
    }

    public void start()
    {
        try {
            com.yunke.oppo.voip.MiMp3Recorder$1 v1_4 = new java.io.File("/storage/emulated/0/backup_wechat/recordTemp");
        } catch (com.yunke.oppo.voip.YunkeThreadManager$ThreadPool v0_6) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("start caught > ").append(v0_6.toString()).toString(), v0_6);
            return;
        }
        if (!v1_4.exists()) {
            v1_4.mkdirs();
        }
        if (!this.mIsRecording) {
            this.mRecordFile = new java.io.File(new StringBuilder("/storage/emulated/0/backup_wechat/recordTemp/").append(System.currentTimeMillis()).append("_recorder.mp3").toString());
            this.mIsRecording = 1;
            this.initAudioRecorder();
            com.yunke.oppo.voip.YunkeThreadManager.getThreadPool().execute(new com.yunke.oppo.voip.MiMp3Recorder$1(this));
            return;
        } else {
            return;
        }
    }

    public void stop()
    {
        if (this.mIsRecording) {
            String v6_1 = 0;
            this.mIsRecording = 0;
            try {
                java.io.File v7 = this.mRecordFile;
            } catch (String v0_4) {
                com.elvishew.xlog.XLog$Log.d(this.TAG, new StringBuilder("MiMp3Recorder stop error ").append(v0_4).toString(), v0_4);
            }
            if (v7 != null) {
                if (v7.exists()) {
                    String v3_9 = new StringBuilder("/storage/emulated/0/backup_wechat/wechatFile/").append(v7.getName().replace("_recorder", new StringBuilder("_").append(System.currentTimeMillis()).toString())).toString();
                    com.elvishew.xlog.XLog$Log.d(this.TAG, new StringBuilder("MiMp3Recorder stop file size: ").append(v7.length()).toString());
                    if (v7.length() <= com.yunke.oppo.voip.Constants.FILE_UPLOAD_LIMIT_MAX) {
                        String v2_11 = new java.io.File(v3_9);
                        String v3_10 = v7.renameTo(v2_11);
                        android.content.Context v4_4 = com.yunke.oppo.voip.MydbApp.getContext();
                        String v5_6 = com.yunke.oppo.voip.SharedPreferenceUtil.getSharedPreferencesString(v4_4, 0, "voipPackageInfo", "voipPackageName");
                        String v8_5 = this.TAG;
                        StringBuilder vtmp21 = new StringBuilder("MiMp3Recorder stop renameTo= ").append(v3_10).append(",context is null ");
                        if (v4_4 == null) {
                            v6_1 = 1;
                        }
                        com.elvishew.xlog.XLog$Log.d(v8_5, vtmp21.append(v6_1).append(", voipPackageName:").append(v5_6).toString());
                        if ((v3_10 == null) || (!v2_11.exists())) {
                            return;
                        } else {
                            v7.delete();
                            try {
                                Exception v1_16 = new android.content.Intent("com.yunke.enterprisep.service.ACTION_VOIP_FINISH");
                                v1_16.setPackage("com.android.mydb");
                                v1_16.putExtra("filePath", v2_11.getAbsolutePath());
                            } catch (Exception v1_1) {
                                com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("MiMp3Recorder stop send broadcast caught > ").append(v1_1).toString(), v1_1);
                                return;
                            }
                            if (android.text.TextUtils.isEmpty(v5_6)) {
                                v5_6 = "com.tencent.mm";
                            }
                            v1_16.putExtra("packageName", v5_6);
                            if (v4_4 == null) {
                                return;
                            } else {
                                com.elvishew.xlog.XLog$Log.d(this.TAG, "发送停止录音广播1");
                                v4_4.sendBroadcast(v1_16);
                                return;
                            }
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.d(this.TAG, "MiMp3Recorder file is oversize");
                        return;
                    }
                } else {
                }
            }
            com.elvishew.xlog.XLog$Log.d(this.TAG, new StringBuilder("MiMp3Recorder stop file not exists: ").append(v7).toString());
        }
        return;
    }
}
