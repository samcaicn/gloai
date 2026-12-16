package android.adservices.customaudience;

import android.net.Uri;
import com.android.internal.util.Preconditions;
import java.time.Duration;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class ScheduleCustomAudienceUpdateRequest {
    private final Duration mMinDelay;
    private final List<PartialCustomAudience> mPartialCustomAudienceList;
    private final boolean mShouldReplacePendingUpdates;
    private final Uri mUpdateUri;

    private ScheduleCustomAudienceUpdateRequest(Builder builder) {
        Objects.requireNonNull(builder);
        this.mUpdateUri = builder.mUpdateUri;
        this.mMinDelay = builder.mMinDelay;
        this.mPartialCustomAudienceList = builder.mPartialCustomAudienceList;
        this.mShouldReplacePendingUpdates = builder.mShouldReplacePendingUpdates;
    }

    public Uri getUpdateUri() {
        return this.mUpdateUri;
    }

    public Duration getMinDelay() {
        return this.mMinDelay;
    }

    public List<PartialCustomAudience> getPartialCustomAudienceList() {
        return this.mPartialCustomAudienceList;
    }

    public boolean shouldReplacePendingUpdates() {
        return this.mShouldReplacePendingUpdates;
    }

    public int hashCode() {
        return Objects.hash(this.mUpdateUri, this.mMinDelay, this.mPartialCustomAudienceList, Boolean.valueOf(this.mShouldReplacePendingUpdates));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ScheduleCustomAudienceUpdateRequest)) {
            return false;
        }
        ScheduleCustomAudienceUpdateRequest that = (ScheduleCustomAudienceUpdateRequest) o;
        return this.mShouldReplacePendingUpdates == that.mShouldReplacePendingUpdates && this.mUpdateUri.equals(that.mUpdateUri) && this.mMinDelay.equals(that.mMinDelay) && this.mPartialCustomAudienceList.equals(that.mPartialCustomAudienceList);
    }

    public String toString() {
        return "ScheduleCustomAudienceUpdateRequest{mUpdateUri=" + this.mUpdateUri + ", mMinDelay=" + this.mMinDelay + ", mPartialCustomAudienceList=" + this.mPartialCustomAudienceList + ", mShouldReplacePendingUpdates=" + this.mShouldReplacePendingUpdates + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Duration mMinDelay;
        private List<PartialCustomAudience> mPartialCustomAudienceList;
        private boolean mShouldReplacePendingUpdates;
        private Uri mUpdateUri;

        public Builder(Uri updateUri, Duration minDelay, List<PartialCustomAudience> partialCustomAudienceList) {
            this.mUpdateUri = (Uri) Objects.requireNonNull(updateUri, "Update URI must not be null");
            Objects.requireNonNull(minDelay, "Minimum delay must not be null");
            Preconditions.checkArgument(!minDelay.isNegative(), "Minimum delay %d must not be negative", new Object[]{minDelay});
            this.mMinDelay = minDelay;
            this.mPartialCustomAudienceList = (List) Objects.requireNonNull(partialCustomAudienceList, "Partial custom audience list must not be null");
        }

        public Builder setUpdateUri(Uri updateUri) {
            this.mUpdateUri = (Uri) Objects.requireNonNull(updateUri, "Update URI must not be null");
            return this;
        }

        public Builder setMinDelay(Duration minDelay) {
            Objects.requireNonNull(minDelay, "Minimum delay must not be null");
            Preconditions.checkArgument(!minDelay.isNegative(), "Minimum delay %d must not be negative", new Object[]{minDelay});
            this.mMinDelay = minDelay;
            return this;
        }

        public Builder setPartialCustomAudienceList(List<PartialCustomAudience> partialCustomAudienceList) {
            this.mPartialCustomAudienceList = (List) Objects.requireNonNull(partialCustomAudienceList, "Partial custom audience list must not be null");
            return this;
        }

        public Builder setShouldReplacePendingUpdates(boolean shouldReplacePendingUpdates) {
            this.mShouldReplacePendingUpdates = shouldReplacePendingUpdates;
            return this;
        }

        public ScheduleCustomAudienceUpdateRequest build() {
            return new ScheduleCustomAudienceUpdateRequest(this);
        }
    }
}
