package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PresenceBroadcastRequest extends BroadcastRequest implements Parcelable {
    public static final Parcelable.Creator<PresenceBroadcastRequest> CREATOR = new Parcelable.Creator<PresenceBroadcastRequest>() { // from class: android.nearby.PresenceBroadcastRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceBroadcastRequest createFromParcel(Parcel in) {
            in.readInt();
            return PresenceBroadcastRequest.createFromParcelBody(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceBroadcastRequest[] newArray(int size) {
            return new PresenceBroadcastRequest[size];
        }
    };
    private final List<Integer> mActions;
    private final PrivateCredential mCredential;
    private final List<DataElement> mExtendedProperties;
    private final byte[] mSalt;

    private PresenceBroadcastRequest(int version, int txPower, List<Integer> mediums, byte[] salt, List<Integer> actions, PrivateCredential credential, List<DataElement> extendedProperties) {
        super(3, version, txPower, mediums);
        this.mSalt = salt;
        this.mActions = actions;
        this.mCredential = credential;
        this.mExtendedProperties = extendedProperties;
    }

    private PresenceBroadcastRequest(Parcel in) {
        super(3, in);
        this.mSalt = new byte[in.readInt()];
        in.readByteArray(this.mSalt);
        this.mActions = new ArrayList();
        in.readList(this.mActions, Integer.class.getClassLoader(), Integer.class);
        this.mCredential = (PrivateCredential) in.readParcelable(PrivateCredential.class.getClassLoader(), PrivateCredential.class);
        this.mExtendedProperties = new ArrayList();
        in.readList(this.mExtendedProperties, DataElement.class.getClassLoader(), DataElement.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PresenceBroadcastRequest createFromParcelBody(Parcel in) {
        return new PresenceBroadcastRequest(in);
    }

    public byte[] getSalt() {
        return this.mSalt;
    }

    public List<Integer> getActions() {
        return this.mActions;
    }

    public PrivateCredential getCredential() {
        return this.mCredential;
    }

    public List<DataElement> getExtendedProperties() {
        return this.mExtendedProperties;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.nearby.BroadcastRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.mSalt.length);
        dest.writeByteArray(this.mSalt);
        dest.writeList(this.mActions);
        dest.writeParcelable(this.mCredential, 0);
        dest.writeList(this.mExtendedProperties);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private final List<Integer> mActions;
        private final PrivateCredential mCredential;
        private final List<DataElement> mExtendedProperties;
        private final List<Integer> mMediums;
        private final byte[] mSalt;
        private int mTxPower;
        private int mVersion;

        public Builder(List<Integer> mediums, byte[] salt, PrivateCredential credential) {
            Preconditions.checkState(!mediums.isEmpty(), "mediums cannot be empty");
            Preconditions.checkState(salt != null && salt.length > 0, "salt cannot be empty");
            this.mVersion = 0;
            this.mTxPower = BroadcastRequest.UNKNOWN_TX_POWER;
            this.mCredential = credential;
            this.mActions = new ArrayList();
            this.mExtendedProperties = new ArrayList();
            this.mSalt = salt;
            this.mMediums = mediums;
        }

        public Builder setVersion(int version) {
            this.mVersion = version;
            return this;
        }

        public Builder setTxPower(int txPower) {
            this.mTxPower = txPower;
            return this;
        }

        public Builder addAction(int action) {
            this.mActions.add(Integer.valueOf(action));
            return this;
        }

        public Builder addExtendedProperty(DataElement dataElement) {
            Objects.requireNonNull(dataElement);
            this.mExtendedProperties.add(dataElement);
            return this;
        }

        public PresenceBroadcastRequest build() {
            return new PresenceBroadcastRequest(this.mVersion, this.mTxPower, this.mMediums, this.mSalt, this.mActions, this.mCredential, this.mExtendedProperties);
        }
    }
}
