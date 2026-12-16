package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class SetAdCounterHistogramOverrideInput implements Parcelable {
    public static final Parcelable.Creator<SetAdCounterHistogramOverrideInput> CREATOR = new Parcelable.Creator<SetAdCounterHistogramOverrideInput>() { // from class: android.adservices.adselection.SetAdCounterHistogramOverrideInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetAdCounterHistogramOverrideInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new SetAdCounterHistogramOverrideInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetAdCounterHistogramOverrideInput[] newArray(int size) {
            return new SetAdCounterHistogramOverrideInput[size];
        }
    };
    private final int mAdCounterKey;
    private final int mAdEventType;
    private final AdTechIdentifier mBuyer;
    private final String mCustomAudienceName;
    private final String mCustomAudienceOwner;
    private final List<Instant> mHistogramTimestamps;

    private SetAdCounterHistogramOverrideInput(Builder builder) {
        Objects.requireNonNull(builder);
        this.mAdEventType = builder.mAdEventType;
        this.mAdCounterKey = builder.mAdCounterKey;
        this.mHistogramTimestamps = builder.mHistogramTimestamps;
        this.mBuyer = builder.mBuyer;
        this.mCustomAudienceOwner = builder.mCustomAudienceOwner;
        this.mCustomAudienceName = builder.mCustomAudienceName;
    }

    private SetAdCounterHistogramOverrideInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdEventType = in.readInt();
        this.mAdCounterKey = in.readInt();
        this.mHistogramTimestamps = AdServicesParcelableUtil.readInstantListFromParcel(in);
        this.mBuyer = AdTechIdentifier.fromString(in.readString());
        this.mCustomAudienceOwner = in.readString();
        this.mCustomAudienceName = in.readString();
    }

    public int getAdEventType() {
        return this.mAdEventType;
    }

    public int getAdCounterKey() {
        return this.mAdCounterKey;
    }

    public List<Instant> getHistogramTimestamps() {
        return this.mHistogramTimestamps;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public String getCustomAudienceOwner() {
        return this.mCustomAudienceOwner;
    }

    public String getCustomAudienceName() {
        return this.mCustomAudienceName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SetAdCounterHistogramOverrideInput{mAdEventType=" + this.mAdEventType + ", mAdCounterKey=" + this.mAdCounterKey + ", mHistogramTimestamps=" + this.mHistogramTimestamps + ", mBuyer=" + this.mBuyer + ", mCustomAudienceOwner='" + this.mCustomAudienceOwner + "', mCustomAudienceName='" + this.mCustomAudienceName + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mAdEventType);
        dest.writeInt(this.mAdCounterKey);
        AdServicesParcelableUtil.writeInstantListToParcel(dest, this.mHistogramTimestamps);
        dest.writeString(this.mBuyer.toString());
        dest.writeString(this.mCustomAudienceOwner);
        dest.writeString(this.mCustomAudienceName);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mAdCounterKey;
        private AdTechIdentifier mBuyer;
        private String mCustomAudienceName;
        private String mCustomAudienceOwner;
        private int mAdEventType = -1;
        private List<Instant> mHistogramTimestamps = new ArrayList();

        public Builder setAdEventType(int adEventType) {
            this.mAdEventType = adEventType;
            return this;
        }

        public Builder setAdCounterKey(int adCounterKey) {
            this.mAdCounterKey = adCounterKey;
            return this;
        }

        public Builder setHistogramTimestamps(List<Instant> histogramTimestamps) {
            Objects.requireNonNull(histogramTimestamps, SetAdCounterHistogramOverrideRequest.NULL_HISTOGRAM_TIMESTAMPS_MESSAGE);
            this.mHistogramTimestamps = histogramTimestamps;
            return this;
        }

        public Builder setBuyer(AdTechIdentifier buyer) {
            Objects.requireNonNull(buyer, SetAdCounterHistogramOverrideRequest.NULL_BUYER_MESSAGE);
            this.mBuyer = buyer;
            return this;
        }

        public Builder setCustomAudienceOwner(String customAudienceOwner) {
            Objects.requireNonNull(customAudienceOwner, SetAdCounterHistogramOverrideRequest.NULL_CUSTOM_AUDIENCE_OWNER_MESSAGE);
            this.mCustomAudienceOwner = customAudienceOwner;
            return this;
        }

        public Builder setCustomAudienceName(String customAudienceName) {
            Objects.requireNonNull(customAudienceName, SetAdCounterHistogramOverrideRequest.NULL_CUSTOM_AUDIENCE_NAME_MESSAGE);
            this.mCustomAudienceName = customAudienceName;
            return this;
        }

        public SetAdCounterHistogramOverrideInput build() throws NullPointerException, IllegalArgumentException {
            Preconditions.checkArgument(this.mAdEventType != -1, UpdateAdCounterHistogramRequest.UNSET_AD_EVENT_TYPE_MESSAGE);
            Objects.requireNonNull(this.mBuyer, SetAdCounterHistogramOverrideRequest.NULL_BUYER_MESSAGE);
            Objects.requireNonNull(this.mCustomAudienceOwner, SetAdCounterHistogramOverrideRequest.NULL_CUSTOM_AUDIENCE_OWNER_MESSAGE);
            Objects.requireNonNull(this.mCustomAudienceName, SetAdCounterHistogramOverrideRequest.NULL_CUSTOM_AUDIENCE_NAME_MESSAGE);
            return new SetAdCounterHistogramOverrideInput(this);
        }
    }
}
