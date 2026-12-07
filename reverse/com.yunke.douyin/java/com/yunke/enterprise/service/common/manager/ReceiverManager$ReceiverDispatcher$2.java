package com.yunke.enterprise.service.common.manager;
 class ReceiverManager$ReceiverDispatcher$2 extends android.database.ContentObserver {
    final synthetic com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher this$0;

    ReceiverManager$ReceiverDispatcher$2(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p1, android.os.Handler p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onChange(boolean p4, android.net.Uri p5)
    {
        p4 = this.this$0;
        com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$monDataChange(p4, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$fgetcontext(p4), com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$fgettype(this.this$0), "", 0);
        return;
    }
}
