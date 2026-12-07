package com.yunke.enterprise.service.common.net;
 class NetworkStateListener$3 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.net.NetworkStateListener this$0;
    final synthetic android.content.Context val$context;

    public NetworkStateListener$3(com.yunke.enterprise.service.common.net.NetworkStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.net.NetworkStateListener.c(this.this$0).get()) {
            com.yunke.enterprise.service.common.net.NetworkStateListener.c(this.this$0).set(0);
            try {
                com.yunke.enterprise.service.common.net.NetworkStateListener.g(this.this$0, this.val$context);
                return;
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:NetworkStateListener", "unregisterInner cause error ", v0_2);
            }
        }
        return;
    }
}
