package android.appwidget.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    @Override // android.appwidget.flags.FeatureFlags
    public boolean drawDataParcel() {
        return true;
    }

    @Override // android.appwidget.flags.FeatureFlags
    public boolean generatedPreviews() {
        return true;
    }

    @Override // android.appwidget.flags.FeatureFlags
    public boolean remoteAdapterConversion() {
        return false;
    }

    @Override // android.appwidget.flags.FeatureFlags
    public boolean removeAppWidgetServiceIoFromCriticalPath() {
        return true;
    }

    @Override // android.appwidget.flags.FeatureFlags
    public boolean supportResumeRestoreAfterReboot() {
        return false;
    }

    @Override // android.appwidget.flags.FeatureFlags
    public boolean throttleWidgetUpdates() {
        return false;
    }
}
