package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class SignedContextualAds implements Parcelable {
    private static final String ADS_WITH_BID_CANNOT_BE_NULL = "AdsWithBid cannot be null.";
    private static final String BUYER_CANNOT_BE_NULL = "Buyer cannot be null.";
    public static final Parcelable.Creator<SignedContextualAds> CREATOR = new Parcelable.Creator<SignedContextualAds>() { // from class: android.adservices.adselection.SignedContextualAds.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SignedContextualAds createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new SignedContextualAds(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SignedContextualAds[] newArray(int size) {
            return new SignedContextualAds[0];
        }
    };
    private static final String DECISION_LOGIC_URI_CANNOT_BE_NULL = "DecisionLogicUri cannot be null.";
    private static final String SIGNATURE_CANNOT_BE_NULL = "Signature cannot be null.";
    private final List<AdWithBid> mAdsWithBid;
    private final AdTechIdentifier mBuyer;
    private final Uri mDecisionLogicUri;
    private final byte[] mSignature;

    private SignedContextualAds(AdTechIdentifier buyer, Uri decisionLogicUri, List<AdWithBid> adsWithBid, byte[] signature) {
        this.mBuyer = buyer;
        this.mDecisionLogicUri = decisionLogicUri;
        this.mAdsWithBid = adsWithBid;
        this.mSignature = signature;
    }

    private SignedContextualAds(Parcel in) {
        Objects.requireNonNull(in);
        this.mBuyer = AdTechIdentifier.CREATOR.createFromParcel(in);
        this.mDecisionLogicUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mAdsWithBid = in.createTypedArrayList(AdWithBid.CREATOR);
        this.mSignature = in.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mBuyer.writeToParcel(dest, flags);
        this.mDecisionLogicUri.writeToParcel(dest, flags);
        dest.writeTypedList(this.mAdsWithBid);
        dest.writeByteArray(this.mSignature);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SignedContextualAds)) {
            return false;
        }
        SignedContextualAds that = (SignedContextualAds) o;
        return Objects.equals(this.mBuyer, that.mBuyer) && Objects.equals(this.mDecisionLogicUri, that.mDecisionLogicUri) && Objects.equals(this.mAdsWithBid, that.mAdsWithBid) && Arrays.equals(this.mSignature, that.mSignature);
    }

    public int hashCode() {
        return Objects.hash(this.mBuyer, this.mDecisionLogicUri, this.mAdsWithBid, Integer.valueOf(Arrays.hashCode(this.mSignature)));
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public Uri getDecisionLogicUri() {
        return this.mDecisionLogicUri;
    }

    public List<AdWithBid> getAdsWithBid() {
        return this.mAdsWithBid;
    }

    public byte[] getSignature() {
        return Arrays.copyOf(this.mSignature, this.mSignature.length);
    }

    public String toString() {
        return "SignedContextualAds{mBuyer=" + this.mBuyer + ", mDecisionLogicUri=" + this.mDecisionLogicUri + ", mAdsWithBid=" + this.mAdsWithBid + ", mSignature=" + Arrays.toString(this.mSignature) + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<AdWithBid> mAdsWithBid;
        private AdTechIdentifier mBuyer;
        private Uri mDecisionLogicUri;
        private byte[] mSignature;

        public Builder() {
        }

        public Builder(SignedContextualAds signedContextualAds) {
            Objects.requireNonNull(signedContextualAds);
            this.mBuyer = signedContextualAds.getBuyer();
            this.mDecisionLogicUri = signedContextualAds.getDecisionLogicUri();
            this.mAdsWithBid = signedContextualAds.getAdsWithBid();
            this.mSignature = signedContextualAds.getSignature();
        }

        public Builder setBuyer(AdTechIdentifier buyer) {
            Objects.requireNonNull(buyer, SignedContextualAds.BUYER_CANNOT_BE_NULL);
            this.mBuyer = buyer;
            return this;
        }

        public Builder setDecisionLogicUri(Uri decisionLogicUri) {
            Objects.requireNonNull(decisionLogicUri, SignedContextualAds.DECISION_LOGIC_URI_CANNOT_BE_NULL);
            this.mDecisionLogicUri = decisionLogicUri;
            return this;
        }

        public Builder setAdsWithBid(List<AdWithBid> adsWithBid) {
            Objects.requireNonNull(adsWithBid, SignedContextualAds.ADS_WITH_BID_CANNOT_BE_NULL);
            this.mAdsWithBid = adsWithBid;
            return this;
        }

        public Builder setSignature(byte[] signature) {
            Objects.requireNonNull(signature, SignedContextualAds.SIGNATURE_CANNOT_BE_NULL);
            this.mSignature = Arrays.copyOf(signature, signature.length);
            return this;
        }

        public SignedContextualAds build() {
            Objects.requireNonNull(this.mBuyer, SignedContextualAds.BUYER_CANNOT_BE_NULL);
            Objects.requireNonNull(this.mDecisionLogicUri, SignedContextualAds.DECISION_LOGIC_URI_CANNOT_BE_NULL);
            Objects.requireNonNull(this.mAdsWithBid, SignedContextualAds.ADS_WITH_BID_CANNOT_BE_NULL);
            Objects.requireNonNull(this.mSignature, SignedContextualAds.SIGNATURE_CANNOT_BE_NULL);
            return new SignedContextualAds(this.mBuyer, this.mDecisionLogicUri, this.mAdsWithBid, this.mSignature);
        }
    }
}
