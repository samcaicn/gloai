package com.oplus.wrapper.net;

import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkCapabilities {
    private final android.net.NetworkCapabilities mNetworkCapabilities;

    public NetworkCapabilities(android.net.NetworkCapabilities networkCapabilities) {
        this.mNetworkCapabilities = networkCapabilities;
    }

    public String getSsid() {
        return this.mNetworkCapabilities.getSsid();
    }

    public Set<Integer> getSubscriptionIds() {
        return this.mNetworkCapabilities.getSubscriptionIds();
    }
}
