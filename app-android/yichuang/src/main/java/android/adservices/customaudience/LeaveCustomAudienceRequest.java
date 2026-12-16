package android.adservices.customaudience;

import android.adservices.common.AdTechIdentifier;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class LeaveCustomAudienceRequest {
    private final AdTechIdentifier mBuyer;
    private final String mName;

    private LeaveCustomAudienceRequest(Builder builder) {
        this.mBuyer = builder.mBuyer;
        this.mName = builder.mName;
    }

    public AdTechIdentifier getBuyer() {
        return this.mBuyer;
    }

    public String getName() {
        return this.mName;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LeaveCustomAudienceRequest)) {
            return false;
        }
        LeaveCustomAudienceRequest that = (LeaveCustomAudienceRequest) o;
        return this.mBuyer.equals(that.mBuyer) && this.mName.equals(that.mName);
    }

    public int hashCode() {
        return Objects.hash(this.mBuyer, this.mName);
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

        public LeaveCustomAudienceRequest build() {
            Objects.requireNonNull(this.mBuyer);
            Objects.requireNonNull(this.mName);
            return new LeaveCustomAudienceRequest(this);
        }
    }
}
