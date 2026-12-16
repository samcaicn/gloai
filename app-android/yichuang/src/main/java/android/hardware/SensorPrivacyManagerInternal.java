package android.hardware;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public abstract class SensorPrivacyManagerInternal {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface OnSensorPrivacyChangedListener {
        void onSensorPrivacyChanged(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface OnUserSensorPrivacyChangedListener {
        void onSensorPrivacyChanged(int i, boolean z);
    }

    public abstract void addSensorPrivacyListener(int i, int i2, OnSensorPrivacyChangedListener onSensorPrivacyChangedListener);

    public abstract void addSensorPrivacyListenerForAllUsers(int i, OnUserSensorPrivacyChangedListener onUserSensorPrivacyChangedListener);

    public abstract boolean isSensorPrivacyEnabled(int i, int i2);

    public abstract void setPhysicalToggleSensorPrivacy(int i, int i2, boolean z);
}
