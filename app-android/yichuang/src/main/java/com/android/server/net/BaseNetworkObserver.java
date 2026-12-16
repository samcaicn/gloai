package com.android.server.net;

import android.net.INetworkManagementEventObserver;
import android.net.LinkAddress;
import android.net.RouteInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class BaseNetworkObserver extends INetworkManagementEventObserver.Stub {
    public void interfaceStatusChanged(String iface, boolean up) {
    }

    public void interfaceRemoved(String iface) {
    }

    public void addressUpdated(String iface, LinkAddress address) {
    }

    public void addressRemoved(String iface, LinkAddress address) {
    }

    public void interfaceLinkStateChanged(String iface, boolean up) {
    }

    public void interfaceAdded(String iface) {
    }

    public void interfaceClassDataActivityChanged(int label, boolean active, long tsNanos, int uid) {
    }

    public void limitReached(String limitName, String iface) {
    }

    public void interfaceDnsServerInfo(String iface, long lifetime, String[] servers) {
    }

    public void routeUpdated(RouteInfo route) {
    }

    public void routeRemoved(RouteInfo route) {
    }
}
