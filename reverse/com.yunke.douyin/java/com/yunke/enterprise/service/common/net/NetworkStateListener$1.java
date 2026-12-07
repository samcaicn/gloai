package com.yunke.enterprise.service.common.net;
 class NetworkStateListener$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.net.NetworkStateListener this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$sticky;

    NetworkStateListener$1(com.yunke.enterprise.service.common.net.NetworkStateListener p1, android.content.Context p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$sticky = p3;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$fgetsRegister(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mregisterInner(this.this$0, this.val$context);
            } catch (com.yunke.enterprise.service.common.net.NetworkStateListener v0_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "registerInner cause error ", v0_3);
                return;
            }
            if (!this.val$sticky) {
                return;
            } else {
                com.yunke.enterprise.service.common.net.NetworkStateListener.-$$Nest$mupdateStatus(this.this$0, this.val$context);
                return;
            }
        } else {
            return;
        }
    }
}
