package io.netty.handler.codec.socksx;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81857b;

    SocksVersion(byte b2) {
        this.f81857b = b2;
    }

    public static SocksVersion valueOf(byte b2) {
        SocksVersion socksVersion = SOCKS4a;
        if (b2 == socksVersion.byteValue()) {
            return socksVersion;
        }
        SocksVersion socksVersion2 = SOCKS5;
        return b2 == socksVersion2.byteValue() ? socksVersion2 : UNKNOWN;
    }

    public byte byteValue() {
        return this.f81857b;
    }
}
