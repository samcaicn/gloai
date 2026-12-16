package io.netty.handler.codec.haproxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public enum HAProxyCommand {
    LOCAL((byte) 0),
    PROXY((byte) 1);

    private static final byte COMMAND_MASK = 15;
    private final byte byteValue;

    HAProxyCommand(byte b) {
        this.byteValue = b;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public static HAProxyCommand valueOf(byte b) {
        int i2 = b & 15;
        byte b2 = (byte) i2;
        if (b2 == 0) {
            return LOCAL;
        }
        if (b2 == 1) {
            return PROXY;
        }
        throw new IllegalArgumentException("unknown command: " + i2);
    }
}
