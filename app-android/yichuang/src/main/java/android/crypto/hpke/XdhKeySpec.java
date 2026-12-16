package android.crypto.hpke;

import java.security.spec.EncodedKeySpec;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class XdhKeySpec extends EncodedKeySpec {
    public XdhKeySpec(byte[] encoded) {
        super(encoded);
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "raw";
    }

    public byte[] getKey() {
        return getEncoded();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EncodedKeySpec)) {
            return false;
        }
        EncodedKeySpec that = (EncodedKeySpec) o;
        return getFormat().equals(that.getFormat()) && Arrays.equals(getEncoded(), that.getEncoded());
    }

    public int hashCode() {
        return Objects.hash(getFormat(), Integer.valueOf(Arrays.hashCode(getEncoded())));
    }
}
