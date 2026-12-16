package android.adservices.adselection;

import com.android.internal.util.Preconditions;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdSelectionDataOutcome {
    private final byte[] mAdSelectionData;
    private final long mAdSelectionId;

    private GetAdSelectionDataOutcome(long adSelectionId, byte[] adSelectionData) {
        this.mAdSelectionId = adSelectionId;
        this.mAdSelectionData = adSelectionData;
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public long getAdSelectionDataId() {
        return this.mAdSelectionId;
    }

    public byte[] getAdSelectionData() {
        if (Objects.isNull(this.mAdSelectionData)) {
            return null;
        }
        return Arrays.copyOf(this.mAdSelectionData, this.mAdSelectionData.length);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private byte[] mAdSelectionData;
        private long mAdSelectionId;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdSelectionData(byte[] adSelectionData) {
            if (!Objects.isNull(adSelectionData)) {
                this.mAdSelectionData = Arrays.copyOf(adSelectionData, adSelectionData.length);
            } else {
                this.mAdSelectionData = null;
            }
            return this;
        }

        public GetAdSelectionDataOutcome build() {
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new GetAdSelectionDataOutcome(this.mAdSelectionId, this.mAdSelectionData);
        }
    }
}
