package com.yunke.helper.ui.newMain.material.sync;
final class MaterialSyncer$syncOnce$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.newMain.material.sync.MaterialSyncer b;
    int c;

    MaterialSyncer$syncOnce$1(com.yunke.helper.ui.newMain.material.sync.MaterialSyncer p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.h(0, this);
    }
}
