package android.net.vcn;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface FeatureFlags {
    boolean allowDisableIpsecLossDetector();

    boolean enforceMainUser();

    boolean evaluateIpsecLossOnLpNcChange();

    boolean handleSeqNumLeap();

    boolean networkMetricMonitor();

    boolean safeModeConfig();

    boolean safeModeTimeoutConfig();

    boolean validateNetworkOnIpsecLoss();
}
