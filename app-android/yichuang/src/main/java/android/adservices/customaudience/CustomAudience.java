package android.adservices.customaudience;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class CustomAudience implements Parcelable {
    public static final Parcelable.Creator<CustomAudience> CREATOR = new Parcelable.Creator<CustomAudience>() { // from class: android.adservices.customaudience.CustomAudience.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomAudience createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new CustomAudience(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomAudience[] newArray(int size) {
            return new CustomAudience[size];
        }
    };
    public static final int FLAG_AUCTION_SERVER_REQUEST_DEFAULT = 0;
    public static final int FLAG_AUCTION_SERVER_REQUEST_OMIT_ADS = 1;
    private final Instant mActivationTime;
    private final List<AdData> mAds;
    private final int mAuctionServerRequestFlags;
    private final Uri mBiddingLogicUri;
    private final AdTechIdentifier mBuyer;
    private final Uri mDailyUpdateUri;
    private final Instant mExpirationTime;
    private final String mName;
    private final double mPriority;
    private final TrustedBiddingData mTrustedBiddingData;
    private final AdSelectionSignals mUserBiddingSignals;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface AuctionServerRequestFlag {
    }

    private CustomAudience(Builder builder) {
        Objects.requireNonNull(builder);
        this.mBuyer = builder.mBuyer;
        this.mName = builder.mName;
        this.mActivationTime = builder.mActivationTime;
        this.mExpirationTime = builder.mExpirationTime;
        this.mDailyUpdateUri = builder.mDailyUpdateUri;
        this.mUserBiddingSignals = builder.mUserBiddingSignals;
        this.mTrustedBiddingData = builder.mTrustedBiddingData;
        this.mBiddingLogicUri = builder.mBiddingLogicUri;
        this.mAds = builder.mAds;
        this.mAuctionServerRequestFlags = builder.mAuctionServerRequestFlags;
        this.mPriority = builder.mPriority;
    }

    private CustomAudience(Parcel in) {
        Objects.requireNonNull(in);
        this.mBuyer = AdTechIdentifier.CREATOR.createFromParcel(in);
        this.mName = in.readString();
        this.mActivationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda4
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                Instant ofEpochMilli;
                ofEpochMilli = Instant.ofEpochMilli(parcel.readLong());
                return ofEpochMilli;
            }
        });
        this.mExpirationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda5
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                Instant ofEpochMilli;
                ofEpochMilli = Instant.ofEpochMilli(parcel.readLong());
                return ofEpochMilli;
            }
        });
        this.mDailyUpdateUri = (Uri) Uri.CREATOR.createFromParcel(in);
        Parcelable.Creator<AdSelectionSignals> creator = AdSelectionSignals.CREATOR;
        Objects.requireNonNull(creator);
        this.mUserBiddingSignals = (AdSelectionSignals) AdServicesParcelableUtil.readNullableFromParcel(in, new CustomAudience$$ExternalSyntheticLambda6(creator));
        final Parcelable.Creator<TrustedBiddingData> creator2 = TrustedBiddingData.CREATOR;
        Objects.requireNonNull(creator2);
        this.mTrustedBiddingData = (TrustedBiddingData) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda7
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return (TrustedBiddingData) creator2.createFromParcel(parcel);
            }
        });
        this.mBiddingLogicUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mAds = in.createTypedArrayList(AdData.CREATOR);
        this.mAuctionServerRequestFlags = in.readInt();
        this.mPriority = in.readDouble();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        this.mBuyer.writeToParcel(dest, flags);
        dest.writeString(this.mName);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mActivationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mExpirationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        this.mDailyUpdateUri.writeToParcel(dest, flags);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mUserBiddingSignals, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdSelectionSignals) obj).writeToParcel(parcel, flags);
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mTrustedBiddingData, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.CustomAudience$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((TrustedBiddingData) obj).writeToParcel(parcel, flags);
            }
        });
        this.mBiddingLogicUri.writeToParcel(dest, flags);
        dest.writeTypedList(this.mAds);
        dest.writeInt(this.mAuctionServerRequestFlags);
        dest.writeDouble(this.mPriority);
    }

    public String toString() {
        return "CustomAudience{mBuyer=" + this.mBuyer + ", mName='" + this.mName + ", mActivationTime=" + this.mActivationTime + ", mExpirationTime=" + this.mExpirationTime + ", mDailyUpdateUri=" + this.mDailyUpdateUri + ", mUserBiddingSignals=" + this.mUserBiddingSignals + ", mTrustedBiddingData=" + this.mTrustedBiddingData + ", mBiddingLogicUri=" + this.mBiddingLogicUri + ", mAds=" + this.mAds + ", mAuctionServerRequestFlags=" + this.mAuctionServerRequestFlags + ", mPriority=" + this.mPriority + '}';
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public String getName() {
        return this.mName;
    }

    public Instant getActivationTime() {
        return this.mActivationTime;
    }

    public Instant getExpirationTime() {
        return this.mExpirationTime;
    }

    public Uri getDailyUpdateUri() {
        return this.mDailyUpdateUri;
    }

    public AdSelectionSignals getUserBiddingSignals() {
        return this.mUserBiddingSignals;
    }

    public TrustedBiddingData getTrustedBiddingData() {
        return this.mTrustedBiddingData;
    }

    public Uri getBiddingLogicUri() {
        return this.mBiddingLogicUri;
    }

    public List<AdData> getAds() {
        return this.mAds;
    }

    public int getAuctionServerRequestFlags() {
        return this.mAuctionServerRequestFlags;
    }

    public double getPriority() {
        return this.mPriority;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CustomAudience)) {
            return false;
        }
        CustomAudience that = (CustomAudience) o;
        return this.mBuyer.equals(that.mBuyer) && this.mName.equals(that.mName) && Objects.equals(this.mActivationTime, that.mActivationTime) && Objects.equals(this.mExpirationTime, that.mExpirationTime) && this.mDailyUpdateUri.equals(that.mDailyUpdateUri) && Objects.equals(this.mUserBiddingSignals, that.mUserBiddingSignals) && Objects.equals(this.mTrustedBiddingData, that.mTrustedBiddingData) && this.mBiddingLogicUri.equals(that.mBiddingLogicUri) && this.mAds.equals(that.mAds) && this.mAuctionServerRequestFlags == that.mAuctionServerRequestFlags && this.mPriority == that.mPriority;
    }

    public int hashCode() {
        return Objects.hash(this.mBuyer, this.mName, this.mActivationTime, this.mExpirationTime, this.mDailyUpdateUri, this.mUserBiddingSignals, this.mTrustedBiddingData, this.mBiddingLogicUri, this.mAds, Integer.valueOf(this.mAuctionServerRequestFlags), Double.valueOf(this.mPriority));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Instant mActivationTime;
        private List<AdData> mAds;
        private int mAuctionServerRequestFlags;
        private Uri mBiddingLogicUri;
        private AdTechIdentifier mBuyer;
        private Uri mDailyUpdateUri;
        private Instant mExpirationTime;
        private String mName;
        private double mPriority;
        private TrustedBiddingData mTrustedBiddingData;
        private AdSelectionSignals mUserBiddingSignals;

        public Builder setBuyer(AdTechIdentifier buyer) {
            Objects.requireNonNull(buyer);
            this.mBuyer = buyer;
            return this;
        }

        public Builder setName(String name) {
            Objects.requireNonNull(name);
            this.mName = name;
            return this;
        }

        public Builder setActivationTime(Instant activationTime) {
            this.mActivationTime = activationTime;
            return this;
        }

        public Builder setExpirationTime(Instant expirationTime) {
            this.mExpirationTime = expirationTime;
            return this;
        }

        public Builder setDailyUpdateUri(Uri dailyUpdateUri) {
            Objects.requireNonNull(dailyUpdateUri);
            this.mDailyUpdateUri = dailyUpdateUri;
            return this;
        }

        public Builder setUserBiddingSignals(AdSelectionSignals userBiddingSignals) {
            this.mUserBiddingSignals = userBiddingSignals;
            return this;
        }

        public Builder setTrustedBiddingData(TrustedBiddingData trustedBiddingData) {
            this.mTrustedBiddingData = trustedBiddingData;
            return this;
        }

        public Builder setBiddingLogicUri(Uri biddingLogicUri) {
            Objects.requireNonNull(biddingLogicUri);
            this.mBiddingLogicUri = biddingLogicUri;
            return this;
        }

        public Builder setAds(List<AdData> ads) {
            this.mAds = ads;
            return this;
        }

        public Builder setAuctionServerRequestFlags(int auctionServerRequestFlags) {
            this.mAuctionServerRequestFlags = auctionServerRequestFlags;
            return this;
        }

        public Builder setPriority(double priority) {
            this.mPriority = priority;
            return this;
        }

        public CustomAudience build() {
            Objects.requireNonNull(this.mBuyer, "The buyer has not been provided");
            Objects.requireNonNull(this.mName, "The name has not been provided");
            Objects.requireNonNull(this.mDailyUpdateUri, "The daily update URI has not been provided");
            Objects.requireNonNull(this.mBiddingLogicUri, "The bidding logic URI has not been provided");
            if (this.mAds == null) {
                this.mAds = List.of();
            }
            return new CustomAudience(this);
        }
    }
}
