package com.yunke.oppo.voip;
public class AudioRecorder {
    private static final int[] SAMPLE_RATES = None;
    private static final String TAG = "AudioRecorder";
    private int mAudioFormat;
    private android.media.AudioRecord mAudioRecord;
    private byte[] mBuffer;
    private int mBufferSize;
    private int mChannelConfig;
    private int mFramePeriod;
    private int mSamplesRate;
    private int mState;
    private int payloadSize;

    public static synthetic void $r8$lambda$ynhyd13u3R1-vWqHqUVLxeMQFXk(com.yunke.oppo.voip.AudioRecorder p0)
    {
        p0.read();
        return;
    }

    static AudioRecorder()
    {
        com.yunke.oppo.voip.AudioRecorder.SAMPLE_RATES = new int[] {44100, 22050, 16000, 8000});
        return;
    }

    public AudioRecorder()
    {
        this.mAudioRecord = 0;
        this.mChannelConfig = 16;
        this.mAudioFormat = 2;
        this.mSamplesRate = com.yunke.oppo.voip.AudioRecorder.SAMPLE_RATES[2];
        this.mBufferSize = 0;
        return;
    }

    private android.media.AudioRecord getScreenAudioRecord(android.media.AudioPlaybackCaptureConfiguration p4)
    {
        try {
            int v0_13 = Math.max(android.media.AudioRecord.getMinBufferSize(this.mSamplesRate, this.mChannelConfig, this.mAudioFormat), 4096);
            this.mBufferSize = v0_13;
            int v0_14 = new byte[v0_13];
            this.mBuffer = v0_14;
            this.mFramePeriod = 160;
            int v0_3 = new android.media.AudioFormat$Builder();
            v0_3.setSampleRate(this.mSamplesRate);
            v0_3.setEncoding(this.mAudioFormat);
            v0_3.setChannelMask(this.mChannelConfig);
            String v1_5 = new android.media.AudioRecord$Builder();
            v1_5.setAudioFormat(v0_3.build());
            v1_5.setBufferSizeInBytes(this.mBufferSize);
        } catch (int v4_2) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("getScreenAudioRecord caught > ").append(v4_2.toString()).toString(), v4_2);
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT >= 29) {
            v1_5.setAudioPlaybackCaptureConfig(p4);
        }
        int v4_1 = v1_5.build();
        if (v4_1.getState() == 0) {
            v4_1.release();
            return 0;
        } else {
            return v4_1;
        }
    }

    private void initCapture()
    {
        new Thread(new com.yunke.oppo.voip.AudioRecorder$$ExternalSyntheticLambda0(this)).start();
        return;
    }

    private void read()
    {
        try {
            while(true) {
                if (this.mAudioRecord != null) {
                    long v0_3 = this.mState;
                    if (v0_3 != 4) {
                        if (v0_3 != 5) {
                            if (v0_3 != 2) {
                                if (v0_3 != 3) {
                                }
                            } else {
                                this.mState = 3;
                            }
                            this.readData();
                            Thread.sleep(5);
                        } else {
                            this.readData();
                        }
                    } else {
                    }
                } else {
                }
            }
        } catch (long v0_2) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("read audio record data exception: ").append(v0_2.getMessage()).toString());
        }
        return;
    }

    private void readData()
    {
        try {
            StringBuilder v3_6 = this.mBuffer;
            StringBuilder v2_3 = this.mAudioRecord.read(v3_6, 0, v3_6.length);
        } catch (String v1_7) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("read audio record data exception: ").append(v1_7.getMessage()).toString());
            return;
        }
        if (v2_3 <= null) {
            if (v2_3 < null) {
                com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("read audio record data error: ").append(v2_3).toString());
            }
            return;
        } else {
            StringBuilder v3_2 = this.mBuffer;
            String v1_4 = new com.yunke.oppo.voip.DataBean(v3_2, v3_2.length);
            if (com.yunke.oppo.voip.MiMp3Recorder.getInstance().getRecordFile() != null) {
                com.yunke.oppo.voip.MiMp3Recorder.getInstance().enQueueLeft(v1_4);
            }
            this.payloadSize = (this.payloadSize + v2_3);
            return;
        }
    }

    public int getRecordState()
    {
        return this.mState;
    }

    public boolean initRecord(android.media.AudioPlaybackCaptureConfiguration p4)
    {
        try {
            if (this.mAudioRecord != null) {
                if (this.mAudioRecord != null) {
                    this.mState = 0;
                    this.pareaReord();
                    return 1;
                }
            } else {
                this.mAudioRecord = this.getScreenAudioRecord(p4);
            }
        } catch (int v4_4) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("initRecord caught > ").append(v4_4.toString()).toString(), v4_4);
        }
        return 0;
    }

    public void pareaReord()
    {
        try {
            if (this.mState == 0) {
                if (this.mAudioRecord.getState() != 1) {
                    this.stopRecord();
                    this.mState = 4;
                    return;
                } else {
                    this.mState = 1;
                    this.initCapture();
                    return;
                }
            } else {
                this.stopRecord();
                this.mState = 4;
                return;
            }
        } catch (Exception) {
            this.mState = 4;
            return;
        }
    }

    public void startRecord()
    {
        try {
            int v0_0 = this.mAudioRecord;
        } catch (int v0_2) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("startRecord exception: ").append(v0_2.getMessage()).toString());
            return;
        }
        if (v0_0 != 0) {
            if (this.mState == 1) {
                this.payloadSize = 0;
                v0_0.setPositionNotificationPeriod(this.mFramePeriod);
                this.mAudioRecord.startRecording();
                this.mState = 2;
            }
        } else {
        }
        return;
    }

    public void stopRecord()
    {
        try {
            if (this.mState != 5) {
                this.mState = 5;
            }
        } catch (int v0_6) {
            com.elvishew.xlog.XLog$Log.e("AudioRecorder", new StringBuilder("stopRecord error: ").append(v0_6.getMessage()).toString());
            return;
        }
        int v0_4 = this.mAudioRecord;
        if (v0_4 != 0) {
            v0_4.stop();
            this.mAudioRecord = 0;
        }
        return;
    }
}
