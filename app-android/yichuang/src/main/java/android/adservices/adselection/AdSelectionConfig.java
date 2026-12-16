package android.adservices.adselection;

import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionConfig implements Parcelable {
    private final AdSelectionSignals mAdSelectionSignals;
    private final Map<AdTechIdentifier, SignedContextualAds> mBuyerSignedContextualAds;
    private final List<AdTechIdentifier> mCustomAudienceBuyers;
    private final Uri mDecisionLogicUri;
    private final Map<AdTechIdentifier, AdSelectionSignals> mPerBuyerSignals;
    private final AdTechIdentifier mSeller;
    private final AdSelectionSignals mSellerSignals;
    private final Uri mTrustedScoringSignalsUri;
    public static final AdSelectionConfig EMPTY = new AdSelectionConfig();
    public static final Parcelable.Creator<AdSelectionConfig> CREATOR = new Parcelable.Creator<AdSelectionConfig>() { // from class: android.adservices.adselection.AdSelectionConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionConfig createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdSelectionConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionConfig[] newArray(int size) {
            return new AdSelectionConfig[size];
        }
    };

    private AdSelectionConfig() {
        this.mSeller = AdTechIdentifier.fromString("");
        this.mDecisionLogicUri = Uri.EMPTY;
        this.mCustomAudienceBuyers = Collections.emptyList();
        this.mAdSelectionSignals = AdSelectionSignals.EMPTY;
        this.mSellerSignals = AdSelectionSignals.EMPTY;
        this.mPerBuyerSignals = Collections.emptyMap();
        this.mBuyerSignedContextualAds = Collections.emptyMap();
        this.mTrustedScoringSignalsUri = Uri.EMPTY;
    }

    private AdSelectionConfig(AdTechIdentifier seller, Uri decisionLogicUri, List<AdTechIdentifier> customAudienceBuyers, AdSelectionSignals adSelectionSignals, AdSelectionSignals sellerSignals, Map<AdTechIdentifier, AdSelectionSignals> perBuyerSignals, Map<AdTechIdentifier, SignedContextualAds> perBuyerSignedContextualAds, Uri trustedScoringSignalsUri) {
        this.mSeller = seller;
        this.mDecisionLogicUri = decisionLogicUri;
        this.mCustomAudienceBuyers = customAudienceBuyers;
        this.mAdSelectionSignals = adSelectionSignals;
        this.mSellerSignals = sellerSignals;
        this.mPerBuyerSignals = perBuyerSignals;
        this.mBuyerSignedContextualAds = perBuyerSignedContextualAds;
        this.mTrustedScoringSignalsUri = trustedScoringSignalsUri;
    }

    private AdSelectionConfig(Parcel in) {
        Objects.requireNonNull(in);
        this.mSeller = AdTechIdentifier.CREATOR.createFromParcel(in);
        this.mDecisionLogicUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mCustomAudienceBuyers = in.createTypedArrayList(AdTechIdentifier.CREATOR);
        this.mAdSelectionSignals = AdSelectionSignals.CREATOR.createFromParcel(in);
        this.mSellerSignals = AdSelectionSignals.CREATOR.createFromParcel(in);
        this.mPerBuyerSignals = AdServicesParcelableUtil.readMapFromParcel(in, new AdSelectionConfig$$ExternalSyntheticLambda0(), AdSelectionSignals.class);
        this.mBuyerSignedContextualAds = AdServicesParcelableUtil.readMapFromParcel(in, new AdSelectionConfig$$ExternalSyntheticLambda0(), SignedContextualAds.class);
        this.mTrustedScoringSignalsUri = (Uri) Uri.CREATOR.createFromParcel(in);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mSeller.writeToParcel(dest, flags);
        this.mDecisionLogicUri.writeToParcel(dest, flags);
        dest.writeTypedList(this.mCustomAudienceBuyers);
        this.mAdSelectionSignals.writeToParcel(dest, flags);
        this.mSellerSignals.writeToParcel(dest, flags);
        AdServicesParcelableUtil.writeMapToParcel(dest, this.mPerBuyerSignals);
        AdServicesParcelableUtil.writeMapToParcel(dest, this.mBuyerSignedContextualAds);
        this.mTrustedScoringSignalsUri.writeToParcel(dest, flags);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdSelectionConfig)) {
            return false;
        }
        AdSelectionConfig that = (AdSelectionConfig) o;
        return Objects.equals(this.mSeller, that.mSeller) && Objects.equals(this.mDecisionLogicUri, that.mDecisionLogicUri) && Objects.equals(this.mCustomAudienceBuyers, that.mCustomAudienceBuyers) && Objects.equals(this.mAdSelectionSignals, that.mAdSelectionSignals) && Objects.equals(this.mSellerSignals, that.mSellerSignals) && Objects.equals(this.mPerBuyerSignals, that.mPerBuyerSignals) && Objects.equals(this.mBuyerSignedContextualAds, that.mBuyerSignedContextualAds) && Objects.equals(this.mTrustedScoringSignalsUri, that.mTrustedScoringSignalsUri);
    }

    public int hashCode() {
        return Objects.hash(this.mSeller, this.mDecisionLogicUri, this.mCustomAudienceBuyers, this.mAdSelectionSignals, this.mSellerSignals, this.mPerBuyerSignals, this.mBuyerSignedContextualAds, this.mTrustedScoringSignalsUri);
    }

    public Builder cloneToBuilder() {
        return new Builder().setSeller(getSeller()).setPerBuyerSignedContextualAds(getPerBuyerSignedContextualAds()).setAdSelectionSignals(getAdSelectionSignals()).setCustomAudienceBuyers(getCustomAudienceBuyers()).setDecisionLogicUri(getDecisionLogicUri()).setPerBuyerSignals(getPerBuyerSignals()).setSellerSignals(getSellerSignals()).setTrustedScoringSignalsUri(getTrustedScoringSignalsUri());
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public Uri getDecisionLogicUri() {
        return this.mDecisionLogicUri;
    }

    public List<AdTechIdentifier> getCustomAudienceBuyers() {
        return new ArrayList(this.mCustomAudienceBuyers);
    }

    public AdSelectionSignals getAdSelectionSignals() {
        return this.mAdSelectionSignals;
    }

    public AdSelectionSignals getSellerSignals() {
        return this.mSellerSignals;
    }

    public Map<AdTechIdentifier, AdSelectionSignals> getPerBuyerSignals() {
        return new HashMap(this.mPerBuyerSignals);
    }

    public Map<AdTechIdentifier, SignedContextualAds> getPerBuyerSignedContextualAds() {
        return new HashMap(this.mBuyerSignedContextualAds);
    }

    public Uri getTrustedScoringSignalsUri() {
        return this.mTrustedScoringSignalsUri;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<AdTechIdentifier> mCustomAudienceBuyers;
        private Uri mDecisionLogicUri;
        private AdTechIdentifier mSeller;
        private Uri mTrustedScoringSignalsUri;
        private AdSelectionSignals mAdSelectionSignals = AdSelectionSignals.EMPTY;
        private AdSelectionSignals mSellerSignals = AdSelectionSignals.EMPTY;
        private Map<AdTechIdentifier, AdSelectionSignals> mPerBuyerSignals = Collections.emptyMap();
        private Map<AdTechIdentifier, SignedContextualAds> mBuyerSignedContextualAds = Collections.emptyMap();

        public Builder setSeller(AdTechIdentifier seller) {
            Objects.requireNonNull(seller);
            this.mSeller = seller;
            return this;
        }

        public Builder setDecisionLogicUri(Uri decisionLogicUri) {
            Objects.requireNonNull(decisionLogicUri);
            this.mDecisionLogicUri = decisionLogicUri;
            return this;
        }

        public Builder setCustomAudienceBuyers(List<AdTechIdentifier> customAudienceBuyers) {
            Objects.requireNonNull(customAudienceBuyers);
            this.mCustomAudienceBuyers = customAudienceBuyers;
            return this;
        }

        public Builder setAdSelectionSignals(AdSelectionSignals adSelectionSignals) {
            Objects.requireNonNull(adSelectionSignals);
            this.mAdSelectionSignals = adSelectionSignals;
            return this;
        }

        public Builder setSellerSignals(AdSelectionSignals sellerSignals) {
            Objects.requireNonNull(sellerSignals);
            this.mSellerSignals = sellerSignals;
            return this;
        }

        public Builder setPerBuyerSignals(Map<AdTechIdentifier, AdSelectionSignals> perBuyerSignals) {
            Objects.requireNonNull(perBuyerSignals);
            this.mPerBuyerSignals = perBuyerSignals;
            return this;
        }

        public Builder setPerBuyerSignedContextualAds(Map<AdTechIdentifier, SignedContextualAds> buyerSignedContextualAds) {
            Objects.requireNonNull(buyerSignedContextualAds);
            this.mBuyerSignedContextualAds = buyerSignedContextualAds;
            return this;
        }

        public Builder setTrustedScoringSignalsUri(Uri trustedScoringSignalsUri) {
            Objects.requireNonNull(trustedScoringSignalsUri);
            this.mTrustedScoringSignalsUri = trustedScoringSignalsUri;
            return this;
        }

        public AdSelectionConfig build() {
            Objects.requireNonNull(this.mSeller, "The seller has not been provided");
            Objects.requireNonNull(this.mDecisionLogicUri, "The decision logic URI has not been provided");
            Objects.requireNonNull(this.mCustomAudienceBuyers, "The custom audience buyers have not been provided");
            Objects.requireNonNull(this.mAdSelectionSignals, "The ad selection signals have not been provided");
            Objects.requireNonNull(this.mSellerSignals, "The seller signals have not been provided");
            Objects.requireNonNull(this.mPerBuyerSignals, "The per buyer signals have not been provided");
            Objects.requireNonNull(this.mBuyerSignedContextualAds, "The buyer signed contextual ads have not been provided");
            Objects.requireNonNull(this.mTrustedScoringSignalsUri, "The trusted scoring signals URI have not been provided");
            return new AdSelectionConfig(this.mSeller, this.mDecisionLogicUri, this.mCustomAudienceBuyers, this.mAdSelectionSignals, this.mSellerSignals, this.mPerBuyerSignals, this.mBuyerSignedContextualAds, this.mTrustedScoringSignalsUri);
        }
    }
}
