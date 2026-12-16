package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class CaptivePortalData implements Parcelable {
    public static final int CAPTIVE_PORTAL_DATA_SOURCE_OTHER = 0;
    public static final int CAPTIVE_PORTAL_DATA_SOURCE_PASSPOINT = 1;
    public static final Parcelable.Creator<CaptivePortalData> CREATOR = new Parcelable.Creator<CaptivePortalData>() { // from class: android.net.CaptivePortalData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CaptivePortalData createFromParcel(Parcel source) {
            return new CaptivePortalData(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CaptivePortalData[] newArray(int size) {
            return new CaptivePortalData[size];
        }
    };
    private final long mByteLimit;
    private final boolean mCaptive;
    private final long mExpiryTimeMillis;
    private final boolean mIsSessionExtendable;
    private final long mRefreshTimeMillis;
    private final Uri mUserPortalUrl;
    private final int mUserPortalUrlSource;
    private final String mVenueFriendlyName;
    private final Uri mVenueInfoUrl;
    private final int mVenueInfoUrlSource;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface CaptivePortalDataSource {
    }

    private CaptivePortalData(long refreshTimeMillis, Uri userPortalUrl, Uri venueInfoUrl, boolean isSessionExtendable, long byteLimit, long expiryTimeMillis, boolean captive, CharSequence venueFriendlyName, int venueInfoUrlSource, int userPortalUrlSource) {
        this.mRefreshTimeMillis = refreshTimeMillis;
        this.mUserPortalUrl = userPortalUrl;
        this.mVenueInfoUrl = venueInfoUrl;
        this.mIsSessionExtendable = isSessionExtendable;
        this.mByteLimit = byteLimit;
        this.mExpiryTimeMillis = expiryTimeMillis;
        this.mCaptive = captive;
        this.mVenueFriendlyName = venueFriendlyName == null ? null : venueFriendlyName.toString();
        this.mVenueInfoUrlSource = venueInfoUrlSource;
        this.mUserPortalUrlSource = userPortalUrlSource;
    }

    private CaptivePortalData(Parcel p) {
        this(p.readLong(), (Uri) p.readParcelable(null), (Uri) p.readParcelable(null), p.readBoolean(), p.readLong(), p.readLong(), p.readBoolean(), p.readString(), p.readInt(), p.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mRefreshTimeMillis);
        dest.writeParcelable(this.mUserPortalUrl, 0);
        dest.writeParcelable(this.mVenueInfoUrl, 0);
        dest.writeBoolean(this.mIsSessionExtendable);
        dest.writeLong(this.mByteLimit);
        dest.writeLong(this.mExpiryTimeMillis);
        dest.writeBoolean(this.mCaptive);
        dest.writeString(this.mVenueFriendlyName);
        dest.writeInt(this.mVenueInfoUrlSource);
        dest.writeInt(this.mUserPortalUrlSource);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Builder {
        private boolean mCaptive;
        private boolean mIsSessionExtendable;
        private long mRefreshTime;
        private Uri mUserPortalUrl;
        private CharSequence mVenueFriendlyName;
        private Uri mVenueInfoUrl;
        private long mBytesRemaining = -1;
        private long mExpiryTime = -1;
        private int mVenueInfoUrlSource = 0;
        private int mUserPortalUrlSource = 0;

        public Builder() {
        }

        public Builder(CaptivePortalData data) {
            if (data == null) {
                return;
            }
            setRefreshTime(data.mRefreshTimeMillis).setUserPortalUrl(data.mUserPortalUrl, data.mUserPortalUrlSource).setVenueInfoUrl(data.mVenueInfoUrl, data.mVenueInfoUrlSource).setSessionExtendable(data.mIsSessionExtendable).setBytesRemaining(data.mByteLimit).setExpiryTime(data.mExpiryTimeMillis).setCaptive(data.mCaptive).setVenueFriendlyName(data.mVenueFriendlyName);
        }

        public Builder setRefreshTime(long refreshTime) {
            this.mRefreshTime = refreshTime;
            return this;
        }

        public Builder setUserPortalUrl(Uri userPortalUrl) {
            return setUserPortalUrl(userPortalUrl, 0);
        }

        public Builder setUserPortalUrl(Uri userPortalUrl, int source) {
            this.mUserPortalUrl = userPortalUrl;
            this.mUserPortalUrlSource = source;
            return this;
        }

        public Builder setVenueInfoUrl(Uri venueInfoUrl) {
            return setVenueInfoUrl(venueInfoUrl, 0);
        }

        public Builder setVenueInfoUrl(Uri venueInfoUrl, int source) {
            this.mVenueInfoUrl = venueInfoUrl;
            this.mVenueInfoUrlSource = source;
            return this;
        }

        public Builder setSessionExtendable(boolean sessionExtendable) {
            this.mIsSessionExtendable = sessionExtendable;
            return this;
        }

        public Builder setBytesRemaining(long bytesRemaining) {
            this.mBytesRemaining = bytesRemaining;
            return this;
        }

        public Builder setExpiryTime(long expiryTime) {
            this.mExpiryTime = expiryTime;
            return this;
        }

        public Builder setCaptive(boolean captive) {
            this.mCaptive = captive;
            return this;
        }

        public Builder setVenueFriendlyName(CharSequence venueFriendlyName) {
            this.mVenueFriendlyName = venueFriendlyName;
            return this;
        }

        public CaptivePortalData build() {
            return new CaptivePortalData(this.mRefreshTime, this.mUserPortalUrl, this.mVenueInfoUrl, this.mIsSessionExtendable, this.mBytesRemaining, this.mExpiryTime, this.mCaptive, this.mVenueFriendlyName, this.mVenueInfoUrlSource, this.mUserPortalUrlSource);
        }
    }

    public long getRefreshTimeMillis() {
        return this.mRefreshTimeMillis;
    }

    public Uri getUserPortalUrl() {
        return this.mUserPortalUrl;
    }

    public Uri getVenueInfoUrl() {
        return this.mVenueInfoUrl;
    }

    public boolean isSessionExtendable() {
        return this.mIsSessionExtendable;
    }

    public long getByteLimit() {
        return this.mByteLimit;
    }

    public long getExpiryTimeMillis() {
        return this.mExpiryTimeMillis;
    }

    public boolean isCaptive() {
        return this.mCaptive;
    }

    public int getVenueInfoUrlSource() {
        return this.mVenueInfoUrlSource;
    }

    public int getUserPortalUrlSource() {
        return this.mUserPortalUrlSource;
    }

    public CharSequence getVenueFriendlyName() {
        return this.mVenueFriendlyName;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mRefreshTimeMillis), this.mUserPortalUrl, this.mVenueInfoUrl, Boolean.valueOf(this.mIsSessionExtendable), Long.valueOf(this.mByteLimit), Long.valueOf(this.mExpiryTimeMillis), Boolean.valueOf(this.mCaptive), this.mVenueFriendlyName, Integer.valueOf(this.mVenueInfoUrlSource), Integer.valueOf(this.mUserPortalUrlSource));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CaptivePortalData)) {
            return false;
        }
        CaptivePortalData other = (CaptivePortalData) obj;
        return this.mRefreshTimeMillis == other.mRefreshTimeMillis && Objects.equals(this.mUserPortalUrl, other.mUserPortalUrl) && Objects.equals(this.mVenueInfoUrl, other.mVenueInfoUrl) && this.mIsSessionExtendable == other.mIsSessionExtendable && this.mByteLimit == other.mByteLimit && this.mExpiryTimeMillis == other.mExpiryTimeMillis && this.mCaptive == other.mCaptive && Objects.equals(this.mVenueFriendlyName, other.mVenueFriendlyName) && this.mVenueInfoUrlSource == other.mVenueInfoUrlSource && this.mUserPortalUrlSource == other.mUserPortalUrlSource;
    }

    public String toString() {
        return "CaptivePortalData {refreshTime: " + this.mRefreshTimeMillis + ", userPortalUrl: " + this.mUserPortalUrl + ", venueInfoUrl: " + this.mVenueInfoUrl + ", isSessionExtendable: " + this.mIsSessionExtendable + ", byteLimit: " + this.mByteLimit + ", expiryTime: " + this.mExpiryTimeMillis + ", captive: " + this.mCaptive + ", venueFriendlyName: " + this.mVenueFriendlyName + ", venueInfoUrlSource: " + this.mVenueInfoUrlSource + ", userPortalUrlSource: " + this.mUserPortalUrlSource + "}";
    }
}
