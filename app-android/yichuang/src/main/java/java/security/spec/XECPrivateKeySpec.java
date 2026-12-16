package java.security.spec;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class XECPrivateKeySpec implements KeySpec {
    private final AlgorithmParameterSpec params;
    private final byte[] scalar;

    public XECPrivateKeySpec(AlgorithmParameterSpec params, byte[] scalar) {
        Objects.requireNonNull(params, "params must not be null");
        Objects.requireNonNull(scalar, "scalar must not be null");
        this.params = params;
        this.scalar = (byte[]) scalar.clone();
    }

    public AlgorithmParameterSpec getParams() {
        return this.params;
    }

    public byte[] getScalar() {
        return (byte[]) this.scalar.clone();
    }
}
