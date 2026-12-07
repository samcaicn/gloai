package com.yunke.enterprise.service.common.phone;
public interface PhoneStateListenerManager$PhoneStateListener {
    public static final String STATE_NETWORK_CONNECTED = "NETWORK_CONNECTED";
    public static final String STATE_SCREEN_ON = "SCREEN_ON";

    public abstract void onPhoneStateChanged(String p0);
}
