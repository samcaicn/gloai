package com.yunke.whats4b.util;
public class WechatByteBufferUtil {
    private java.nio.ByteBuffer mqn;
    private boolean mqo;

    public WechatByteBufferUtil()
    {
        return;
    }

    public final int be(byte[] p6)
    {
        if ((p6 != null) && ((p6.length != 0) && ((p6[0] == 123) && (p6[(p6.length + -1)] == 125)))) {
            int v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        if (v3_2 == 0) {
            java.nio.ByteBuffer v6_1 = java.nio.ByteBuffer.wrap(p6);
            this.mqn = v6_1;
            v6_1.position(1);
            this.mqo = 0;
            return 0;
        } else {
            this.mqn = 0;
            return -1;
        }
    }

    public final void bmK()
    {
        if (this.mqo) {
            throw new Exception("Buffer For Build");
        } else {
            Exception v0_7 = this.mqn.getShort();
            if (v0_7 > 2048) {
                this.mqn = 0;
                throw new Exception("Buffer String Length Error");
            } else {
                if (v0_7 != null) {
                    java.nio.ByteBuffer v1_1 = this.mqn;
                    v1_1.position((v1_1.position() + v0_7));
                }
                return;
            }
        }
    }

    public final boolean bmL()
    {
        int v1_2 = 1;
        if ((this.mqn.limit() - this.mqn.position()) > 1) {
            v1_2 = 0;
        }
        return v1_2;
    }

    public final byte[] getBuffer()
    {
        if (this.mqo) {
            throw new Exception("Buffer For Build");
        } else {
            byte[] v0_8 = this.mqn.getShort();
            if (v0_8 > 2048) {
                this.mqn = 0;
                throw new Exception("Buffer String Length Error");
            } else {
                if (v0_8 != null) {
                    byte[] v2 = new byte[v0_8];
                    this.mqn.get(v2, 0, v0_8);
                    return v2;
                } else {
                    byte[] v0_5 = new byte[0];
                    return v0_5;
                }
            }
        }
    }

    public final int getInt()
    {
        if (this.mqo) {
            throw new Exception("Buffer For Build");
        } else {
            return this.mqn.getInt();
        }
    }

    public final long getLong()
    {
        if (this.mqo) {
            throw new Exception("Buffer For Build");
        } else {
            return this.mqn.getLong();
        }
    }

    public final String getString()
    {
        if (this.mqo) {
            throw new Exception("Buffer For Build");
        } else {
            String v0_10 = this.mqn.getShort();
            if (v0_10 > 2048) {
                this.mqn = 0;
                throw new Exception("Buffer String Length Error");
            } else {
                if (v0_10 != null) {
                    byte[] v1_1 = new byte[v0_10];
                    this.mqn.get(v1_1, 0, v0_10);
                    return new String(v1_1, "UTF-8");
                } else {
                    return "";
                }
            }
        }
    }

    public final void tL(int p3)
    {
        java.nio.ByteBuffer v0 = this.mqn;
        v0.position((v0.position() + p3));
        return;
    }
}
