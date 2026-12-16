package android.location.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface FeatureFlags {
    boolean enableLocationBypass();

    boolean fixServiceWatcher();

    boolean geoidHeightsViaAltitudeHal();

    boolean gnssApiMeasurementRequestWorkSource();

    boolean gnssApiNavicL1();

    boolean gnssConfigurationFromResource();

    boolean locationBypass();

    boolean locationValidation();

    boolean newGeocoder();

    boolean releaseSuplConnectionOnTimeout();

    boolean replaceFutureElapsedRealtimeJni();

    boolean subscriptionsChangedListenerThread();
}
