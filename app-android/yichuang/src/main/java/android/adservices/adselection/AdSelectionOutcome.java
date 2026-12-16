package android.adservices.adselection;

import android.net.Uri;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdSelectionOutcome {
    public static final AdSelectionOutcome NO_OUTCOME = new AdSelectionOutcome();
    public static final int UNSET_AD_SELECTION_ID = 0;
    public static final String UNSET_AD_SELECTION_ID_MESSAGE = "Non-zero ad selection ID must be set";
    private final long mAdSelectionId;
    private final Uri mRenderUri;

    private AdSelectionOutcome() {
        this.mAdSelectionId = 0L;
        this.mRenderUri = Uri.EMPTY;
    }

    private AdSelectionOutcome(long adSelectionId, Uri renderUri) {
        Objects.requireNonNull(renderUri);
        this.mAdSelectionId = adSelectionId;
        this.mRenderUri = renderUri;
    }

    public Uri getRenderUri() {
        return this.mRenderUri;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public boolean hasOutcome() {
        return !equals(NO_OUTCOME);
    }

    public boolean equals(Object o) {
        if (!(o instanceof AdSelectionOutcome)) {
            return false;
        }
        AdSelectionOutcome adSelectionOutcome = (AdSelectionOutcome) o;
        return this.mAdSelectionId == adSelectionOutcome.mAdSelectionId && Objects.equals(this.mRenderUri, adSelectionOutcome.mRenderUri);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAdSelectionId), this.mRenderUri);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mAdSelectionId = 0;
        private Uri mRenderUri;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setRenderUri(Uri renderUri) {
            Objects.requireNonNull(renderUri);
            this.mRenderUri = renderUri;
            return this;
        }

        public AdSelectionOutcome build() {
            Objects.requireNonNull(this.mRenderUri);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new AdSelectionOutcome(this.mAdSelectionId, this.mRenderUri);
        }
    }
}
