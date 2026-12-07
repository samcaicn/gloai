package com.yunke.api.home;
final class UserConfigSyncManager$uploadOwned$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.api.home.UserConfigSyncManager this$0;

    public UserConfigSyncManager$uploadOwned$1(com.yunke.api.home.UserConfigSyncManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.api.home.UserConfigSyncManager.g(this.this$0, 0, this);
    }
}
