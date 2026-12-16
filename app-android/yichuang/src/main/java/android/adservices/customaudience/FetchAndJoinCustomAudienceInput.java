package android.adservices.customaudience;

import android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda1;
import android.adservices.common.AdSelectionSignals;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.time.Instant;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class FetchAndJoinCustomAudienceInput implements Parcelable {
    public static final Parcelable.Creator<FetchAndJoinCustomAudienceInput> CREATOR = new Parcelable.Creator<FetchAndJoinCustomAudienceInput>() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FetchAndJoinCustomAudienceInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new FetchAndJoinCustomAudienceInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FetchAndJoinCustomAudienceInput[] newArray(int size) {
            return new FetchAndJoinCustomAudienceInput[size];
        }
    };
    private final Instant mActivationTime;
    private final String mCallerPackageName;
    private final Instant mExpirationTime;
    private final Uri mFetchUri;
    private final String mName;
    private final AdSelectionSignals mUserBiddingSignals;

    private FetchAndJoinCustomAudienceInput(Builder builder) {
        Objects.requireNonNull(builder);
        this.mFetchUri = builder.mFetchUri;
        this.mName = builder.mName;
        this.mActivationTime = builder.mActivationTime;
        this.mExpirationTime = builder.mExpirationTime;
        this.mUserBiddingSignals = builder.mUserBiddingSignals;
        this.mCallerPackageName = builder.mCallerPackageName;
    }

    private FetchAndJoinCustomAudienceInput(final Parcel in) {
        Objects.requireNonNull(in);
        this.mFetchUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mName = (String) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                String readString;
                readString = in.readString();
                return readString;
            }
        });
        this.mActivationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda1
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                Instant ofEpochMilli;
                ofEpochMilli = Instant.ofEpochMilli(parcel.readLong());
                return ofEpochMilli;
            }
        });
        this.mExpirationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                Instant ofEpochMilli;
                ofEpochMilli = Instant.ofEpochMilli(parcel.readLong());
                return ofEpochMilli;
            }
        });
        Parcelable.Creator<AdSelectionSignals> creator = AdSelectionSignals.CREATOR;
        Objects.requireNonNull(creator);
        this.mUserBiddingSignals = (AdSelectionSignals) AdServicesParcelableUtil.readNullableFromParcel(in, new CustomAudience$$ExternalSyntheticLambda6(creator));
        this.mCallerPackageName = in.readString();
    }

    public Uri getFetchUri() {
        return this.mFetchUri;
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

    public AdSelectionSignals getUserBiddingSignals() {
        return this.mUserBiddingSignals;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        this.mFetchUri.writeToParcel(dest, flags);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mName, new ReportInteractionInput$$ExternalSyntheticLambda1());
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mActivationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mExpirationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda4
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mUserBiddingSignals, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.FetchAndJoinCustomAudienceInput$$ExternalSyntheticLambda5
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdSelectionSignals) obj).writeToParcel(parcel, flags);
            }
        });
        dest.writeString(this.mCallerPackageName);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FetchAndJoinCustomAudienceInput)) {
            return false;
        }
        FetchAndJoinCustomAudienceInput that = (FetchAndJoinCustomAudienceInput) o;
        return this.mFetchUri.equals(that.mFetchUri) && this.mCallerPackageName.equals(that.mCallerPackageName) && Objects.equals(this.mName, that.mName) && Objects.equals(this.mActivationTime, that.mActivationTime) && Objects.equals(this.mExpirationTime, that.mExpirationTime) && Objects.equals(this.mUserBiddingSignals, that.mUserBiddingSignals);
    }

    public int hashCode() {
        return Objects.hash(this.mFetchUri, this.mCallerPackageName, this.mName, this.mActivationTime, this.mExpirationTime, this.mUserBiddingSignals);
    }

    public String toString() {
        return "FetchAndJoinCustomAudienceInput{fetchUri=" + this.mFetchUri + ", name=" + this.mName + ", activationTime=" + this.mActivationTime + ", expirationTime=" + this.mExpirationTime + ", userBiddingSignals=" + this.mUserBiddingSignals + ", callerPackageName=" + this.mCallerPackageName + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Instant mActivationTime;
        private String mCallerPackageName;
        private Instant mExpirationTime;
        private Uri mFetchUri;
        private String mName;
        private AdSelectionSignals mUserBiddingSignals;

        public Builder(Uri fetchUri, String callerPackageName) {
            Objects.requireNonNull(fetchUri);
            Objects.requireNonNull(callerPackageName);
            this.mFetchUri = fetchUri;
            this.mCallerPackageName = callerPackageName;
        }

        public Builder setFetchUri(Uri fetchUri) {
            Objects.requireNonNull(fetchUri);
            this.mFetchUri = fetchUri;
            return this;
        }

        public Builder setName(String name) {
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

        public Builder setUserBiddingSignals(AdSelectionSignals userBiddingSignals) {
            this.mUserBiddingSignals = userBiddingSignals;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public FetchAndJoinCustomAudienceInput build() {
            Objects.requireNonNull(this.mFetchUri);
            Objects.requireNonNull(this.mCallerPackageName);
            return new FetchAndJoinCustomAudienceInput(this);
        }
    }
}
