package com.oplus.wrapper.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkTemplate {
    private final android.net.NetworkTemplate mNetworkTemplate;

    public NetworkTemplate(android.net.NetworkTemplate networkTemplate) {
        this.mNetworkTemplate = networkTemplate;
    }

    public static NetworkTemplate buildTemplateMobileAll(String subscriberId) {
        android.net.NetworkTemplate networkTemplate = android.net.NetworkTemplate.buildTemplateMobileAll(subscriberId);
        if (networkTemplate == null) {
            return null;
        }
        return new NetworkTemplate(networkTemplate);
    }

    public static NetworkTemplate buildTemplateWifiWildcard() {
        android.net.NetworkTemplate networkTemplate = android.net.NetworkTemplate.buildTemplateWifiWildcard();
        if (networkTemplate == null) {
            return null;
        }
        return new NetworkTemplate(networkTemplate);
    }

    public android.net.NetworkTemplate getNetworkTemplate() {
        return this.mNetworkTemplate;
    }
}
