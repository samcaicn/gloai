package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class BatteryManagerInternal {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public interface ChargingPolicyChangeListener {
        void onChargingPolicyChanged(int i);
    }

    public abstract int getBatteryChargeCounter();

    public abstract int getBatteryFullCharge();

    public abstract int getBatteryHealth();

    public abstract int getBatteryLevel();

    public abstract boolean getBatteryLevelLow();

    public abstract int getChargingPolicy();

    public abstract int getInvalidCharger();

    public abstract int getPlugType();

    public abstract boolean isPowered(int i);

    public abstract void registerChargingPolicyChangeListener(ChargingPolicyChangeListener chargingPolicyChangeListener);

    public abstract void resetBattery(boolean z);

    public abstract void setBatteryLevel(int i, boolean z);

    public abstract void setChargerAcOnline(boolean z, boolean z2);

    public abstract void suspendBatteryInput();

    public abstract void unplugBattery(boolean z);
}
