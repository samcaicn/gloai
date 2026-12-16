package android.adservices.adselection;

import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class ReportImpressionRequest {
    private final AdSelectionConfig mAdSelectionConfig;
    private final long mAdSelectionId;

    public ReportImpressionRequest(long adSelectionId, AdSelectionConfig adSelectionConfig) {
        Objects.requireNonNull(adSelectionConfig);
        Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
        this.mAdSelectionId = adSelectionId;
        this.mAdSelectionConfig = adSelectionConfig;
    }

    public ReportImpressionRequest(long adSelectionId) {
        Preconditions.checkArgument(adSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
        this.mAdSelectionId = adSelectionId;
        this.mAdSelectionConfig = AdSelectionConfig.EMPTY;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public AdSelectionConfig getAdSelectionConfig() {
        return this.mAdSelectionConfig;
    }
}
