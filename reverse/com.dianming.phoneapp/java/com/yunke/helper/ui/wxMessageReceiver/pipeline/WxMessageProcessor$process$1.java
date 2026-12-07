package com.yunke.helper.ui.wxMessageReceiver.pipeline;
final class WxMessageProcessor$process$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor d;
    int e;

    WxMessageProcessor$process$1(com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.m(0, this);
    }
}
