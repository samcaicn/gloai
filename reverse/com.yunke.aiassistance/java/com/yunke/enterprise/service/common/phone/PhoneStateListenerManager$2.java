package com.yunke.enterprise.service.common.phone;
 class PhoneStateListenerManager$2 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.phone.PhoneStateListenerManager this$0;

    PhoneStateListenerManager$2(com.yunke.enterprise.service.common.phone.PhoneStateListenerManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        if ("android.intent.action.SCREEN_ON".equals(p2.getAction())) {
            com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "onReceive screen on");
            com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.-$$Nest$mnotifyPhoneStateChanged(this.this$0, "SCREEN_ON");
        }
        return;
    }
}
