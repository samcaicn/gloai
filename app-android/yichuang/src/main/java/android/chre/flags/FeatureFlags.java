package android.chre.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface FeatureFlags {
    boolean abortIfNoContextHubFound();

    boolean bugFixReduceLockHoldingPeriod();

    boolean contextHubCallbackUuidEnabled();

    boolean flagLogNanoappLoadMetrics();

    boolean metricsReporterInTheDaemon();

    boolean reconnectHostEndpointsAfterHalRestart();

    boolean reduceLockHoldingPeriod();

    boolean reliableMessage();

    boolean reliableMessageDuplicateDetectionService();

    boolean reliableMessageImplementation();

    boolean reliableMessageRetrySupportService();

    boolean reliableMessageTestModeBehavior();

    boolean removeApWakeupMetricReportLimit();

    boolean waitForPreloadedNanoappStart();
}
