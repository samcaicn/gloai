package com.yunke.helper.script.wechatTestDeadPowder;
final class WechatTestDeadPowderMsg$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg d;
    int e;

    WechatTestDeadPowderMsg$i(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.o(this.d, 0, this);
    }
}
