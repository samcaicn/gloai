package com.yunke.earphonehub;
public interface IEarphoneHubCallback implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.earphonehub.IEarphoneHubCallback";

    public abstract void onAvailabilityChanged(com.yunke.earphonehub.HubAvailability p0);

    public abstract void onButtonEvent(com.yunke.earphonehub.ButtonEvent p0);

    public abstract void onButtonFocusChanged(boolean p0, int p1);

    public abstract void onRecordingChanged(com.yunke.earphonehub.RecordingInfo p0);

    public abstract void onSessionRevoked(int p0);

    public abstract void onStateChanged(com.yunke.earphonehub.EarphoneState p0);
}
