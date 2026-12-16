package android.adservices.customaudience;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class JoinCustomAudienceRequest {
    private final CustomAudience mCustomAudience;

    private JoinCustomAudienceRequest(Builder builder) {
        this.mCustomAudience = builder.mCustomAudience;
    }

    public CustomAudience getCustomAudience() {
        return this.mCustomAudience;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JoinCustomAudienceRequest)) {
            return false;
        }
        JoinCustomAudienceRequest that = (JoinCustomAudienceRequest) o;
        return this.mCustomAudience.equals(that.mCustomAudience);
    }

    public int hashCode() {
        return Objects.hash(this.mCustomAudience);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private CustomAudience mCustomAudience;

        public Builder setCustomAudience(CustomAudience customAudience) {
            Objects.requireNonNull(customAudience);
            this.mCustomAudience = customAudience;
            return this;
        }

        public JoinCustomAudienceRequest build() {
            Objects.requireNonNull(this.mCustomAudience, "The custom audience has not been provided");
            return new JoinCustomAudienceRequest(this);
        }
    }
}
