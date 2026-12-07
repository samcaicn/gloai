package com.yunke.whats4b.mydbcall;
public class AudioInterceptBuffer {
    public static final int RECORD_BUFFER_TYPE_BYTE = 1;
    public static final int RECORD_BUFFER_TYPE_DIRECT = 4;
    public static final int RECORD_BUFFER_TYPE_FLOAT = 3;
    public static final int RECORD_BUFFER_TYPE_SHORT = 2;
    private byte[] mAudioData;
    private int mSize;
    private int mType;

    AudioInterceptBuffer(int p2, int p3, byte[] p4)
    {
        this.mAudioData = 0;
        this.mType = 1;
        this.copyAudioData(p2, p3, p4);
        return;
    }

    AudioInterceptBuffer(int p2, int p3, float[] p4)
    {
        this.mAudioData = 0;
        this.mType = 3;
        this.copyAudioData(p2, p3, p4);
        return;
    }

    AudioInterceptBuffer(int p2, int p3, short[] p4)
    {
        this.mAudioData = 0;
        this.mType = 2;
        this.copyAudioData(p2, p3, p4);
        return;
    }

    AudioInterceptBuffer(int p2, java.nio.ByteBuffer p3)
    {
        this.mAudioData = 0;
        this.mType = 4;
        this.copyAudioData(p2, p3);
        return;
    }

    private void copyAudioData(int p3, int p4, byte[] p5)
    {
        int v4_1 = (p4 - p3);
        this.mSize = v4_1;
        byte[] v0 = new byte[v4_1];
        this.mAudioData = v0;
        System.arraycopy(p5, p3, v0, 0, v4_1);
        return;
    }

    private void copyAudioData(int p3, int p4, float[] p5)
    {
        java.nio.ByteOrder v4_1 = (p4 - p3);
        float[] v0 = new float[v4_1];
        System.arraycopy(p5, p3, v0, 0, v4_1);
        java.nio.ByteOrder v4_4 = ((v4_1 * 32) / 8);
        this.mSize = v4_4;
        java.nio.FloatBuffer v3_4 = new byte[v4_4];
        this.mAudioData = v3_4;
        java.nio.ByteBuffer.wrap(v3_4).order(java.nio.ByteOrder.LITTLE_ENDIAN).asFloatBuffer().put(v0);
        return;
    }

    private void copyAudioData(int p3, int p4, short[] p5)
    {
        java.nio.ByteOrder v4_1 = (p4 - p3);
        short[] v0 = new short[v4_1];
        System.arraycopy(p5, p3, v0, 0, v4_1);
        java.nio.ByteOrder v4_4 = ((v4_1 * 16) / 8);
        this.mSize = v4_4;
        java.nio.ShortBuffer v3_4 = new byte[v4_4];
        this.mAudioData = v3_4;
        java.nio.ByteBuffer.wrap(v3_4).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(v0);
        return;
    }

    private void copyAudioData(int p3, java.nio.ByteBuffer p4)
    {
        this.mSize = p3;
        byte[] v3_1 = new byte[p3];
        this.mAudioData = v3_1;
        System.arraycopy(p4.array(), 0, this.mAudioData, 0, this.mSize);
        return;
    }

    byte[] getAudioData()
    {
        return this.mAudioData;
    }

    int getSize()
    {
        return this.mSize;
    }

    void setAudioData(byte[] p3, int p4)
    {
        if ((p3 != null) && (p3.length > 0)) {
            if ((p4 <= 0) || (p4 > p3.length)) {
                p4 = p3.length;
            }
            System.arraycopy(p3, 0, this.mAudioData, 0, p4);
            this.mSize = p4;
        }
        return;
    }
}
