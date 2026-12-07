package com.yunke.helper.script.util;
final class MultipleAccountSelectionSuspendUtil$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil e;
    int f;

    MultipleAccountSelectionSuspendUtil$j(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.d = p3;
        this.f = (this.f | -2147483648);
        return this.e.C(0, 0, this);
    }
}
