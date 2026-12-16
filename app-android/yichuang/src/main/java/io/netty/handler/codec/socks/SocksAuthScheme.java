package io.netty.handler.codec.socks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksAuthScheme {
    NO_AUTH((byte) 0),
    AUTH_GSSAPI((byte) 1),
    AUTH_PASSWORD((byte) 2),
    UNKNOWN((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81851b;

    SocksAuthScheme(byte b2) {
        this.f81851b = b2;
    }

    @Deprecated
    public static SocksAuthScheme fromByte(byte b2) {
        return valueOf(b2);
    }

    public static SocksAuthScheme valueOf(byte b2) {
        for (SocksAuthScheme socksAuthScheme : values()) {
            if (socksAuthScheme.f81851b == b2) {
                return socksAuthScheme;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f81851b;
    }
}
