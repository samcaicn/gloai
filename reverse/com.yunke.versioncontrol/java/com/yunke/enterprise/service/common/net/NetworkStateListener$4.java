package com.yunke.enterprise.service.common.net;
 class NetworkStateListener$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.net.NetworkStateListener this$0;

    public NetworkStateListener$4(com.yunke.enterprise.service.common.net.NetworkStateListener p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        Throwable v0_0 = this.this$0;
        Throwable v0_2 = com.yunke.enterprise.service.common.net.NetworkStateListener.f(v0_0, com.yunke.enterprise.service.common.net.NetworkStateListener.a(v0_0));
        if (com.yunke.enterprise.service.common.net.NetworkStateListener.b(this.this$0) != null) {
            if (v0_2 == com.yunke.enterprise.service.common.net.NetworkStateListener.b(this.this$0)) {
                return;
            } else {
            }
        }
        com.yunke.enterprise.service.common.net.NetworkStateListener.d(this.this$0, v0_2);
        this.this$0.onStatusChanged(v0_2);
        return;
    }
}
