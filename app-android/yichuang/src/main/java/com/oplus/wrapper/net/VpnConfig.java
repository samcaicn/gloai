package com.oplus.wrapper.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VpnConfig {
    private final com.android.internal.net.VpnConfig mVpnConfig;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VpnConfig(com.android.internal.net.VpnConfig vpnConfig) {
        this.mVpnConfig = vpnConfig;
    }

    public boolean getLegacy() {
        return this.mVpnConfig.legacy;
    }
}
