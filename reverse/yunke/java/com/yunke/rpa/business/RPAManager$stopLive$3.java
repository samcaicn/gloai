package com.yunke.rpa.business;
final class RPAManager$stopLive$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $liveTaskId;
    final synthetic j4.a $onNotFoundCloseLiveButton;
    final synthetic j4.a $onSuccess;
    final synthetic Long $taskId;

    public RPAManager$stopLive$3(Long p1, j4.a p2, j4.a p3, String p4)
    {
        this.$taskId = p1;
        this.$onNotFoundCloseLiveButton = p2;
        this.$onSuccess = p3;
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
        Long v0 = this.$taskId;
        com.yunke.rpa.business.scripts.douyin.m.f(v0, this.$onNotFoundCloseLiveButton, this.$onSuccess, new com.yunke.rpa.business.RPAManager$stopLive$3$1(v0, this.$liveTaskId));
        return;
    }
}
