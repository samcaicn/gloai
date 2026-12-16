package com.android.sdksandbox.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface FeatureFlags {
    boolean firstAndLastSdkSandboxUidPublic();

    boolean getEffectiveTargetSdkVersionApi();

    boolean sandboxActivitySdkBasedContext();

    boolean sandboxClientImportanceListener();

    boolean sdkSandboxDexVerifier();

    boolean sdkSandboxInstrumentationInfo();

    boolean sdkSandboxUidToAppUidApi();

    boolean selinuxInputSelector();

    boolean selinuxSdkSandboxAudit();
}
