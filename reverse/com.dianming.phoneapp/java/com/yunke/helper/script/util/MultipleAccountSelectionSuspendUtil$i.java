package com.yunke.helper.script.util;
final class MultipleAccountSelectionSuspendUtil$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    boolean d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil f;
    int g;

    MultipleAccountSelectionSuspendUtil$i(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return this.f.A(0, 0, 0, this);
    }
}
