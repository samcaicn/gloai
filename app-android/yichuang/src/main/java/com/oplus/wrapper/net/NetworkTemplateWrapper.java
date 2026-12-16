package com.oplus.wrapper.net;

import android.net.NetworkIdentity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkTemplateWrapper {
    public static final int MATCH_CARRIER = 10;
    public static final int MATCH_MOBILE = 1;
    public static final int MATCH_WIFI = 4;
    private final android.net.NetworkTemplate mNetworkTemplate;

    public NetworkTemplateWrapper(android.net.NetworkTemplate networkTemplate) {
        this.mNetworkTemplate = networkTemplate;
    }

    public android.net.NetworkTemplate getNetworkTemplate() {
        return this.mNetworkTemplate;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NetworkTemplateWrapper)) {
            return false;
        }
        NetworkTemplateWrapper other = (NetworkTemplateWrapper) obj;
        if (this.mNetworkTemplate == null || other.getNetworkTemplate() == null) {
            return false;
        }
        return this.mNetworkTemplate.equals(other.getNetworkTemplate());
    }

    public int hashCode() {
        return this.mNetworkTemplate.hashCode();
    }

    public boolean matchesMobileType(String subscriberId, int subId) {
        NetworkIdentity probeIdent = new NetworkIdentity.Builder().setType(0).setSubscriberId(subscriberId).setMetered(true).setDefaultNetwork(true).setSubId(subId).build();
        return this.mNetworkTemplate.matches(probeIdent);
    }

    public int getMatchRule() {
        return this.mNetworkTemplate.getMatchRule();
    }

    public String getSubscriberId() {
        return this.mNetworkTemplate.getSubscriberId();
    }
}
