package com.yunke.helper.script.rgx;
final class RgxTestMsg$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.rgx.RgxTestMsg b;
    int c;

    RgxTestMsg$a(com.yunke.helper.script.rgx.RgxTestMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.d(0, 0, this);
    }
}
