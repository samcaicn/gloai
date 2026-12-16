package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArraySet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PresenceScanFilter extends ScanFilter implements Parcelable {
    public static final Parcelable.Creator<PresenceScanFilter> CREATOR = new Parcelable.Creator<PresenceScanFilter>() { // from class: android.nearby.PresenceScanFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceScanFilter createFromParcel(Parcel in) {
            in.readInt();
            return PresenceScanFilter.createFromParcelBody(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PresenceScanFilter[] newArray(int size) {
            return new PresenceScanFilter[size];
        }
    };
    private final List<PublicCredential> mCredentials;
    private final List<DataElement> mExtendedProperties;
    private final List<Integer> mPresenceActions;

    public List<PublicCredential> getCredentials() {
        return this.mCredentials;
    }

    public List<Integer> getPresenceActions() {
        return this.mPresenceActions;
    }

    public List<DataElement> getExtendedProperties() {
        return this.mExtendedProperties;
    }

    private PresenceScanFilter(int rssiThreshold, List<PublicCredential> credentials, List<Integer> presenceActions, List<DataElement> extendedProperties) {
        super(2, rssiThreshold);
        this.mCredentials = new ArrayList(credentials);
        this.mPresenceActions = new ArrayList(presenceActions);
        this.mExtendedProperties = new ArrayList(extendedProperties);
    }

    private PresenceScanFilter(Parcel in) {
        super(2, in);
        this.mCredentials = new ArrayList();
        if (in.readInt() != 0) {
            in.readParcelableList(this.mCredentials, PublicCredential.class.getClassLoader(), PublicCredential.class);
        }
        this.mPresenceActions = new ArrayList();
        if (in.readInt() != 0) {
            in.readList(this.mPresenceActions, Integer.class.getClassLoader(), Integer.class);
        }
        this.mExtendedProperties = new ArrayList();
        if (in.readInt() != 0) {
            in.readParcelableList(this.mExtendedProperties, DataElement.class.getClassLoader(), DataElement.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PresenceScanFilter createFromParcelBody(Parcel in) {
        return new PresenceScanFilter(in);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.nearby.ScanFilter, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.mCredentials.size());
        if (!this.mCredentials.isEmpty()) {
            dest.writeParcelableList(this.mCredentials, 0);
        }
        dest.writeInt(this.mPresenceActions.size());
        if (!this.mPresenceActions.isEmpty()) {
            dest.writeList(this.mPresenceActions);
        }
        dest.writeInt(this.mExtendedProperties.size());
        if (!this.mExtendedProperties.isEmpty()) {
            dest.writeParcelableList(this.mExtendedProperties, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private int mMaxPathLoss = 127;
        private final Set<PublicCredential> mCredentials = new ArraySet();
        private final Set<Integer> mPresenceIdentities = new ArraySet();
        private final Set<Integer> mPresenceActions = new ArraySet();
        private final List<DataElement> mExtendedProperties = new ArrayList();

        public Builder setMaxPathLoss(int maxPathLoss) {
            this.mMaxPathLoss = maxPathLoss;
            return this;
        }

        public Builder addCredential(PublicCredential credential) {
            Objects.requireNonNull(credential);
            this.mCredentials.add(credential);
            return this;
        }

        public Builder addPresenceAction(int action) {
            this.mPresenceActions.add(Integer.valueOf(action));
            return this;
        }

        public Builder addExtendedProperty(DataElement dataElement) {
            Objects.requireNonNull(dataElement);
            this.mExtendedProperties.add(dataElement);
            return this;
        }

        public PresenceScanFilter build() {
            Preconditions.checkState(!this.mCredentials.isEmpty(), "credentials cannot be empty");
            return new PresenceScanFilter(this.mMaxPathLoss, new ArrayList(this.mCredentials), new ArrayList(this.mPresenceActions), this.mExtendedProperties);
        }
    }
}
