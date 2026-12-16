package android.service.dreams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    @Override // android.service.dreams.FeatureFlags
    public boolean dismissDreamOnKeyguardDismiss() {
        return true;
    }

    @Override // android.service.dreams.FeatureFlags
    public boolean dreamHandlesBeingObscured() {
        return false;
    }

    @Override // android.service.dreams.FeatureFlags
    public boolean dreamHandlesConfirmKeys() {
        return false;
    }

    @Override // android.service.dreams.FeatureFlags
    public boolean dreamOverlayHost() {
        return false;
    }

    @Override // android.service.dreams.FeatureFlags
    public boolean dreamWakeRedirect() {
        return false;
    }
}
