package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class ProfileNetworkPreference implements Parcelable {
    public static final Parcelable.Creator<ProfileNetworkPreference> CREATOR = new Parcelable.Creator<ProfileNetworkPreference>() { // from class: android.net.ProfileNetworkPreference.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProfileNetworkPreference[] newArray(int size) {
            return new ProfileNetworkPreference[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProfileNetworkPreference createFromParcel(Parcel in) {
            return new ProfileNetworkPreference(in);
        }
    };
    private int[] mExcludedUids;
    private int[] mIncludedUids;
    private final int mPreference;
    private final int mPreferenceEnterpriseId;

    private ProfileNetworkPreference(int preference, int[] includedUids, int[] excludedUids, int preferenceEnterpriseId) {
        this.mIncludedUids = new int[0];
        this.mExcludedUids = new int[0];
        this.mPreference = preference;
        this.mPreferenceEnterpriseId = preferenceEnterpriseId;
        if (includedUids != null) {
            this.mIncludedUids = (int[]) includedUids.clone();
        } else {
            this.mIncludedUids = new int[0];
        }
        if (excludedUids != null) {
            this.mExcludedUids = (int[]) excludedUids.clone();
        } else {
            this.mExcludedUids = new int[0];
        }
    }

    private ProfileNetworkPreference(Parcel in) {
        this.mIncludedUids = new int[0];
        this.mExcludedUids = new int[0];
        this.mPreference = in.readInt();
        in.readIntArray(this.mIncludedUids);
        in.readIntArray(this.mExcludedUids);
        this.mPreferenceEnterpriseId = in.readInt();
    }

    public int getPreference() {
        return this.mPreference;
    }

    public int[] getIncludedUids() {
        return (int[]) this.mIncludedUids.clone();
    }

    public int[] getExcludedUids() {
        return (int[]) this.mExcludedUids.clone();
    }

    public int getPreferenceEnterpriseId() {
        return this.mPreferenceEnterpriseId;
    }

    public String toString() {
        return "ProfileNetworkPreference{mPreference=" + getPreference() + "mIncludedUids=" + Arrays.toString(this.mIncludedUids) + "mExcludedUids=" + Arrays.toString(this.mExcludedUids) + "mPreferenceEnterpriseId=" + this.mPreferenceEnterpriseId + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProfileNetworkPreference that = (ProfileNetworkPreference) o;
        if (this.mPreference == that.mPreference && Arrays.equals(this.mIncludedUids, that.mIncludedUids) && Arrays.equals(this.mExcludedUids, that.mExcludedUids) && this.mPreferenceEnterpriseId == that.mPreferenceEnterpriseId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.mPreference + (this.mPreferenceEnterpriseId * 2) + (Arrays.hashCode(this.mIncludedUids) * 11) + (Arrays.hashCode(this.mExcludedUids) * 13);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private int mPreferenceEnterpriseId;
        private int mPreference = 0;
        private int[] mIncludedUids = new int[0];
        private int[] mExcludedUids = new int[0];

        public Builder setPreference(int preference) {
            this.mPreference = preference;
            return this;
        }

        public Builder setIncludedUids(int[] uids) {
            Objects.requireNonNull(uids);
            this.mIncludedUids = (int[]) uids.clone();
            return this;
        }

        public Builder setExcludedUids(int[] uids) {
            Objects.requireNonNull(uids);
            this.mExcludedUids = (int[]) uids.clone();
            return this;
        }

        private boolean isEnterpriseIdentifierValid(int identifier) {
            if (identifier >= 1 && identifier <= 5) {
                return true;
            }
            return false;
        }

        public ProfileNetworkPreference build() {
            if (this.mIncludedUids.length > 0 && this.mExcludedUids.length > 0) {
                throw new IllegalArgumentException("Both includedUids and excludedUids cannot be nonempty");
            }
            if ((this.mPreference != 0 && !isEnterpriseIdentifierValid(this.mPreferenceEnterpriseId)) || (this.mPreference == 0 && this.mPreferenceEnterpriseId != 0)) {
                throw new IllegalStateException("Invalid preference enterprise identifier");
            }
            return new ProfileNetworkPreference(this.mPreference, this.mIncludedUids, this.mExcludedUids, this.mPreferenceEnterpriseId);
        }

        public Builder setPreferenceEnterpriseId(int preferenceId) {
            this.mPreferenceEnterpriseId = preferenceId;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mPreference);
        dest.writeIntArray(this.mIncludedUids);
        dest.writeIntArray(this.mExcludedUids);
        dest.writeInt(this.mPreferenceEnterpriseId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
