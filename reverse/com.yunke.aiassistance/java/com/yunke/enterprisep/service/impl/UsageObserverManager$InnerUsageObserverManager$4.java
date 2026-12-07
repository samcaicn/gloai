package com.yunke.enterprisep.service.impl;
 class UsageObserverManager$InnerUsageObserverManager$4 implements android.os.IBinder$DeathRecipient {
    final synthetic com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager this$0;
    final synthetic android.os.Messenger val$messenger;

    UsageObserverManager$InnerUsageObserverManager$4(com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager p1, android.os.Messenger p2)
    {
        this.this$0 = p1;
        this.val$messenger = p2;
        return;
    }

    public void binderDied()
    {
        this.val$messenger.getBinder().unlinkToDeath(this, 0);
        this.this$0.unregisterPackage();
        return;
    }
}
