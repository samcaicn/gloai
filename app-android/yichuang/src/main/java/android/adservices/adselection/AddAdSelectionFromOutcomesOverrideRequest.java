package android.adservices.adselection;

import android.adservices.common.AdSelectionSignals;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AddAdSelectionFromOutcomesOverrideRequest {
    private final AdSelectionFromOutcomesConfig mAdSelectionFromOutcomesConfig;
    private final String mOutcomeSelectionLogicJs;
    private final AdSelectionSignals mOutcomeSelectionTrustedSignals;

    public AddAdSelectionFromOutcomesOverrideRequest(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, String outcomeSelectionLogicJs, AdSelectionSignals outcomeSelectionTrustedSignals) {
        Objects.requireNonNull(adSelectionFromOutcomesConfig);
        Objects.requireNonNull(outcomeSelectionLogicJs);
        Objects.requireNonNull(outcomeSelectionTrustedSignals);
        this.mAdSelectionFromOutcomesConfig = adSelectionFromOutcomesConfig;
        this.mOutcomeSelectionLogicJs = outcomeSelectionLogicJs;
        this.mOutcomeSelectionTrustedSignals = outcomeSelectionTrustedSignals;
    }

    public AdSelectionFromOutcomesConfig getAdSelectionFromOutcomesConfig() {
        return this.mAdSelectionFromOutcomesConfig;
    }

    public String getOutcomeSelectionLogicJs() {
        return this.mOutcomeSelectionLogicJs;
    }

    public AdSelectionSignals getOutcomeSelectionTrustedSignals() {
        return this.mOutcomeSelectionTrustedSignals;
    }
}
