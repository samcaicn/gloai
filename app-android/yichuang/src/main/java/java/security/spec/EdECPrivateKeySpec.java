package java.security.spec;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class EdECPrivateKeySpec implements KeySpec {
    private final byte[] bytes;
    private final NamedParameterSpec params;

    public EdECPrivateKeySpec(NamedParameterSpec params, byte[] bytes) {
        Objects.requireNonNull(params, "params must not be null");
        Objects.requireNonNull(bytes, "bytes must not be null");
        this.params = params;
        this.bytes = (byte[]) bytes.clone();
    }

    public NamedParameterSpec getParams() {
        return this.params;
    }

    public byte[] getBytes() {
        return (byte[]) this.bytes.clone();
    }
}
