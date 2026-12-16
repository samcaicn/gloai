package com.android.sdksandbox.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean firstAndLastSdkSandboxUidPublic() {
        return true;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean getEffectiveTargetSdkVersionApi() {
        return false;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean sandboxActivitySdkBasedContext() {
        return true;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean sandboxClientImportanceListener() {
        return false;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean sdkSandboxDexVerifier() {
        return false;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean sdkSandboxInstrumentationInfo() {
        return false;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean sdkSandboxUidToAppUidApi() {
        return true;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean selinuxInputSelector() {
        return true;
    }

    @Override // com.android.sdksandbox.flags.FeatureFlags
    public boolean selinuxSdkSandboxAudit() {
        return true;
    }
}
