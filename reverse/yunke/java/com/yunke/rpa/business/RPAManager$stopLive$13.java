package com.yunke.rpa.business;
final class RPAManager$stopLive$13 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $liveTaskId;
    final synthetic j4.a $onNotFoundCloseLiveButton;
    final synthetic j4.a $onSuccess;
    final synthetic Long $taskId;

    public RPAManager$stopLive$13(j4.a p1, j4.a p2, Long p3, String p4)
    {
        this.$onNotFoundCloseLiveButton = p1;
        this.$onSuccess = p2;
        this.$taskId = p3;
        this.$liveTaskId = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.rpa.business.scripts.facebook.e.c(this.$onNotFoundCloseLiveButton, this.$onSuccess, new com.yunke.rpa.business.RPAManager$stopLive$13$1(this.$taskId, this.$liveTaskId));
        return;
    }
}
