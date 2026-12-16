package android.adservices.customaudience;

import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AddCustomAudienceOverrideRequest {
    private final String mBiddingLogicJs;
    private final long mBiddingLogicJsVersion;
    private final AdTechIdentifier mBuyer;
    private final String mName;
    private final AdSelectionSignals mTrustedBiddingSignals;

    public AddCustomAudienceOverrideRequest(AdTechIdentifier buyer, String name, String biddingLogicJs, AdSelectionSignals trustedBiddingSignals) {
        this(buyer, name, biddingLogicJs, 0L, trustedBiddingSignals);
    }

    private AddCustomAudienceOverrideRequest(AdTechIdentifier buyer, String name, String biddingLogicJs, long biddingLogicJsVersion, AdSelectionSignals trustedBiddingSignals) {
        this.mBuyer = buyer;
        this.mName = name;
        this.mBiddingLogicJs = biddingLogicJs;
        this.mBiddingLogicJsVersion = biddingLogicJsVersion;
        this.mTrustedBiddingSignals = trustedBiddingSignals;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public String getName() {
        return this.mName;
    }

    public String getBiddingLogicJs() {
        return this.mBiddingLogicJs;
    }

    public long getBiddingLogicJsVersion() {
        return this.mBiddingLogicJsVersion;
    }

    public AdSelectionSignals getTrustedBiddingSignals() {
        return this.mTrustedBiddingSignals;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mBiddingLogicJs;
        private long mBiddingLogicJsVersion;
        private AdTechIdentifier mBuyer;
        private String mName;
        private AdSelectionSignals mTrustedBiddingSignals;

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

        public Builder setTrustedBiddingSignals(AdSelectionSignals trustedBiddingSignals) {
            Objects.requireNonNull(trustedBiddingSignals);
            this.mTrustedBiddingSignals = trustedBiddingSignals;
            return this;
        }

        public Builder setBiddingLogicJs(String biddingLogicJs) {
            Objects.requireNonNull(biddingLogicJs);
            this.mBiddingLogicJs = biddingLogicJs;
            return this;
        }

        public Builder setBiddingLogicJsVersion(long biddingLogicJsVersion) {
            this.mBiddingLogicJsVersion = biddingLogicJsVersion;
            return this;
        }

        public AddCustomAudienceOverrideRequest build() {
            Objects.requireNonNull(this.mBuyer);
            Objects.requireNonNull(this.mName);
            Objects.requireNonNull(this.mBiddingLogicJs);
            Objects.requireNonNull(this.mTrustedBiddingSignals);
            return new AddCustomAudienceOverrideRequest(this.mBuyer, this.mName, this.mBiddingLogicJs, this.mBiddingLogicJsVersion, this.mTrustedBiddingSignals);
        }
    }
}
