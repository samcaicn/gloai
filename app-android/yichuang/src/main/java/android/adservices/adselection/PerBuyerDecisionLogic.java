package android.adservices.adselection;

import android.adservices.common.AdTechIdentifier;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class PerBuyerDecisionLogic implements Parcelable {
    private final Map<AdTechIdentifier, DecisionLogic> mPerBuyerLogicMap;
    public static final PerBuyerDecisionLogic EMPTY = new PerBuyerDecisionLogic((Map<AdTechIdentifier, DecisionLogic>) Collections.emptyMap());
    public static final Parcelable.Creator<PerBuyerDecisionLogic> CREATOR = new Parcelable.Creator<PerBuyerDecisionLogic>() { // from class: android.adservices.adselection.PerBuyerDecisionLogic.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PerBuyerDecisionLogic createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new PerBuyerDecisionLogic(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PerBuyerDecisionLogic[] newArray(int size) {
            return new PerBuyerDecisionLogic[size];
        }
    };

    public PerBuyerDecisionLogic(Map<AdTechIdentifier, DecisionLogic> perBuyerLogicMap) {
        Objects.requireNonNull(perBuyerLogicMap);
        this.mPerBuyerLogicMap = perBuyerLogicMap;
    }

    private PerBuyerDecisionLogic(Parcel in) {
        this.mPerBuyerLogicMap = AdServicesParcelableUtil.readMapFromParcel(in, new AdSelectionConfig$$ExternalSyntheticLambda0(), DecisionLogic.class);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        AdServicesParcelableUtil.writeMapToParcel(dest, this.mPerBuyerLogicMap);
    }

    public int hashCode() {
        return Objects.hash(this.mPerBuyerLogicMap);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PerBuyerDecisionLogic)) {
            return false;
        }
        PerBuyerDecisionLogic logicMap = (PerBuyerDecisionLogic) o;
        return this.mPerBuyerLogicMap.equals(logicMap.getPerBuyerLogicMap());
    }

    public Map<AdTechIdentifier, DecisionLogic> getPerBuyerLogicMap() {
        return this.mPerBuyerLogicMap;
    }
}
