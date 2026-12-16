package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PrivateCredential extends PresenceCredential implements Parcelable {
    public static final Parcelable.Creator<PrivateCredential> CREATOR = new Parcelable.Creator<PrivateCredential>() { // from class: android.nearby.PrivateCredential.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCredential createFromParcel(Parcel in) {
            in.readInt();
            return PrivateCredential.createFromParcelBody(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCredential[] newArray(int size) {
            return new PrivateCredential[size];
        }
    };
    private String mDeviceName;
    private byte[] mMetadataEncryptionKey;

    private PrivateCredential(Parcel in) {
        super(0, in);
        this.mMetadataEncryptionKey = new byte[in.readInt()];
        in.readByteArray(this.mMetadataEncryptionKey);
        this.mDeviceName = in.readString();
    }

    private PrivateCredential(int identityType, byte[] secretId, String deviceName, byte[] authenticityKey, List<CredentialElement> credentialElements, byte[] metadataEncryptionKey) {
        super(0, identityType, secretId, authenticityKey, credentialElements);
        this.mDeviceName = deviceName;
        this.mMetadataEncryptionKey = metadataEncryptionKey;
    }

    static PrivateCredential createFromParcelBody(Parcel in) {
        return new PrivateCredential(in);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.nearby.PresenceCredential, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.mMetadataEncryptionKey.length);
        dest.writeByteArray(this.mMetadataEncryptionKey);
        dest.writeString(this.mDeviceName);
    }

    public byte[] getMetadataEncryptionKey() {
        return this.mMetadataEncryptionKey;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private final byte[] mAuthenticityKey;
        private final List<CredentialElement> mCredentialElements;
        private final String mDeviceName;
        private int mIdentityType;
        private final byte[] mMetadataEncryptionKey;
        private final byte[] mSecretId;

        public Builder(byte[] secretId, byte[] authenticityKey, byte[] metadataEncryptionKey, String deviceName) {
            Preconditions.checkState(secretId != null && secretId.length > 0, "secret id cannot be empty");
            Preconditions.checkState(authenticityKey != null && authenticityKey.length > 0, "authenticity key cannot be empty");
            Preconditions.checkState(metadataEncryptionKey != null && metadataEncryptionKey.length > 0, "metadataEncryptionKey cannot be empty");
            Preconditions.checkState(deviceName != null && deviceName.length() > 0, "deviceName cannot be empty");
            this.mSecretId = secretId;
            this.mAuthenticityKey = authenticityKey;
            this.mMetadataEncryptionKey = metadataEncryptionKey;
            this.mDeviceName = deviceName;
            this.mCredentialElements = new ArrayList();
        }

        public Builder setIdentityType(int identityType) {
            this.mIdentityType = identityType;
            return this;
        }

        public Builder addCredentialElement(CredentialElement credentialElement) {
            this.mCredentialElements.add(credentialElement);
            return this;
        }

        public PrivateCredential build() {
            return new PrivateCredential(this.mIdentityType, this.mSecretId, this.mDeviceName, this.mAuthenticityKey, this.mCredentialElements, this.mMetadataEncryptionKey);
        }
    }
}
