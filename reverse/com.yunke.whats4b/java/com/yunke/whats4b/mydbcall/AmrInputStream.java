package com.yunke.whats4b.mydbcall;
public final class AmrInputStream extends java.io.InputStream {
    private static final int BYTE_PER_SAMPLE = 2;
    private static final boolean IS_ENABLE_BYTE_TO_BIGENDED = False;
    private static final boolean IS_ENABLE_DOWNSAMPLE = True;
    private static final int SAMPLES_PER_FRAME = 160;
    private static final int SAMPLES_PER_FRAME_16K = 320;
    private static final String TAG = "AmrInputStream";
    private com.yunke.whats4b.mydbcall.AmrEncoder mAmrEncode;
    private final byte[] mBuf;
    private int mBufIn;
    private int mBufOut;
    private com.yunke.whats4b.mydbcall.AmrEncoder$Mode mEncodeMode;
    private long mGae;
    private java.io.InputStream mInputStream;
    private long mInputStreamReadTotalLen;
    private byte[] mOneByte;

    public AmrInputStream(java.io.InputStream p3)
    {
        this.mInputStreamReadTotalLen = 0;
        com.yunke.whats4b.mydbcall.AmrEncoder$Mode v0_5 = new byte[320];
        this.mBuf = v0_5;
        this.mBufIn = 0;
        this.mBufOut = 0;
        com.yunke.whats4b.mydbcall.AmrEncoder$Mode v0_1 = new byte[1];
        this.mOneByte = v0_1;
        this.mAmrEncode = 0;
        this.mEncodeMode = com.yunke.whats4b.mydbcall.AmrEncoder$Mode.MR122;
        this.mInputStream = p3;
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

    private void clearBuffer(byte[] p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = this.mBuf.length;
        }
        int v1 = 0;
        while (v1 < v4_1) {
            this.mBuf[v1] = 0;
            v1++;
        }
        return;
    }

    private void copyBytesToShorts(byte[] p5, short[] p6, int p7)
    {
        int v0 = 0;
        int v1 = 0;
        while (v0 < p7) {
            short v2_4 = (v0 + 1);
            if (v2_4 >= p7) {
                p6[v1] = ((short) p5[v0]);
                break;
            } else {
                p6[v1] = ((short) ((p5[v2_4] << 8) | p5[v0]));
                v1++;
                v0 += 2;
            }
        }
        return;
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

    private int readDownSample()
    {
        String v1_0 = new byte[640];
        int v3_0 = 0;
        while (v3_0 < 640) {
            try {
                int v5_1 = this.mInputStream.read(v1_0, v3_0, (640 - v3_0));
            } catch (Exception v0_3) {
                com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr read down sample caught exception -> ", v0_3);
                return -1;
            }
            if (v5_1 != -1) {
                this.mInputStreamReadTotalLen = (this.mInputStreamReadTotalLen + ((long) v5_1));
                v3_0 += v5_1;
            } else {
                return -1;
            }
        }
        String v1_2 = this.mBuf;
        System.arraycopy(this.downSample(v1_0), 0, v1_2, 0, v1_2.length);
        return this.mBuf.length;
    }

    public void close()
    {
        try {
            com.yunke.whats4b.mydbcall.AmrEncoder v4_3 = this.mInputStream;
        } catch (com.yunke.whats4b.mydbcall.AmrEncoder v4_4) {
            com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr close caught exception -> ", v4_4);
            this.mInputStream = 0;
            try {
                if (this.mAmrEncode == null) {
                    this.mAmrEncode = 0;
                    return;
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", "AmrInputStream.close: release encoder.");
                    this.mAmrEncode.release();
                    this.mAmrEncode = 0;
                }
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_4) {
                com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr release amr encode caught exception -> ", v0_4);
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_5) {
                this.mAmrEncode = 0;
                throw v0_5;
            }
            this.mInputStream = 0;
            try {
                if (this.mAmrEncode == null) {
                } else {
                    com.yunke.util.YunkeLog.v("MyDBCall", "AmrInputStream.close: release encoder.");
                    this.mAmrEncode.release();
                    this.mAmrEncode = 0;
                }
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_8) {
                com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr release amr encode caught exception -> ", v0_8);
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_9) {
                this.mAmrEncode = 0;
                throw v0_9;
            }
        } catch (com.yunke.whats4b.mydbcall.AmrEncoder v4_0) {
            this.mInputStream = 0;
            try {
                if (this.mAmrEncode != null) {
                    com.yunke.util.YunkeLog.v("MyDBCall", "AmrInputStream.close: release encoder.");
                    this.mAmrEncode.release();
                    this.mAmrEncode = 0;
                }
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_2) {
                com.yunke.util.YunkeLog.e("MyDBCall", "pcm -> amr release amr encode caught exception -> ", v0_2);
            } catch (com.yunke.whats4b.mydbcall.AmrEncoder v0_3) {
                this.mAmrEncode = 0;
                throw v0_3;
            }
            this.mAmrEncode = 0;
            throw v4_0;
        }
        if (v4_3 != null) {
            v4_3.close();
        }
    }

    protected void finalize()
    {
        if (this.mAmrEncode != null) {
            com.yunke.util.YunkeLog.v("MyDBCall", "AmrInputStream.finalize: release encoder.");
            this.mAmrEncode.release();
        }
        return;
    }

    public long getReadSourceTotalSize()
    {
        return this.mInputStreamReadTotalLen;
    }

    public int read()
    {
        int v0_2;
        if (this.read(this.mOneByte, 0, 1) != 1) {
            v0_2 = -1;
        } else {
            v0_2 = (this.mOneByte[0] & 255);
        }
        return v0_2;
    }

    public int read(byte[] p3)
    {
        return this.read(p3, 0, p3.length);
    }

    public int read(byte[] p5, int p6, int p7)
    {
        if (this.mAmrEncode == null) {
            throw new IllegalStateException("not open");
        } else {
            if (this.mBufOut >= this.mBufIn) {
                this.mBufOut = 0;
                this.mBufIn = 0;
                int v1_0 = this.readDownSample();
                if (v1_0 >= 0) {
                    int v1_1 = this.mBuf;
                    byte[] v2_1 = new byte[v1_1.length];
                    System.arraycopy(v1_1, 0, v2_1, 0, v1_1.length);
                    this.clearBuffer(this.mBuf);
                    this.mBufIn = this.mAmrEncode.encode(this.mEncodeMode.ordinal(), v2_1, this.mBuf);
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("pcm -> amr read down sample error. ").append(v1_0).toString());
                    return v1_0;
                }
            }
            byte[] v0_4 = this.mBufIn;
            int v1_4 = this.mBufOut;
            if (p7 > (v0_4 - v1_4)) {
                p7 = (v0_4 - v1_4);
            }
            System.arraycopy(this.mBuf, v1_4, p5, p6, p7);
            this.mBufOut = (this.mBufOut + p7);
            return p7;
        }
    }
}
