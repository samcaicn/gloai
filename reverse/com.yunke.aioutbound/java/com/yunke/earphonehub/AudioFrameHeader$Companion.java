package com.yunke.earphonehub;
public final class AudioFrameHeader$Companion {

    private AudioFrameHeader$Companion()
    {
        return;
    }

    public synthetic AudioFrameHeader$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.earphonehub.AudioFrameHeader parse$default(com.yunke.earphonehub.AudioFrameHeader$Companion p0, byte[] p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.parse(p1, p2);
    }

    public final com.yunke.earphonehub.AudioFrameHeader endMarker(int p13, long p14, int p16, int p17)
    {
        return new com.yunke.earphonehub.AudioFrameHeader(4, p13, p14, 0, p16, 0, 0, p17, 40, 0);
    }

    public final com.yunke.earphonehub.AudioFrameHeader parse(byte[] p2, int p3)
    {
        p2.getClass();
        java.nio.ByteBuffer v2_1 = java.nio.ByteBuffer.wrap(p2, p3, (p2.length - p3));
        v2_1.getClass();
        return this.readFrom(v2_1);
    }

    public final com.yunke.earphonehub.AudioFrameHeader readFrom(java.nio.ByteBuffer p15)
    {
        p15.getClass();
        if (p15.remaining() < 24) {
            br2.f(ee.f(p15.remaining(), "帧头不足 24 字节："));
            return 0;
        } else {
            java.nio.ByteOrder v1_0 = p15.order();
            p15.order(java.nio.ByteOrder.LITTLE_ENDIAN);
            try {
                StringBuilder v2_2 = (p15.getShort() & 65535);
            } catch (IllegalArgumentException v0_7) {
                String v14_10 = v0_7;
                p15.order(v1_0);
                throw v14_10;
            }
            if (v2_2 != 18501) {
                String v14_5 = Integer.toString(v2_2, kotlin.text.CharsKt.checkRadix(16));
                v14_5.getClass();
                StringBuilder v2_4 = new StringBuilder("魔数错误：0x");
                v2_4.append(v14_5);
                throw new IllegalArgumentException(v2_4.toString().toString());
            } else {
                IllegalArgumentException v0_4 = (p15.get() & 255);
                if (v0_4 < 1) {
                    StringBuilder v2_7 = new StringBuilder("版本错误：");
                    v2_7.append(v0_4);
                    throw new IllegalArgumentException(v2_7.toString().toString());
                } else {
                    com.yunke.earphonehub.AudioFrameHeader v4_2 = new com.yunke.earphonehub.AudioFrameHeader((p15.get() & 255), p15.getInt(), p15.getLong(), (p15.get() & 255), (p15.get() & 255), (p15.getShort() & 65535), (p15.getShort() & 65535), (p15.getShort() & 65535));
                    p15.order(v1_0);
                    return v4_2;
                }
            }
        }
    }
}
