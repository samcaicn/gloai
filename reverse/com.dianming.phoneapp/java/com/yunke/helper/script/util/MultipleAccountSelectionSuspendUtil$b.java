package com.yunke.helper.script.util;
final class MultipleAccountSelectionSuspendUtil$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil d;
    int e;

    MultipleAccountSelectionSuspendUtil$b(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.c = p3;
        this.e = (this.e | -2147483648);
        return this.d.e(0, 0, 0, this);
    }
}
