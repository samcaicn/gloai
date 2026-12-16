package android.net;

import java.net.InetAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RouteInfoWrapper {
    public static RouteInfo newRouteInfo(IpPrefix destination, InetAddress gateway, String iface, int type) {
        return new RouteInfo(destination, gateway, iface, type);
    }
}
