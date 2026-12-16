package android.adservices.topics;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class EncryptedTopic {
    private final byte[] mEncapsulatedKey;
    private final byte[] mEncryptedTopic;
    private final String mKeyIdentifier;

    public EncryptedTopic(byte[] encryptedTopic, String keyIdentifier, byte[] encapsulatedKey) {
        this.mEncryptedTopic = (byte[]) Objects.requireNonNull(encryptedTopic);
        this.mKeyIdentifier = (String) Objects.requireNonNull(keyIdentifier);
        this.mEncapsulatedKey = (byte[]) Objects.requireNonNull(encapsulatedKey);
    }

    public byte[] getEncryptedTopic() {
        return this.mEncryptedTopic;
    }

    public String getKeyIdentifier() {
        return this.mKeyIdentifier;
    }

    public byte[] getEncapsulatedKey() {
        return this.mEncapsulatedKey;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof EncryptedTopic)) {
            return false;
        }
        EncryptedTopic encryptedTopic = (EncryptedTopic) object;
        return Arrays.equals(getEncryptedTopic(), encryptedTopic.getEncryptedTopic()) && getKeyIdentifier().equals(encryptedTopic.getKeyIdentifier()) && Arrays.equals(getEncapsulatedKey(), encryptedTopic.getEncapsulatedKey());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(getEncryptedTopic())), getKeyIdentifier(), Integer.valueOf(Arrays.hashCode(getEncapsulatedKey())));
    }

    public String toString() {
        return "EncryptedTopic{mEncryptedTopic=" + Arrays.toString(this.mEncryptedTopic) + ", mKeyIdentifier=" + this.mKeyIdentifier + ", mEncapsulatedKey=" + Arrays.toString(this.mEncapsulatedKey) + '}';
    }
}
