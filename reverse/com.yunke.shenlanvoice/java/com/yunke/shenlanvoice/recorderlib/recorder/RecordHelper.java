package com.yunke.shenlanvoice.recorderlib.recorder;
public class RecordHelper {
    private static final int RECORD_AUDIO_BUFFER_TIMES = 1;
    private static final String TAG = "RecordHelper";
    private static volatile com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper instance;
    private com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$AudioRecordThread audioRecordThread;
    private com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig currentConfig;
    private fftlib.FftFactory fftFactory;
    private java.util.List files;
    private android.os.Handler mainHandler;
    private com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread mp3EncodeThread;
    private com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordDataListener recordDataListener;
    private com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener recordFftDataListener;
    private com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener recordSoundSizeListener;
    private com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener recordStateListener;
    private java.io.File resultFile;
    private volatile com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState state;
    private java.io.File tmpFile;

    static RecordHelper()
    {
        return;
    }

    private RecordHelper()
    {
        this.state = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.resultFile = 0;
        this.tmpFile = 0;
        this.files = new java.util.ArrayList();
        this.fftFactory = new fftlib.FftFactory(fftlib.FftFactory$Level.Original);
        return;
    }

    static synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig access$000(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        return p0.currentConfig;
    }

    static synthetic String access$100()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG;
    }

    static synthetic void access$1000(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0, String p1)
    {
        p0.notifyError(p1);
        return;
    }

    static synthetic void access$1100(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        p0.stopMp3Encoded();
        return;
    }

    static synthetic void access$1200(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        p0.notifyFinish();
        return;
    }

    static synthetic com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread access$200(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        return p0.mp3EncodeThread;
    }

    static synthetic com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread access$202(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0, com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread p1)
    {
        p0.mp3EncodeThread = p1;
        return p1;
    }

    static synthetic void access$300(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0, int p1)
    {
        p0.initMp3EncoderThread(p1);
        return;
    }

    static synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState access$400(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        return p0.state;
    }

    static synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState access$402(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState p1)
    {
        p0.state = p1;
        return p1;
    }

    static synthetic void access$500(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        p0.notifyState();
        return;
    }

    static synthetic java.io.File access$600(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        return p0.tmpFile;
    }

    static synthetic void access$700(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0, byte[] p1)
    {
        p0.notifyData(p1);
        return;
    }

    static synthetic java.util.List access$800(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        return p0.files;
    }

    static synthetic void access$900(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p0)
    {
        p0.makeFile();
        return;
    }

    private int getDb(byte[] p8)
    {
        double v0_3 = Math.min(p8.length, 128);
        double v1_2 = 0;
        int v4 = 0;
        while (v4 < v0_3) {
            v1_2 += ((double) (p8[v4] * p8[v4]));
            v4++;
        }
        return ((int) (Math.log10((v1_2 / ((double) (v0_3 - 0)))) * 4626322717216342016));
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper getInstance()
    {
        if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.instance == null) {
            try {
                if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.instance == null) {
                    com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.instance = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper();
                }
            } catch (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.instance;
    }

    private String getTempFilePath()
    {
        String v0_0 = java.util.Locale.getDefault();
        String v2_3 = new Object[1];
        v2_3[0] = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        String v0_1 = String.format(v0_0, "%s/Record/", v2_3);
        if (!com.zlw.main.recorderlib.utils.FileUtils.createOrExistsDir(v0_1)) {
            java.util.Locale v3_1 = new Object[1];
            v3_1[0] = v0_1;
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "文件夹创建失败：%s", v3_1);
        }
        String v2_2 = java.util.Locale.getDefault();
        java.util.Locale v3_2 = new Object[1];
        v3_2[0] = com.zlw.main.recorderlib.utils.FileUtils.getNowString(new java.text.SimpleDateFormat("yyyyMMdd_HH_mm_ss", java.util.Locale.SIMPLIFIED_CHINESE));
        String v2_4 = String.format(v2_2, "record_tmp_%s", v3_2);
        java.util.Locale v3_3 = java.util.Locale.getDefault();
        Object[] v5_6 = new Object[2];
        v5_6[0] = v0_1;
        v5_6[1] = v2_4;
        return String.format(v3_3, "%s%s.pcm", v5_6);
    }

    private void initMp3EncoderThread(int p4)
    {
        try {
            String v0_1 = new com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread(this.resultFile, p4);
            this.mp3EncodeThread = v0_1;
            v0_1.start();
        } catch (Exception v4_1) {
            Object[] v2_0 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(v4_1, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, v4_1.getMessage(), v2_0);
        }
        return;
    }

    private void makeFile()
    {
        if (this.currentConfig.getFormat() != com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3) {
            if (this.currentConfig.getFormat() != com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV) {
                if (this.currentConfig.getFormat() == com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.PCM) {
                    this.mergePcmFile();
                }
            } else {
                this.mergePcmFile();
                this.makeWav();
            }
            this.notifyFinish();
            Object[] v1_2 = new Object[2];
            v1_2[0] = this.resultFile.getAbsoluteFile();
            v1_2[1] = Long.valueOf(this.resultFile.length());
            com.zlw.main.recorderlib.utils.Logger.i(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "录音完成！ path: %s ； 大小：%s", v1_2);
            return;
        } else {
            return;
        }
    }

    private void makeWav()
    {
        if ((com.zlw.main.recorderlib.utils.FileUtils.isFile(this.resultFile)) && (this.resultFile.length() != 0)) {
            com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.writeHeader(this.resultFile, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.generateWavFileHeader(((int) this.resultFile.length()), this.currentConfig.getSampleRate(), this.currentConfig.getChannelCount(), this.currentConfig.getEncoding()));
        }
        return;
    }

    private void mergePcmFile()
    {
        if (!this.mergePcmFiles(this.resultFile, this.files)) {
            this.notifyError("合并失败");
        }
        return;
    }

    private boolean mergePcmFiles(java.io.File p8, java.util.List p9)
    {
        int v0 = 0;
        if ((p8 != 0) && ((p9 != null) && (p9.size() > 0))) {
            String v1_3 = new byte[1024];
            int v2 = 0;
            try {
                int v3_0 = new java.io.FileOutputStream(p8);
                try {
                    int v8_2 = new java.io.BufferedOutputStream(v3_0);
                    v2 = 0;
                    try {
                        while (v2 < p9.size()) {
                            java.io.BufferedInputStream v4_2 = new java.io.BufferedInputStream(new java.io.FileInputStream(((java.io.File) p9.get(v2))));
                            while(true) {
                                int v5_2 = v4_2.read(v1_3);
                                if (v5_2 <= 0) {
                                    break;
                                }
                                v8_2.write(v1_3, 0, v5_2);
                            }
                            v4_2.close();
                            v2++;
                        }
                        try {
                            v8_2.close();
                            v3_0.close();
                        } catch (int v8_3) {
                            v8_3.printStackTrace();
                        }
                        while (v0 < p9.size()) {
                            ((java.io.File) p9.get(v0)).delete();
                            v0++;
                        }
                        p9.clear();
                        return 1;
                    } catch (Throwable v9_2) {
                        v2 = v8_2;
                        java.io.BufferedInputStream v4_3 = new Object[0];
                        com.zlw.main.recorderlib.utils.Logger.e(v9_2, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, v9_2.getMessage(), v4_3);
                        if (v2 == 0) {
                            if (v3_0 != 0) {
                                v3_0.close();
                            }
                        } else {
                            v2.close();
                        }
                        return 0;
                    } catch (Throwable v9_1) {
                        v2 = v8_2;
                        if (v2 == 0) {
                            if (v3_0 != 0) {
                                v3_0.close();
                            }
                        } else {
                            v2.close();
                        }
                        throw v9_1;
                    }
                } catch (Throwable v9_2) {
                }
            } catch (Throwable v9_2) {
                v3_0 = 0;
            } catch (Throwable v9_1) {
                v3_0 = 0;
            } catch (Throwable v9_1) {
            }
        } else {
            return 0;
        }
    }

    private void notifyData(byte[] p3)
    {
        if ((this.recordDataListener != null) || ((this.recordSoundSizeListener != null) || (this.recordFftDataListener != null))) {
            this.mainHandler.post(new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$$ExternalSyntheticLambda3(this, p3));
            return;
        } else {
            return;
        }
    }

    private void notifyError(String p3)
    {
        if (this.recordStateListener != null) {
            this.mainHandler.post(new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$$ExternalSyntheticLambda2(this, p3));
            return;
        } else {
            return;
        }
    }

    private void notifyFinish()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$$ExternalSyntheticLambda0 v1_3 = new Object[1];
        v1_3[0] = this.resultFile.getAbsolutePath();
        com.zlw.main.recorderlib.utils.Logger.d(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "录音结束 file: %s", v1_3);
        jni.WebRtcUtils.webRtcNsFree();
        jni.WebRtcUtils.webRtcAgcFree();
        this.mainHandler.post(new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$$ExternalSyntheticLambda0(this));
        return;
    }

    private void notifyState()
    {
        if (this.recordStateListener != null) {
            com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener v0_3 = this.mainHandler;
            if (v0_3 != null) {
                v0_3.post(new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$$ExternalSyntheticLambda1(this));
            }
            if ((this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP) || (this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE)) {
                com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener v0_2 = this.recordSoundSizeListener;
                if (v0_2 != null) {
                    v0_2.onSoundSize(0);
                }
            }
            return;
        } else {
            return;
        }
    }

    private void stopMp3Encoded()
    {
        String v0_0 = this.mp3EncodeThread;
        if (v0_0 == null) {
            Object[] v1_1 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "mp3EncodeThread is null, 代码业务流程有误，请检查！！ ", v1_1);
        } else {
            v0_0.stopSafe(new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$1(this));
        }
        return;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState getState()
    {
        return this.state;
    }

    public synthetic void lambda$notifyData$3$RecordHelper(byte[] p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener v0_0 = this.recordDataListener;
        if (v0_0 != null) {
            v0_0.onData(p3);
        }
        if ((this.recordFftDataListener != null) || (this.recordSoundSizeListener != null)) {
            byte[] v3_1 = this.fftFactory.makeFftData(p3);
            if (v3_1 != null) {
                com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener v0_1 = this.recordSoundSizeListener;
                if (v0_1 != null) {
                    v0_1.onSoundSize(this.getDb(v3_1));
                }
                com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener v0_2 = this.recordFftDataListener;
                if (v0_2 != null) {
                    v0_2.onFftData(v3_1);
                }
            }
        }
        return;
    }

    public synthetic void lambda$notifyError$2$RecordHelper(String p2)
    {
        this.recordStateListener.onError(p2);
        return;
    }

    public synthetic void lambda$notifyFinish$1$RecordHelper()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener v0 = this.recordStateListener;
        if (v0 != null) {
            v0.onStateChange(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.FINISH, this.resultFile);
        }
        return;
    }

    public synthetic void lambda$notifyState$0$RecordHelper()
    {
        this.recordStateListener.onStateChange(this.state, 0);
        return;
    }

    public void pause()
    {
        if (this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING) {
            this.state = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE;
            this.notifyState();
            return;
        } else {
            Object[] v1_2 = new Object[1];
            v1_2[0] = this.state.name();
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "状态异常当前状态： %s", v1_2);
            return;
        }
    }

    public void resume()
    {
        if (this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE) {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$AudioRecordThread v0_4 = this.getTempFilePath();
            Object[] v3_3 = new Object[1];
            v3_3[0] = v0_4;
            com.zlw.main.recorderlib.utils.Logger.i(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "tmpPCM File: %s", v3_3);
            this.tmpFile = new java.io.File(v0_4);
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$AudioRecordThread v0_2 = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$AudioRecordThread(this);
            this.audioRecordThread = v0_2;
            v0_2.start();
            return;
        } else {
            java.io.File v1_3 = new Object[1];
            v1_3[0] = this.state.name();
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "状态异常当前状态： %s", v1_3);
            return;
        }
    }

    public void setRecordDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordDataListener p1)
    {
        this.recordDataListener = p1;
        return;
    }

    public void setRecordFftDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener p1)
    {
        this.recordFftDataListener = p1;
        return;
    }

    public void setRecordSoundSizeListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener p1)
    {
        this.recordSoundSizeListener = p1;
        return;
    }

    public void setRecordStateListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener p1)
    {
        this.recordStateListener = p1;
        return;
    }

    public void start(String p6, com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig p7)
    {
        this.currentConfig = p7;
        if ((this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE) || (this.state == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP)) {
            this.resultFile = new java.io.File(p6);
            Object[] v7_3 = this.getTempFilePath();
            String v0_0 = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG;
            Object[] v3_0 = new Object[1];
            v3_0[0] = this.currentConfig.getFormat().name();
            com.zlw.main.recorderlib.utils.Logger.d(v0_0, "----------------开始录制 %s------------------------", v3_0);
            Object[] v3_1 = new Object[1];
            v3_1[0] = this.currentConfig.toString();
            com.zlw.main.recorderlib.utils.Logger.d(v0_0, "参数： %s", v3_1);
            Object[] v3_2 = new Object[1];
            v3_2[0] = v7_3;
            com.zlw.main.recorderlib.utils.Logger.i(v0_0, "pcm缓存 tmpFile: %s", v3_2);
            Object[] v2_0 = new Object[1];
            v2_0[0] = p6;
            com.zlw.main.recorderlib.utils.Logger.i(v0_0, "录音文件 resultFile: %s", v2_0);
            this.tmpFile = new java.io.File(v7_3);
            String v6_5 = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$AudioRecordThread(this);
            this.audioRecordThread = v6_5;
            v6_5.start();
            return;
        } else {
            Object[] v7_4 = new Object[1];
            v7_4[0] = this.state.name();
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "状态异常当前状态： %s", v7_4);
            return;
        }
    }

    public void stop()
    {
        if (this.state != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE) {
            if (this.state != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE) {
                this.state = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP;
                this.notifyState();
            } else {
                this.makeFile();
                this.state = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE;
                this.notifyState();
                this.stopMp3Encoded();
            }
            return;
        } else {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState v1_2 = new Object[1];
            v1_2[0] = this.state.name();
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.TAG, "状态异常当前状态： %s", v1_2);
            return;
        }
    }
}
