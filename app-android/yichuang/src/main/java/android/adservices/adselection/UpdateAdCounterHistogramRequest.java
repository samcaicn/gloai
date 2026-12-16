package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class UpdateAdCounterHistogramRequest {
    public static final String DISALLOW_AD_EVENT_TYPE_WIN_MESSAGE = "Win event types cannot be manually updated";
    public static final String INVALID_AD_EVENT_TYPE_MESSAGE = "Ad event type must be one of AD_EVENT_TYPE_IMPRESSION, AD_EVENT_TYPE_VIEW, or AD_EVENT_TYPE_CLICK";
    public static final String UNSET_AD_EVENT_TYPE_MESSAGE = "Ad event type must be set";
    public static final String UNSET_CALLER_ADTECH_MESSAGE = "Caller ad tech must not be null";
    private final int mAdEventType;
    private final long mAdSelectionId;
    private final AdTechIdentifier mCallerAdTech;

    private UpdateAdCounterHistogramRequest(Builder builder) {
        Objects.requireNonNull(builder);
        this.mAdSelectionId = builder.mAdSelectionId;
        this.mAdEventType = builder.mAdEventType;
        this.mCallerAdTech = builder.mCallerAdTech;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public int getAdEventType() {
        return this.mAdEventType;
    }

    public AdTechIdentifier getCallerAdTech() {
        return this.mCallerAdTech;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateAdCounterHistogramRequest)) {
            return false;
        }
        UpdateAdCounterHistogramRequest that = (UpdateAdCounterHistogramRequest) o;
        return this.mAdSelectionId == that.mAdSelectionId && this.mAdEventType == that.mAdEventType && this.mCallerAdTech.equals(that.mCallerAdTech);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), Integer.valueOf(this.mAdEventType), this.mCallerAdTech);
    }

    public String toString() {
        return "UpdateAdCounterHistogramRequest{mAdSelectionId=" + this.mAdSelectionId + ", mAdEventType=" + this.mAdEventType + ", mCallerAdTech=" + this.mCallerAdTech + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mAdEventType;
        private long mAdSelectionId;
        private AdTechIdentifier mCallerAdTech;

        public Builder(long adSelectionId, int adEventType, AdTechIdentifier callerAdTech) {
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            Preconditions.checkArgument(adEventType != 0, UpdateAdCounterHistogramRequest.DISALLOW_AD_EVENT_TYPE_WIN_MESSAGE);
            Preconditions.checkArgument(adEventType >= 0 && adEventType <= 3, UpdateAdCounterHistogramRequest.INVALID_AD_EVENT_TYPE_MESSAGE);
            Objects.requireNonNull(callerAdTech, UpdateAdCounterHistogramRequest.UNSET_CALLER_ADTECH_MESSAGE);
            this.mAdSelectionId = adSelectionId;
            this.mAdEventType = adEventType;
            this.mCallerAdTech = callerAdTech;
        }

        public Builder setAdSelectionId(long adSelectionId) {
            Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdEventType(int adEventType) {
            Preconditions.checkArgument(adEventType != 0, UpdateAdCounterHistogramRequest.DISALLOW_AD_EVENT_TYPE_WIN_MESSAGE);
            Preconditions.checkArgument(adEventType >= 0 && adEventType <= 3, UpdateAdCounterHistogramRequest.INVALID_AD_EVENT_TYPE_MESSAGE);
            this.mAdEventType = adEventType;
            return this;
        }

        public Builder setCallerAdTech(AdTechIdentifier callerAdTech) {
            Objects.requireNonNull(callerAdTech, UpdateAdCounterHistogramRequest.UNSET_CALLER_ADTECH_MESSAGE);
            this.mCallerAdTech = callerAdTech;
            return this;
        }

        public UpdateAdCounterHistogramRequest build() {
            return new UpdateAdCounterHistogramRequest(this);
        }
    }
}
