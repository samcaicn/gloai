package com.bytedance.android.livesdkapi.depend.event;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NetworkChangeEvent {
    public static final int NETWORK_MOBILE = 1;
    public static final int NETWORK_NO = 0;
    public static final int NETWORK_WIFI = 2;
    public int networkType;

    public NetworkChangeEvent(int i) {
        this.networkType = i;
    }
}
