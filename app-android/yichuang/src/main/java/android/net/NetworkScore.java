package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NetworkScore implements Parcelable {
    public static final Parcelable.Creator<NetworkScore> CREATOR = new Parcelable.Creator<NetworkScore>() { // from class: android.net.NetworkScore.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkScore createFromParcel(Parcel in) {
            return new NetworkScore(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkScore[] newArray(int size) {
            return new NetworkScore[size];
        }
    };
    public static final int KEEP_CONNECTED_FOR_HANDOVER = 1;
    public static final int KEEP_CONNECTED_FOR_TEST = 2;
    public static final int KEEP_CONNECTED_LOCAL_NETWORK = 3;
    public static final int KEEP_CONNECTED_NONE = 0;
    public static final int MAX_AGENT_MANAGED_POLICY = 3;
    public static final int MIN_AGENT_MANAGED_POLICY = 1;
    public static final int POLICY_EXITING = 3;
    public static final int POLICY_TRANSPORT_PRIMARY = 2;
    public static final int POLICY_YIELD_TO_BAD_WIFI = 1;
    private final int mKeepConnectedReason;
    private final int mLegacyInt;
    private final long mPolicies;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface KeepConnectedReason {
    }

    NetworkScore(int legacyInt, long policies, int keepConnectedReason) {
        this.mLegacyInt = legacyInt;
        this.mPolicies = policies;
        this.mKeepConnectedReason = keepConnectedReason;
    }

    private NetworkScore(Parcel in) {
        this.mLegacyInt = in.readInt();
        this.mPolicies = in.readLong();
        this.mKeepConnectedReason = in.readInt();
    }

    public int getLegacyInt() {
        return this.mLegacyInt;
    }

    public int getKeepConnectedReason() {
        return this.mKeepConnectedReason;
    }

    public boolean hasPolicy(int policy) {
        return 0 != (this.mPolicies & (1 << policy));
    }

    public long getPolicies() {
        return this.mPolicies;
    }

    public boolean shouldYieldToBadWifi() {
        return hasPolicy(1);
    }

    @SystemApi
    public boolean isTransportPrimary() {
        return hasPolicy(2);
    }

    @SystemApi
    public boolean isExiting() {
        return hasPolicy(3);
    }

    public String toString() {
        return "Score(Policies : " + this.mPolicies + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mLegacyInt);
        dest.writeLong(this.mPolicies);
        dest.writeInt(this.mKeepConnectedReason);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private static final int INVALID_LEGACY_INT = Integer.MIN_VALUE;
        private static final long POLICY_NONE = 0;
        private int mLegacyInt = Integer.MIN_VALUE;
        private int mKeepConnectedReason = 0;
        private int mPolicies = 0;

        public Builder setLegacyInt(int score) {
            this.mLegacyInt = score;
            return this;
        }

        public Builder setShouldYieldToBadWifi(boolean val) {
            if (val) {
                this.mPolicies = (int) (this.mPolicies | 2);
            } else {
                this.mPolicies = (int) (this.mPolicies & (-3));
            }
            return this;
        }

        @SystemApi
        public Builder setTransportPrimary(boolean val) {
            if (val) {
                this.mPolicies = (int) (this.mPolicies | 4);
            } else {
                this.mPolicies = (int) (this.mPolicies & (-5));
            }
            return this;
        }

        @SystemApi
        public Builder setExiting(boolean val) {
            if (val) {
                this.mPolicies = (int) (this.mPolicies | 8);
            } else {
                this.mPolicies = (int) (this.mPolicies & (-9));
            }
            return this;
        }

        public Builder setKeepConnectedReason(int reason) {
            this.mKeepConnectedReason = reason;
            return this;
        }

        public NetworkScore build() {
            return new NetworkScore(this.mLegacyInt, this.mPolicies, this.mKeepConnectedReason);
        }
    }
}
