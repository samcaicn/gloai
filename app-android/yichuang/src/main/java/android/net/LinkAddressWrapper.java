package android.net;

import java.net.InetAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LinkAddressWrapper {
    public static LinkAddress newLinkAddress(InetAddress address, int prefixLength) {
        return new LinkAddress(address, prefixLength);
    }

    public static boolean isGlobalPreferred(LinkAddress address) {
        return address.isGlobalPreferred();
    }

    public static boolean isIpv4(LinkAddress address) {
        return address.isIpv4();
    }
}
