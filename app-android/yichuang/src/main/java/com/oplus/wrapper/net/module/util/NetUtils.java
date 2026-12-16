package com.oplus.wrapper.net.module.util;

import android.net.RouteInfo;
import java.net.InetAddress;
import java.util.Collection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetUtils {
    public static RouteInfo selectBestRoute(Collection<RouteInfo> routes, InetAddress dest) {
        return com.android.net.module.util.NetUtils.selectBestRoute(routes, dest);
    }
}
