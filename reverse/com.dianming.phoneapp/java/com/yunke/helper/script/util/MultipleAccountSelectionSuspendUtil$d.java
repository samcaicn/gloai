package com.yunke.helper.script.util;
final class MultipleAccountSelectionSuspendUtil$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil b;
    int c;

    MultipleAccountSelectionSuspendUtil$d(com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.b(this.b, 0, this);
    }
}
