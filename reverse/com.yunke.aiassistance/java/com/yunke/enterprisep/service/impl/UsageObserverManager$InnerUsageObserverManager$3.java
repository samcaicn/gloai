package com.yunke.enterprisep.service.impl;
 class UsageObserverManager$InnerUsageObserverManager$3 extends com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver {
    final synthetic com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager this$0;
    final synthetic android.os.Messenger val$messenger;

    UsageObserverManager$InnerUsageObserverManager$3(com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager p1, android.os.Messenger p2)
    {
        this.this$0 = p1;
        this.val$messenger = p2;
        return;
    }

    public void onChange(String p3, String p4)
    {
        super.onChange(p3, p4);
        if ((com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager.-$$Nest$fgetsCompObserver(this.this$0) != null) && (this.val$messenger != null)) {
            android.os.Bundle v0_4 = new android.os.Bundle();
            v0_4.putString("extra_string_1", p3);
            v0_4.putString("extra_string_2", p4);
            android.os.Message v3_3 = new android.os.Message();
            v3_3.setData(v0_4);
            com.yunke.enterprise.service.common.aidl.CommonMessenger.sendMessage(this.val$messenger, v3_3);
        }
        return;
    }
}
