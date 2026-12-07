package com.yunke.helper.script.wechatTestDeadPowder;
final class WechatTestDeadPowderMsg$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg e;
    int f;

    WechatTestDeadPowderMsg$c(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d(this.e, 0, this);
    }
}
