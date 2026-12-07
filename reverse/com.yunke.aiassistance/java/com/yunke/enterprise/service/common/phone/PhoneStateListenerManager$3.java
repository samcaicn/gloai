package com.yunke.enterprise.service.common.phone;
 class PhoneStateListenerManager$3 extends android.net.ConnectivityManager$NetworkCallback {
    private boolean ignoreFirst;
    final synthetic com.yunke.enterprise.service.common.phone.PhoneStateListenerManager this$0;

    PhoneStateListenerManager$3(com.yunke.enterprise.service.common.phone.PhoneStateListenerManager p1)
    {
        this.this$0 = p1;
        this.ignoreFirst = 1;
        return;
    }

    public void onAvailable(android.net.Network p2)
    {
        super.onAvailable(p2);
        if (!this.ignoreFirst) {
            com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "onAvailable network connected");
            com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.-$$Nest$mnotifyPhoneStateChanged(this.this$0, "NETWORK_CONNECTED");
            return;
        } else {
            this.ignoreFirst = 0;
            return;
        }
    }
}
