package android.adservices.adselection;

import android.adservices.common.AdSelectionSignals;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AddAdSelectionOverrideRequest {
    private final AdSelectionConfig mAdSelectionConfig;
    private final String mDecisionLogicJs;
    private final PerBuyerDecisionLogic mPerBuyerDecisionLogic;
    private final AdSelectionSignals mTrustedScoringSignals;

    public AddAdSelectionOverrideRequest(AdSelectionConfig adSelectionConfig, String decisionLogicJs, AdSelectionSignals trustedScoringSignals, PerBuyerDecisionLogic perBuyerDecisionLogic) {
        Objects.requireNonNull(adSelectionConfig);
        Objects.requireNonNull(decisionLogicJs);
        Objects.requireNonNull(trustedScoringSignals);
        Objects.requireNonNull(perBuyerDecisionLogic);
        this.mAdSelectionConfig = adSelectionConfig;
        this.mDecisionLogicJs = decisionLogicJs;
        this.mTrustedScoringSignals = trustedScoringSignals;
        this.mPerBuyerDecisionLogic = perBuyerDecisionLogic;
    }

    public AddAdSelectionOverrideRequest(AdSelectionConfig adSelectionConfig, String decisionLogicJs, AdSelectionSignals trustedScoringSignals) {
        this(adSelectionConfig, decisionLogicJs, trustedScoringSignals, PerBuyerDecisionLogic.EMPTY);
    }

    public AdSelectionConfig getAdSelectionConfig() {
        return this.mAdSelectionConfig;
    }

    public String getDecisionLogicJs() {
        return this.mDecisionLogicJs;
    }

    public AdSelectionSignals getTrustedScoringSignals() {
        return this.mTrustedScoringSignals;
    }

    public PerBuyerDecisionLogic getPerBuyerDecisionLogic() {
        return this.mPerBuyerDecisionLogic;
    }
}
