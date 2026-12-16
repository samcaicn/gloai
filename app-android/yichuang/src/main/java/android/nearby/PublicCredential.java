package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PublicCredential extends PresenceCredential implements Parcelable {
    public static final Parcelable.Creator<PublicCredential> CREATOR = new Parcelable.Creator<PublicCredential>() { // from class: android.nearby.PublicCredential.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicCredential createFromParcel(Parcel in) {
            in.readInt();
            return PublicCredential.createFromParcelBody(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicCredential[] newArray(int size) {
            return new PublicCredential[size];
        }
    };
    private final byte[] mEncryptedMetadata;
    private final byte[] mEncryptedMetadataKeyTag;
    private final byte[] mPublicKey;

    private PublicCredential(int identityType, byte[] secretId, byte[] authenticityKey, List<CredentialElement> credentialElements, byte[] publicKey, byte[] encryptedMetadata, byte[] metadataEncryptionKeyTag) {
        super(1, identityType, secretId, authenticityKey, credentialElements);
        this.mPublicKey = publicKey;
        this.mEncryptedMetadata = encryptedMetadata;
        this.mEncryptedMetadataKeyTag = metadataEncryptionKeyTag;
    }

    private PublicCredential(Parcel in) {
        super(1, in);
        this.mPublicKey = new byte[in.readInt()];
        in.readByteArray(this.mPublicKey);
        this.mEncryptedMetadata = new byte[in.readInt()];
        in.readByteArray(this.mEncryptedMetadata);
        this.mEncryptedMetadataKeyTag = new byte[in.readInt()];
        in.readByteArray(this.mEncryptedMetadataKeyTag);
    }

    static PublicCredential createFromParcelBody(Parcel in) {
        return new PublicCredential(in);
    }

    public byte[] getPublicKey() {
        return this.mPublicKey;
    }

    public byte[] getEncryptedMetadata() {
        return this.mEncryptedMetadata;
    }

    public byte[] getEncryptedMetadataKeyTag() {
        return this.mEncryptedMetadataKeyTag;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.nearby.PresenceCredential
    public boolean equals(Object obj) {
        if (!(obj instanceof PublicCredential)) {
            return false;
        }
        PublicCredential that = (PublicCredential) obj;
        return super.equals(obj) && Arrays.equals(this.mPublicKey, that.mPublicKey) && Arrays.equals(this.mEncryptedMetadata, that.mEncryptedMetadata) && Arrays.equals(this.mEncryptedMetadataKeyTag, that.mEncryptedMetadataKeyTag);
    }

    @Override // android.nearby.PresenceCredential
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(Arrays.hashCode(this.mPublicKey)), Integer.valueOf(Arrays.hashCode(this.mEncryptedMetadata)), Integer.valueOf(Arrays.hashCode(this.mEncryptedMetadataKeyTag)));
    }

    @Override // android.nearby.PresenceCredential, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.mPublicKey.length);
        dest.writeByteArray(this.mPublicKey);
        dest.writeInt(this.mEncryptedMetadata.length);
        dest.writeByteArray(this.mEncryptedMetadata);
        dest.writeInt(this.mEncryptedMetadataKeyTag.length);
        dest.writeByteArray(this.mEncryptedMetadataKeyTag);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private final byte[] mAuthenticityKey;
        private final List<CredentialElement> mCredentialElements;
        private final byte[] mEncryptedMetadata;
        private final byte[] mEncryptedMetadataKeyTag;
        private int mIdentityType;
        private final byte[] mPublicKey;
        private final byte[] mSecretId;

        public Builder(byte[] secretId, byte[] authenticityKey, byte[] publicKey, byte[] encryptedMetadata, byte[] encryptedMetadataKeyTag) {
            Preconditions.checkState(secretId != null && secretId.length > 0, "secret id cannot be empty");
            Preconditions.checkState(authenticityKey != null && authenticityKey.length > 0, "authenticity key cannot be empty");
            Preconditions.checkState(publicKey != null && publicKey.length > 0, "publicKey cannot be empty");
            Preconditions.checkState(encryptedMetadata != null && encryptedMetadata.length > 0, "encryptedMetadata cannot be empty");
            Preconditions.checkState(encryptedMetadataKeyTag != null && encryptedMetadataKeyTag.length > 0, "encryptedMetadataKeyTag cannot be empty");
            this.mSecretId = secretId;
            this.mAuthenticityKey = authenticityKey;
            this.mPublicKey = publicKey;
            this.mEncryptedMetadata = encryptedMetadata;
            this.mEncryptedMetadataKeyTag = encryptedMetadataKeyTag;
            this.mCredentialElements = new ArrayList();
        }

        public Builder setIdentityType(int identityType) {
            this.mIdentityType = identityType;
            return this;
        }

        public Builder addCredentialElement(CredentialElement credentialElement) {
            Objects.requireNonNull(credentialElement);
            this.mCredentialElements.add(credentialElement);
            return this;
        }

        public PublicCredential build() {
            return new PublicCredential(this.mIdentityType, this.mSecretId, this.mAuthenticityKey, this.mCredentialElements, this.mPublicKey, this.mEncryptedMetadata, this.mEncryptedMetadataKeyTag);
        }
    }
}
