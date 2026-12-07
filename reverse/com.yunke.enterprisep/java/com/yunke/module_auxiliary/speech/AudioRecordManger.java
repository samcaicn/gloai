package com.yunke.module_auxiliary.speech;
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

    public final void initAudio(int p9, int p10, int p11, int p12, int p13)
    {
        int v0_2;
        this.releaseRecord();
        int v0_1 = android.media.AudioRecord.getMinBufferSize(p11, p12, p13);
        this.bufferSize = v0_1;
        int v0_5 = new byte[(v0_1 * 2)];
        this.mByteArray = v0_5;
        int v0_6 = new android.media.AudioRecord;
        v0_6(p10, p11, p12, p13, this.bufferSize);
        this.mAudioRecord = v0_6;
        if (v0_6.getState() != 1) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if ((v0_2 == 0) && (p9 < 3)) {
            this.initAudio((p9 + 1), p10, p11, p12, p13);
        }
        return;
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
        android.media.AudioRecord v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "buffer");
        int v0_2 = this.mAudioRecord;
        if (v0_2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
            if (v0_2.getState() != 1) {
            }
        }
        int v0_1 = -1;
        if (v2_1 != null) {
            android.media.AudioRecord v2_0 = this.mAudioRecord;
            if (v2_0 != null) {
                v0_1 = v2_0.read(p4, 0, p5);
            }
            if (v0_1 > 0) {
                this.calculateMaxAmplitude(p4, v0_1);
            }
            return v0_1;
        } else {
            return -1;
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
        int v0_1;
        int v0_0 = this.mAudioRecord;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_0.getState());
        }
        return v0_1;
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
