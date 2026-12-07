package com.yunke.enterprisep.service.impl;
 class UsageObserverManager$InnerUsageObserverManager$1 extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager this$0;
    final synthetic android.os.Messenger val$messenger;

    UsageObserverManager$InnerUsageObserverManager$1(com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager p1, android.os.Messenger p2)
    {
        this.this$0 = p1;
        this.val$messenger = p2;
        return;
    }

    public void onChange(android.content.ComponentName p3, android.content.ComponentName p4)
    {
        super.onChange(p3, p4);
        if ((com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager.-$$Nest$fgetsCompObserver(this.this$0) != null) && (this.val$messenger != null)) {
            android.os.Bundle v0_4 = new android.os.Bundle();
            v0_4.putParcelable("extra_parcelable_1", p3);
            v0_4.putParcelable("extra_parcelable_2", p4);
            android.os.Message v3_3 = new android.os.Message();
            v3_3.setData(v0_4);
            com.yunke.enterprise.service.common.aidl.CommonMessenger.sendMessage(this.val$messenger, v3_3);
        }
        return;
    }
}
