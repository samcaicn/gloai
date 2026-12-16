package io.netty.handler.codec.socks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum SocksCmdStatus {
    SUCCESS((byte) 0),
    FAILURE((byte) 1),
    FORBIDDEN((byte) 2),
    NETWORK_UNREACHABLE((byte) 3),
    HOST_UNREACHABLE((byte) 4),
    REFUSED((byte) 5),
    TTL_EXPIRED((byte) 6),
    COMMAND_NOT_SUPPORTED((byte) 7),
    ADDRESS_NOT_SUPPORTED((byte) 8),
    UNASSIGNED((byte) -1);


    /* renamed from: b, reason: collision with root package name */
    private final byte f81853b;

    SocksCmdStatus(byte b2) {
        this.f81853b = b2;
    }

    @Deprecated
    public static SocksCmdStatus fromByte(byte b2) {
        return valueOf(b2);
    }

    public static SocksCmdStatus valueOf(byte b2) {
        for (SocksCmdStatus socksCmdStatus : values()) {
            if (socksCmdStatus.f81853b == b2) {
                return socksCmdStatus;
            }
        }
        return UNASSIGNED;
    }

    public byte byteValue() {
        return this.f81853b;
    }
}
