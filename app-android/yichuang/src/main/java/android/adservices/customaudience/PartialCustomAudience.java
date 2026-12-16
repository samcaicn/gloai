package android.adservices.customaudience;

import android.adservices.common.AdSelectionSignals;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.time.Instant;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PartialCustomAudience implements Parcelable {
    public static final Parcelable.Creator<PartialCustomAudience> CREATOR = new Parcelable.Creator<PartialCustomAudience>() { // from class: android.adservices.customaudience.PartialCustomAudience.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartialCustomAudience createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new PartialCustomAudience(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartialCustomAudience[] newArray(int size) {
            return new PartialCustomAudience[size];
        }
    };
    private final Instant mActivationTime;
    private final Instant mExpirationTime;
    private final String mName;
    private final AdSelectionSignals mUserBiddingSignals;

    private PartialCustomAudience(Builder builder) {
        Objects.requireNonNull(builder);
        this.mName = builder.mName;
        this.mActivationTime = builder.mActivationTime;
        this.mExpirationTime = builder.mExpirationTime;
        this.mUserBiddingSignals = builder.mUserBiddingSignals;
    }

    private PartialCustomAudience(Parcel in) {
        Objects.requireNonNull(in);
        this.mName = in.readString();
        this.mActivationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.PartialCustomAudience$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                Instant ofEpochMilli;
                ofEpochMilli = Instant.ofEpochMilli(parcel.readLong());
                return ofEpochMilli;
            }
        });
        this.mExpirationTime = (Instant) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.customaudience.PartialCustomAudience$$ExternalSyntheticLambda1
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

    public int hashCode() {
        return Objects.hash(this.mName, this.mActivationTime, this.mExpirationTime, this.mUserBiddingSignals);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PartialCustomAudience)) {
            return false;
        }
        PartialCustomAudience that = (PartialCustomAudience) o;
        return Objects.equals(this.mName, that.mName) && Objects.equals(this.mActivationTime, that.mActivationTime) && Objects.equals(this.mExpirationTime, that.mExpirationTime) && Objects.equals(this.mUserBiddingSignals, that.mUserBiddingSignals);
    }

    public String toString() {
        return "PartialCustomAudience {name=" + this.mName + ", activationTime=" + this.mActivationTime + ", expirationTime=" + this.mExpirationTime + ", userBiddingSignals=" + this.mUserBiddingSignals + '}';
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        dest.writeString(this.mName);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mActivationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.PartialCustomAudience$$ExternalSyntheticLambda2
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mExpirationTime, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.PartialCustomAudience$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                parcel.writeLong(((Instant) obj).toEpochMilli());
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mUserBiddingSignals, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.customaudience.PartialCustomAudience$$ExternalSyntheticLambda4
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((AdSelectionSignals) obj).writeToParcel(parcel, flags);
            }
        });
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Instant mActivationTime;
        private Instant mExpirationTime;
        private String mName;
        private AdSelectionSignals mUserBiddingSignals;

        public Builder(String name) {
            Objects.requireNonNull(name);
            this.mName = name;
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

        public PartialCustomAudience build() {
            Objects.requireNonNull(this.mName);
            return new PartialCustomAudience(this);
        }
    }
}
