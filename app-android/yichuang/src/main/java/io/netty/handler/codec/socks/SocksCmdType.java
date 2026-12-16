package io.netty.handler.codec.socks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksCmdType {
    CONNECT((byte) 1),
    BIND((byte) 2),
    UDP((byte) 3),
    UNKNOWN((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81854b;

    SocksCmdType(byte b2) {
        this.f81854b = b2;
    }

    @Deprecated
    public static SocksCmdType fromByte(byte b2) {
        return valueOf(b2);
    }

    public static SocksCmdType valueOf(byte b2) {
        for (SocksCmdType socksCmdType : values()) {
            if (socksCmdType.f81854b == b2) {
                return socksCmdType;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f81854b;
    }
}
