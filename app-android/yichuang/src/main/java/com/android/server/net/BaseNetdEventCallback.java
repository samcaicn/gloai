package com.android.server.net;

import android.net.INetdEventCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class BaseNetdEventCallback extends INetdEventCallback.Stub {
    public void onDnsEvent(int netId, int eventType, int returnCode, String hostname, String[] ipAddresses, int ipAddressesCount, long timestamp, int uid) {
    }

    public void onNat64PrefixEvent(int netId, boolean added, String prefixString, int prefixLength) {
    }

    public void onPrivateDnsValidationEvent(int netId, String ipAddress, String hostname, boolean validated) {
    }

    public void onConnectEvent(String ipAddr, int port, long timestamp, int uid) {
    }
}
