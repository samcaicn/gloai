package java.security.spec;

import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class EncodedKeySpec implements KeySpec {
    private String algorithmName;
    private byte[] encodedKey;

    public abstract String getFormat();

    public EncodedKeySpec(byte[] encodedKey) {
        this.encodedKey = (byte[]) encodedKey.clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EncodedKeySpec(byte[] encodedKey, String algorithm) {
        if (algorithm == null) {
            throw new NullPointerException("algorithm name may not be null");
        }
        if (algorithm.isEmpty()) {
            throw new IllegalArgumentException("algorithm name may not be empty");
        }
        this.encodedKey = (byte[]) encodedKey.clone();
        this.algorithmName = algorithm;
    }

    public String getAlgorithm() {
        return this.algorithmName;
    }

    public byte[] getEncoded() {
        return (byte[]) this.encodedKey.clone();
    }

    void clear() {
        Arrays.fill(this.encodedKey, (byte) 0);
    }
}
