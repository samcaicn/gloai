package com.yunke.earphonehub;
public final class AudioFrameHeader {
    public static final com.yunke.earphonehub.AudioFrameHeader$Companion Companion = None;
    public static final int FLAG_CALL_CONNECTED = 8;
    public static final int FLAG_DISCONTINUITY = 1;
    public static final int FLAG_DROPPED = 2;
    public static final int FLAG_END = 4;
    public static final int MAGIC = 18501;
    public static final int MAX_PAYLOAD = 65535;
    public static final int SIZE = 24;
    public static final int VERSION = 1;
    private final long arrivalMs;
    private final int channels;
    private final int flags;
    private final int format;
    private final int payloadLen;
    private final int reserved;
    private final int sampleRate;
    private final int seq;

    static AudioFrameHeader()
    {
        com.yunke.earphonehub.AudioFrameHeader.Companion = new com.yunke.earphonehub.AudioFrameHeader$Companion(0);
        return;
    }

    public AudioFrameHeader(int p1, int p2, long p3, int p5, int p6, int p7, int p8, int p9)
    {
        this.flags = p1;
        this.seq = p2;
        this.arrivalMs = p3;
        this.format = p5;
        this.channels = p6;
        this.sampleRate = p7;
        this.payloadLen = p8;
        this.reserved = p9;
        return;
    }

    public synthetic AudioFrameHeader(int p13, int p14, long p15, int p17, int p18, int p19, int p20, int p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        int v7;
        if ((p22 & 8) == 0) {
            v7 = p17;
        } else {
            v7 = 1;
        }
        int v9;
        if ((p22 & 32) == 0) {
            v9 = p19;
        } else {
            v9 = 16000;
        }
        int v11;
        if ((p22 & 128) == 0) {
            v11 = p21;
        } else {
            v11 = 0;
        }
        this(p13, p14, p15, v7, p18, v9, p20, v11);
        return;
    }

    public static synthetic com.yunke.earphonehub.AudioFrameHeader copy$default(com.yunke.earphonehub.AudioFrameHeader p0, int p1, int p2, long p3, int p5, int p6, int p7, int p8, int p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.flags;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.seq;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.arrivalMs;
        }
        if ((p10 & 8) != 0) {
            p5 = p0.format;
        }
        if ((p10 & 16) != 0) {
            p6 = p0.channels;
        }
        if ((p10 & 32) != 0) {
            p7 = p0.sampleRate;
        }
        if ((p10 & 64) != 0) {
            p8 = p0.payloadLen;
        }
        if ((p10 & 128) != 0) {
            p9 = p0.reserved;
        }
        return p0.copy(p1, p2, p3, p5, p6, p7, p8, p9);
    }

    public final int component1()
    {
        return this.flags;
    }

    public final int component2()
    {
        return this.seq;
    }

    public final long component3()
    {
        return this.arrivalMs;
    }

    public final int component4()
    {
        return this.format;
    }

    public final int component5()
    {
        return this.channels;
    }

    public final int component6()
    {
        return this.sampleRate;
    }

    public final int component7()
    {
        return this.payloadLen;
    }

    public final int component8()
    {
        return this.reserved;
    }

    public final com.yunke.earphonehub.AudioFrameHeader copy(int p1, int p2, long p3, int p5, int p6, int p7, int p8, int p9)
    {
        return new com.yunke.earphonehub.AudioFrameHeader(p1, p2, p3, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.earphonehub.AudioFrameHeader)) {
                if (this.flags == ((com.yunke.earphonehub.AudioFrameHeader) p8).flags) {
                    if (this.seq == ((com.yunke.earphonehub.AudioFrameHeader) p8).seq) {
                        if (this.arrivalMs == ((com.yunke.earphonehub.AudioFrameHeader) p8).arrivalMs) {
                            if (this.format == ((com.yunke.earphonehub.AudioFrameHeader) p8).format) {
                                if (this.channels == ((com.yunke.earphonehub.AudioFrameHeader) p8).channels) {
                                    if (this.sampleRate == ((com.yunke.earphonehub.AudioFrameHeader) p8).sampleRate) {
                                        if (this.payloadLen == ((com.yunke.earphonehub.AudioFrameHeader) p8).payloadLen) {
                                            if (this.reserved == ((com.yunke.earphonehub.AudioFrameHeader) p8).reserved) {
                                                return 1;
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getArrivalMs()
    {
        return this.arrivalMs;
    }

    public final int getChannelCount()
    {
        return Integer.bitCount(this.channels);
    }

    public final int getChannels()
    {
        return this.channels;
    }

    public final int getEndReason()
    {
        if (!this.isEnd()) {
            return 0;
        } else {
            return this.reserved;
        }
    }

    public final int getFlags()
    {
        return this.flags;
    }

    public final int getFormat()
    {
        return this.format;
    }

    public final boolean getHasDropped()
    {
        if ((this.flags & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int getPayloadLen()
    {
        return this.payloadLen;
    }

    public final int getReserved()
    {
        return this.reserved;
    }

    public final int getSampleRate()
    {
        return this.sampleRate;
    }

    public final int getSeq()
    {
        return this.seq;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.reserved) + s12.c(this.payloadLen, s12.c(this.sampleRate, s12.c(this.channels, s12.c(this.format, ee.b(s12.c(this.seq, (Integer.hashCode(this.flags) * 31), 31), 31, this.arrivalMs), 31), 31), 31), 31));
    }

    public final boolean isCallConnected()
    {
        if ((this.flags & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isDiscontinuity()
    {
        if ((this.flags & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isEnd()
    {
        if ((this.flags & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final byte[] toByteArray()
    {
        byte[] v0_1 = new byte[24];
        java.nio.ByteBuffer v1 = java.nio.ByteBuffer.wrap(v0_1);
        v1.getClass();
        this.writeTo(v1);
        return v0_1;
    }

    public String toString()
    {
        long v2 = this.arrivalMs;
        int v4 = this.format;
        int v5 = this.channels;
        int v6 = this.sampleRate;
        int v7 = this.payloadLen;
        String v11_3 = this.reserved;
        StringBuilder v0_1 = ee.o("AudioFrameHeader(flags=", this.flags, this.seq, ", seq=", ", arrivalMs=");
        v0_1.append(v2);
        v0_1.append(", format=");
        v0_1.append(v4);
        v0_1.append(", channels=");
        v0_1.append(v5);
        v0_1.append(", sampleRate=");
        v0_1.append(v6);
        v0_1.append(", payloadLen=");
        v0_1.append(v7);
        v0_1.append(", reserved=");
        v0_1.append(v11_3);
        v0_1.append(")");
        return v0_1.toString();
    }

    public final void writeTo(java.nio.ByteBuffer p4)
    {
        p4.getClass();
        java.nio.ByteOrder v0 = p4.order();
        p4.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        p4.putShort(18501);
        p4.put(1);
        p4.put(((byte) this.flags));
        p4.putInt(this.seq);
        p4.putLong(this.arrivalMs);
        p4.put(((byte) this.format));
        p4.put(((byte) this.channels));
        p4.putShort(((short) this.sampleRate));
        p4.putShort(((short) this.payloadLen));
        p4.putShort(((short) this.reserved));
        p4.order(v0);
        return;
    }
}
