package com.yunke.enterprise.service.common.net;
 class NetworkStateListener$2 extends android.net.ConnectivityManager$NetworkCallback {
    final synthetic com.yunke.enterprise.service.common.net.NetworkStateListener this$0;
    final synthetic android.content.Context val$context;

    NetworkStateListener$2(com.yunke.enterprise.service.common.net.NetworkStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void onAvailable(android.net.Network p3)
    {
        super.onAvailable(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:NetworkStateListener", new StringBuilder("onAvailable: ").append(p3).toString());
        try {
            com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mupdateStatus(this.this$0, this.val$context);
        } catch (Throwable v3_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "onAvailable cause error ", v3_2);
        }
        return;
    }

    public void onCapabilitiesChanged(android.net.Network p2, android.net.NetworkCapabilities p3)
    {
        super.onCapabilitiesChanged(p2, p3);
        try {
            com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mupdateStatus(this.this$0, this.val$context);
        } catch (Throwable v2_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "onCapabilitiesChanged cause error ", v2_2);
        }
        return;
    }

    public void onLost(android.net.Network p3)
    {
        super.onLost(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:NetworkStateListener", new StringBuilder("onLost: ").append(p3).toString());
        try {
            com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mupdateStatus(this.this$0, this.val$context);
        } catch (Throwable v3_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "onLost cause error ", v3_2);
        }
        return;
    }
}
