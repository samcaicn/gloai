package com.yunke.helper.script.wechatTestDeadPowder;
final class WechatTestDeadPowderMsg$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    boolean b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg d;
    int e;

    WechatTestDeadPowderMsg$h(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.I(0, 0, this);
    }
}
