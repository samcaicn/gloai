package com.yunke.helper.stellar;
final class StellarManager$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.stellar.StellarManager b;
    int c;

    StellarManager$a(com.yunke.helper.stellar.StellarManager p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        kotlin.Result v2_5 = this.b.d(0, this);
        if (v2_5 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Result.box-impl(v2_5);
        } else {
            return v2_5;
        }
    }
}
