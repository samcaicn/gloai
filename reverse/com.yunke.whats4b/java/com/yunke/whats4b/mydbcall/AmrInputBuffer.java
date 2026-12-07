package com.yunke.whats4b.mydbcall;
public final class AmrInputBuffer {
    private static final int BYTE_PER_SAMPLE = 2;
    private static final boolean IS_ENABLE_BYTE_TO_BIGENDED = False;
    private static final boolean IS_ENABLE_DOWNSAMPLE = True;
    private static final int SAMPLES_PER_FRAME = 160;
    private static final int SAMPLES_PER_FRAME_16K = 320;
    private static final String TAG = "AmrInputBuffer";
    private com.yunke.whats4b.mydbcall.AmrEncoder mAmrEncode;

    public AmrInputBuffer()
    {
        this.mAmrEncode = 0;
        this.mAmrEncode = new com.yunke.whats4b.mydbcall.AmrEncoder();
        return;
    }

    private byte[] bytesLSB2MSB(byte[] p6)
    {
        int v0 = p6.length;
        byte[] v1 = new byte[v0];
        int v2 = 0;
        while (v2 < v0) {
            byte v3_0 = (v2 + 1);
            if (v3_0 >= v0) {
                v1[v2] = p6[v2];
            } else {
                v1[v2] = p6[v3_0];
                v1[v3_0] = p6[v2];
            }
            v2 += 2;
        }
        return v1;
    }

    private byte[] downSample(byte[] p8)
    {
        int v0 = p8.length;
        int v1 = (v0 / 2);
        byte[] v2 = new byte[v1];
        int v3 = 0;
        int v4 = 0;
        while ((v3 < v0) && (v4 < v1)) {
            byte v5_2 = (v3 + 1);
            if (v5_2 >= v0) {
                v2[v4] = p8[v3];
            } else {
                v2[v4] = p8[v3];
                int v6_1 = (v4 + 1);
                if (v6_1 < v1) {
                    v2[v6_1] = p8[v5_2];
                }
            }
            v3 += 4;
            v4 += 2;
        }
        return v2;
    }

    private byte[] readDownSample(byte[] p1)
    {
        return this.downSample(p1);
    }

    protected void finalize()
    {
        com.yunke.whats4b.mydbcall.AmrEncoder v0 = this.mAmrEncode;
        if (v0 != null) {
            v0.release();
        }
        return;
    }

    public int read(byte[] p1, int p2, int p3, byte[] p4)
    {
        if (this.mAmrEncode == null) {
            throw new IllegalStateException("not open");
        } else {
            int v1_6 = this.readDownSample(p1);
            if (v1_6 != 0) {
                return this.mAmrEncode.encode(com.yunke.whats4b.mydbcall.AmrEncoder$Mode.MR122.ordinal(), v1_6, p4);
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr read down sample error. ");
                return -1;
            }
        }
    }
}
