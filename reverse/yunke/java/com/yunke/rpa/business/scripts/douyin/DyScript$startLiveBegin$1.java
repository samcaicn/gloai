package com.yunke.rpa.business.scripts.douyin;
final class DyScript$startLiveBegin$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $errorMessage;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;

    public DyScript$startLiveBegin$1(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$BooleanRef p2)
    {
        this.$errorMessage = p1;
        this.$isFailed = p2;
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
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("获取当前登录信息");
        if (!com.yunke.rpa.business.scripts.douyin.m.s()) {
            this.$errorMessage.element = "获取登录信息失败";
            this.$isFailed.element = 1;
        }
        return;
    }
}
