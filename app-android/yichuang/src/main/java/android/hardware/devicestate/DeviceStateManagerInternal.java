package android.hardware.devicestate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public abstract class DeviceStateManagerInternal {
    public abstract void enableDeviceStateAfterBoot(boolean z);

    public abstract int[] getSupportedStateIdentifiers();

    public abstract void notifyKeyguardShowOrSleep(boolean z);

    public abstract void setSecondaryDisplayKeepTurnOn(boolean z);
}
