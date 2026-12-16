package java.security.spec;

import java.math.BigInteger;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class EdECPoint {
    private final boolean xOdd;
    private final BigInteger y;

    public EdECPoint(boolean xOdd, BigInteger y) {
        Objects.requireNonNull(y, "y must not be null");
        this.xOdd = xOdd;
        this.y = y;
    }

    public boolean isXOdd() {
        return this.xOdd;
    }

    public BigInteger getY() {
        return this.y;
    }
}
