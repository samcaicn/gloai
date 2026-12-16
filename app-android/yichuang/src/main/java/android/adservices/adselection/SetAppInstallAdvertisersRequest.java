package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class SetAppInstallAdvertisersRequest {
    private final Set<AdTechIdentifier> mAdvertisers;

    private SetAppInstallAdvertisersRequest(Set<AdTechIdentifier> advertisers) {
        Objects.requireNonNull(advertisers);
        this.mAdvertisers = new HashSet(advertisers);
    }

    public Set<AdTechIdentifier> getAdvertisers() {
        return this.mAdvertisers;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Set<AdTechIdentifier> mAdvertisers;

        public Builder setAdvertisers(Set<AdTechIdentifier> advertisers) {
            Objects.requireNonNull(advertisers);
            this.mAdvertisers = new HashSet(advertisers);
            return this;
        }

        public SetAppInstallAdvertisersRequest build() {
            return new SetAppInstallAdvertisersRequest(this.mAdvertisers);
        }
    }
}
