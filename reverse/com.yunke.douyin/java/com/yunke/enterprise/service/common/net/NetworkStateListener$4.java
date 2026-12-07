package com.yunke.enterprise.service.common.net;
 class NetworkStateListener$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.net.NetworkStateListener this$0;

    NetworkStateListener$4(com.yunke.enterprise.service.common.net.NetworkStateListener p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            Throwable v0_0 = this.this$0;
            Throwable v0_2 = com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mresolveStatus(v0_0, com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fgetmContext(v0_0));
        } catch (Throwable v0_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "mDelayedCheck cause error ", v0_1);
            return;
        }
        if ((com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fgetsNetworkStatus(this.this$0) != null) && (v0_2 == com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fgetsNetworkStatus(this.this$0))) {
            return;
        } else {
            com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fputsNetworkStatus(this.this$0, v0_2);
            this.this$0.onStatusChanged(v0_2);
            return;
        }
    }
}
