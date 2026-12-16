package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdSelectionDataRequest {
    private final Uri mCoordinatorOriginUri;
    private final AdTechIdentifier mSeller;
    private final SellerConfiguration mSellerConfiguration;

    private GetAdSelectionDataRequest(AdTechIdentifier seller, Uri coordinatorOriginUri, SellerConfiguration sellerConfiguration) {
        this.mSeller = seller;
        this.mCoordinatorOriginUri = coordinatorOriginUri;
        this.mSellerConfiguration = sellerConfiguration;
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public Uri getCoordinatorOriginUri() {
        return this.mCoordinatorOriginUri;
    }

    public SellerConfiguration getSellerConfiguration() {
        return this.mSellerConfiguration;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Uri mCoordinatorOriginUri;
        private AdTechIdentifier mSeller;
        private SellerConfiguration mSellerConfiguration;

        public Builder setSeller(AdTechIdentifier seller) {
            this.mSeller = seller;
            return this;
        }

        public Builder setCoordinatorOriginUri(Uri coordinatorOriginUri) {
            this.mCoordinatorOriginUri = coordinatorOriginUri;
            return this;
        }

        public GetAdSelectionDataRequest build() {
            return new GetAdSelectionDataRequest(this.mSeller, this.mCoordinatorOriginUri, this.mSellerConfiguration);
        }

        public Builder setSellerConfiguration(SellerConfiguration sellerConfiguration) {
            this.mSellerConfiguration = sellerConfiguration;
            return this;
        }
    }
}
