package com.yunke.auxiliary.speech;
public final class AudioRecordManger {
    private final String TAG;
    private int bufferSize;
    private android.media.AudioRecord mAudioRecord;
    private byte[] mByteArray;

    public AudioRecordManger()
    {
        this.TAG = "AudioRecordManger";
        return;
    }

    private final int calculateMaxAmplitude(byte[] p5, int p6)
    {
        int v0 = 0;
        int v1 = 0;
        while (v0 < (p6 - 1)) {
            int v2_1 = Math.abs(((p5[(v0 + 1)] << 8) | (p5[v0] & 255)));
            if (v2_1 > v1) {
                v1 = v2_1;
            }
            v0 += 2;
        }
        return v1;
    }

    public final byte[] getAudioData()
    {
        byte[] v0_0 = this.mByteArray;
        if (v0_0 == null) {
            v0_0 = new byte[1024];
        }
        return v0_0;
    }

    public final void initAudio(int p10, int p11, int p12, int p13, int p14)
    {
        this.releaseRecord();
        String v2_2 = android.media.AudioRecord.getMinBufferSize(p12, p13, p14);
        this.bufferSize = v2_2;
        String v2_7 = new byte[(v2_2 * 2)];
        this.mByteArray = v2_7;
        String v3_0 = new android.media.AudioRecord(p11, p12, p13, p14, this.bufferSize);
        this.mAudioRecord = v3_0;
        if (v3_0.getState() != 1) {
            android.util.Log.i(this.TAG, new StringBuilder("音频录音器初始化失败  重试次数: ").append(p10).toString());
            if (p10 >= 3) {
                android.util.Log.i(this.TAG, new StringBuilder("音频录音器初始化失败，超过最大重试次数 ").append(p10).append(" 次").toString());
                return;
            } else {
                this.initAudio((p10 + 1), p11, p12, p13, p14);
                return;
            }
        } else {
            android.util.Log.i(this.TAG, "音频录音器已初始化成功");
            return;
        }
    }

    public final int read()
    {
        int v0_0 = this.mByteArray;
        if (v0_0 == 0) {
            v0_0 = new byte[(this.bufferSize * 2)];
        }
        return this.read(v0_0, v0_0.length);
    }

    public final int read(byte[] p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "buffer");
        android.media.AudioRecord v0_2 = this.mAudioRecord;
        int v1_1 = -1;
        if ((v0_2 == null) || (v0_2.getState() != 1)) {
            android.util.Log.i(this.TAG, "读取录音数据  音频录音器未初始化");
            return -1;
        } else {
            android.media.AudioRecord v0_1 = this.mAudioRecord;
            if (v0_1 != null) {
                v1_1 = v0_1.read(p4, 0, p5);
            }
            if (v1_1 > 0) {
                if (this.calculateMaxAmplitude(p4, v1_1) <= 1000) {
                    android.util.Log.i(this.TAG, "读取录音数据  未检测到明显声音");
                } else {
                    android.util.Log.i(this.TAG, "读取录音数据  检测到有声音输入");
                    return v1_1;
                }
            }
            return v1_1;
        }
    }

    public final void releaseRecord()
    {
        int v0_0 = this.mAudioRecord;
        if ((v0_0 != 0) && (v0_0.getState() == 1)) {
            v0_0.stop();
            v0_0.release();
        }
        this.mAudioRecord = 0;
        return;
    }

    public final void startRecord()
    {
        android.media.AudioRecord v0 = this.mAudioRecord;
        if (v0 != null) {
            v0.startRecording();
        }
        return;
    }

    public final Integer state()
    {
        int v0_0 = this.mAudioRecord;
        if (v0_0 == 0) {
            return 0;
        } else {
            return Integer.valueOf(v0_0.getState());
        }
    }

    public final void stopRecord()
    {
        android.media.AudioRecord v0 = this.mAudioRecord;
        if (v0 != null) {
            v0.stop();
        }
        return;
    }
}
