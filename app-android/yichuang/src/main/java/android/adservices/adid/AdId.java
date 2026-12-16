package android.adservices.adid;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdId {
    public static final String ZERO_OUT = "00000000-0000-0000-0000-000000000000";
    private final String mAdId;
    private final boolean mLimitAdTrackingEnabled;

    public AdId(String adId, boolean limitAdTrackingEnabled) {
        this.mAdId = adId;
        this.mLimitAdTrackingEnabled = limitAdTrackingEnabled;
    }

    public String getAdId() {
        return this.mAdId;
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.mLimitAdTrackingEnabled;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdId)) {
            return false;
        }
        AdId that = (AdId) o;
        return this.mAdId.equals(that.mAdId) && this.mLimitAdTrackingEnabled == that.mLimitAdTrackingEnabled;
    }

    public int hashCode() {
        return Objects.hash(this.mAdId, Boolean.valueOf(this.mLimitAdTrackingEnabled));
    }

    public String toString() {
        return "AdId{mAdId=" + this.mAdId + ", mLimitAdTrackingEnabled='" + this.mLimitAdTrackingEnabled + '}';
    }
}
