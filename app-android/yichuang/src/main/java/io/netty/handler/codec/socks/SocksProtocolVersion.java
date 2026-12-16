package io.netty.handler.codec.socks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksProtocolVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81855b;

    SocksProtocolVersion(byte b2) {
        this.f81855b = b2;
    }

    @Deprecated
    public static SocksProtocolVersion fromByte(byte b2) {
        return valueOf(b2);
    }

    public static SocksProtocolVersion valueOf(byte b2) {
        for (SocksProtocolVersion socksProtocolVersion : values()) {
            if (socksProtocolVersion.f81855b == b2) {
                return socksProtocolVersion;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f81855b;
    }
}
