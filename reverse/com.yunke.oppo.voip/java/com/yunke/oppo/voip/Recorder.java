package com.yunke.oppo.voip;
public class Recorder {
    private static final int[] SAMPLE_RATES = None;
    private static final String TAG = "Recorder";
    private int mAudioFormat;
    private android.media.AudioRecord mAudioRecord;
    private byte[] mBuffer;
    private int mBufferSize;
    private int mChannelConfig;
    private short mChannels;
    private int mFramePeriod;
    private final int mSamplesRate;
    private int mState;
    private int payloadSize;

    public static synthetic void $r8$lambda$fmf-XhpAlKApMomYcfGg-FUEL2g(com.yunke.oppo.voip.Recorder p0)
    {
        p0.read();
        return;
    }

    static Recorder()
    {
        com.yunke.oppo.voip.Recorder.SAMPLE_RATES = new int[] {44100, 22050, 16000, 8000});
        return;
    }

    public Recorder()
    {
        this.mAudioFormat = 2;
        this.mAudioRecord = 0;
        this.mBufferSize = 0;
        this.mChannelConfig = 16;
        this.mChannels = 2;
        this.mSamplesRate = com.yunke.oppo.voip.Recorder.SAMPLE_RATES[2];
        return;
    }

    private android.media.AudioRecord getMicAudioRecorder()
    {
        try {
            int v0_6 = Math.max(android.media.AudioRecord.getMinBufferSize(this.mSamplesRate, this.mChannelConfig, this.mAudioFormat), 4096);
            this.mBufferSize = v0_6;
            int v0_7 = new byte[v0_6];
            this.mBuffer = v0_7;
            this.mFramePeriod = 160;
            String v1_2 = new android.media.AudioRecord(1, this.mSamplesRate, this.mChannelConfig, this.mAudioFormat, this.mBufferSize);
        } catch (int v0_3) {
            com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("getMicAudioRecorder caught > ").append(v0_3.toString()).toString(), v0_3);
            return 0;
        }
        if (v1_2.getState() == 0) {
            v1_2.release();
            return 0;
        } else {
            return v1_2;
        }
    }

    private void initCapture()
    {
        new Thread(new com.yunke.oppo.voip.Recorder$$ExternalSyntheticLambda0(this)).start();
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
            com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("read audio record data exception: ").append(v0_2.getMessage()).toString());
        }
        return;
    }

    private void readData()
    {
        try {
            StringBuilder v3_6 = this.mBuffer;
            StringBuilder v2_3 = this.mAudioRecord.read(v3_6, 0, v3_6.length);
        } catch (String v1_7) {
            com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("read audio record data exception: ").append(v1_7.getMessage()).toString());
            return;
        }
        if (v2_3 <= null) {
            if (v2_3 < null) {
                com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("read audio record data error: ").append(v2_3).toString());
            }
            return;
        } else {
            StringBuilder v3_2 = this.mBuffer;
            String v1_4 = new com.yunke.oppo.voip.DataBean(v3_2, v3_2.length);
            if (com.yunke.oppo.voip.MiMp3Recorder.getInstance().getRecordFile() != null) {
                com.yunke.oppo.voip.MiMp3Recorder.getInstance().enQueueRight(v1_4);
            }
            this.payloadSize = (this.payloadSize + v2_3);
            return;
        }
    }

    public int getRecordState()
    {
        return this.mState;
    }

    public void initRecord()
    {
        this.mAudioRecord = this.getMicAudioRecorder();
        this.readyRecord();
        return;
    }

    public void pareaReord()
    {
        try {
            if (this.mState == 0) {
                if (this.mAudioRecord.getState() != 1) {
                    com.elvishew.xlog.XLog$Log.e("Recorder", "prepare() method called on uninitialized recorder");
                    this.mState = 4;
                    return;
                } else {
                    this.mState = 1;
                    this.initCapture();
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("prepare() method called on illegal mState State:").append(this.mState).toString());
                this.stopRecord();
                this.mState = 4;
                return;
            }
        } catch (String v1_5) {
            if (v1_5.getMessage() == null) {
                com.elvishew.xlog.XLog$Log.e("Recorder", "Unknown error occured in prepare()");
            } else {
                com.elvishew.xlog.XLog$Log.e("Recorder", v1_5.getMessage());
            }
            this.mState = 4;
            return;
        }
    }

    public void readyRecord()
    {
        if (this.mAudioRecord != null) {
            this.mState = 0;
            com.elvishew.xlog.XLog$Log.d("Recorder", "initRecord state change to INITIALIZING");
            this.pareaReord();
        }
        return;
    }

    public void startRecord()
    {
        try {
            int v0_0 = this.mAudioRecord;
        } catch (int v0_2) {
            com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("startRecord exception: ").append(v0_2.getMessage()).toString());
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
            com.elvishew.xlog.XLog$Log.e("Recorder", new StringBuilder("stopRecord error: ").append(v0_6.getMessage()).toString());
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
