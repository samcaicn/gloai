package com.yunke.enterprise.service.common.manager;
 class ReceiverManager$ReceiverDispatcher$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher this$0;

    ReceiverManager$ReceiverDispatcher$1(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        String v0 = p5.getAction();
        if (v0 != null) {
            com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher v1 = this.this$0;
            com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$monDataChange(v1, p4, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$fgettype(v1), v0, p5);
            return;
        } else {
            return;
        }
    }
}
