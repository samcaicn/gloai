package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import com.android.internal.util.Preconditions;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PersistAdSelectionResultRequest {
    private final long mAdSelectionId;
    private final byte[] mAdSelectionResult;
    private final AdTechIdentifier mSeller;

    private PersistAdSelectionResultRequest(long adSelectionId, AdTechIdentifier seller, byte[] adSelectionResult) {
        this.mAdSelectionId = adSelectionId;
        this.mSeller = seller;
        this.mAdSelectionResult = adSelectionResult;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public long getAdSelectionDataId() {
        return this.mAdSelectionId;
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public byte[] getAdSelectionResult() {
        if (Objects.isNull(this.mAdSelectionResult)) {
            return null;
        }
        return Arrays.copyOf(this.mAdSelectionResult, this.mAdSelectionResult.length);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mAdSelectionId;
        private byte[] mAdSelectionResult;
        private AdTechIdentifier mSeller;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdSelectionDataId(long adSelectionDataId) {
            this.mAdSelectionId = adSelectionDataId;
            return this;
        }

        public Builder setSeller(AdTechIdentifier seller) {
            this.mSeller = seller;
            return this;
        }

        public Builder setAdSelectionResult(byte[] adSelectionResult) {
            if (!Objects.isNull(adSelectionResult)) {
                this.mAdSelectionResult = Arrays.copyOf(adSelectionResult, adSelectionResult.length);
            } else {
                this.mAdSelectionResult = null;
            }
            return this;
        }

        public PersistAdSelectionResultRequest build() {
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new PersistAdSelectionResultRequest(this.mAdSelectionId, this.mSeller, this.mAdSelectionResult);
        }
    }
}
