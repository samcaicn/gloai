package android.hardware.display;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusDisplayManagerInternalEx {
    void blockScreenOnByBiometrics(String str);

    int getScreenState();

    boolean hasBiometricsBlockedReason(String str);

    boolean isBlockDisplayByBiometrics();

    boolean isBlockScreenOnByBiometrics();

    void removeFaceBlockReasonFromBlockReasonList();

    void setUseProximityForceSuspend(boolean z);

    void unblockScreenOnByBiometrics(String str);
}
