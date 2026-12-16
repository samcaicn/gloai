package android.adservices.customaudience;

import android.adservices.common.AdTechIdentifier;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class RemoveCustomAudienceOverrideRequest {
    private final AdTechIdentifier mBuyer;
    private final String mName;

    public RemoveCustomAudienceOverrideRequest(AdTechIdentifier buyer, String name) {
        this.mBuyer = buyer;
        this.mName = name;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public String getName() {
        return this.mName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdTechIdentifier mBuyer;
        private String mName;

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

        public RemoveCustomAudienceOverrideRequest build() {
            Objects.requireNonNull(this.mBuyer);
            Objects.requireNonNull(this.mName);
            return new RemoveCustomAudienceOverrideRequest(this.mBuyer, this.mName);
        }
    }
}
