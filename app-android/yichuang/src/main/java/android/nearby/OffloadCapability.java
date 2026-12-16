package android.nearby;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class OffloadCapability implements Parcelable {
    public static final Parcelable.Creator<OffloadCapability> CREATOR = new Parcelable.Creator<OffloadCapability>() { // from class: android.nearby.OffloadCapability.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OffloadCapability createFromParcel(Parcel in) {
            boolean isFastPairSupported = in.readBoolean();
            boolean isNearbyShareSupported = in.readBoolean();
            long version = in.readLong();
            return new Builder().setFastPairSupported(isFastPairSupported).setNearbyShareSupported(isNearbyShareSupported).setVersion(version).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OffloadCapability[] newArray(int size) {
            return new OffloadCapability[size];
        }
    };
    private final boolean mFastPairSupported;
    private final boolean mNearbyShareSupported;
    private final long mVersion;

    public boolean isFastPairSupported() {
        return this.mFastPairSupported;
    }

    public boolean isNearbyShareSupported() {
        return this.mNearbyShareSupported;
    }

    public long getVersion() {
        return this.mVersion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.mFastPairSupported);
        dest.writeBoolean(this.mNearbyShareSupported);
        dest.writeLong(this.mVersion);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private OffloadCapability(boolean fastPairSupported, boolean nearbyShareSupported, long version) {
        this.mFastPairSupported = fastPairSupported;
        this.mNearbyShareSupported = nearbyShareSupported;
        this.mVersion = version;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OffloadCapability)) {
            return false;
        }
        OffloadCapability that = (OffloadCapability) o;
        return isFastPairSupported() == that.isFastPairSupported() && isNearbyShareSupported() == that.isNearbyShareSupported() && getVersion() == that.getVersion();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(isFastPairSupported()), Boolean.valueOf(isNearbyShareSupported()), Long.valueOf(getVersion()));
    }

    public String toString() {
        return "OffloadCapability{fastPairSupported=" + this.mFastPairSupported + ", nearbyShareSupported=" + this.mNearbyShareSupported + ", version=" + this.mVersion + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private boolean mFastPairSupported;
        private boolean mNearbyShareSupported;
        private long mVersion;

        public Builder setFastPairSupported(boolean fastPairSupported) {
            this.mFastPairSupported = fastPairSupported;
            return this;
        }

        public Builder setNearbyShareSupported(boolean nearbyShareSupported) {
            this.mNearbyShareSupported = nearbyShareSupported;
            return this;
        }

        public Builder setVersion(long version) {
            this.mVersion = version;
            return this;
        }

        public OffloadCapability build() {
            return new OffloadCapability(this.mFastPairSupported, this.mNearbyShareSupported, this.mVersion);
        }
    }
}
