package com.android.server.backup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface FeatureFlags {
    boolean enableClearPipeAfterRestoreFile();

    boolean enableIncreaseDatatypesForAgentLogging();

    boolean enableIncreasedBmmLoggingForRestoreAtInstall();

    boolean enableMaxSizeWritesToPipes();

    boolean enableMetricsSystemBackupAgents();

    boolean enableSkippingRestoreLaunchedApps();

    boolean enableVToURestoreForSystemComponentsInAllowlist();
}
