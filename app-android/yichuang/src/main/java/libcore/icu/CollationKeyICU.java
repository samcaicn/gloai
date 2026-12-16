package libcore.icu;

import java.text.CollationKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class CollationKeyICU extends CollationKey {
    private final android.icu.text.CollationKey key;

    public CollationKeyICU(String source, android.icu.text.CollationKey key) {
        super(source);
        this.key = key;
    }

    @Override // java.lang.Comparable
    public int compareTo(CollationKey other) {
        android.icu.text.CollationKey otherKey;
        if (other instanceof CollationKeyICU) {
            otherKey = ((CollationKeyICU) other).key;
        } else {
            otherKey = new android.icu.text.CollationKey(other.getSourceString(), other.toByteArray());
        }
        return this.key.compareTo(otherKey);
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        return (object instanceof CollationKey) && compareTo((CollationKey) object) == 0;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    @Override // java.text.CollationKey
    public byte[] toByteArray() {
        return this.key.toByteArray();
    }
}
