package io.netty.handler.codec.socks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksAddressType {
    IPv4((byte) 1),
    DOMAIN((byte) 3),
    IPv6((byte) 4),
    UNKNOWN((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81850b;

    SocksAddressType(byte b2) {
        this.f81850b = b2;
    }

    @Deprecated
    public static SocksAddressType fromByte(byte b2) {
        return valueOf(b2);
    }

    public static SocksAddressType valueOf(byte b2) {
        for (SocksAddressType socksAddressType : values()) {
            if (socksAddressType.f81850b == b2) {
                return socksAddressType;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f81850b;
    }
}
