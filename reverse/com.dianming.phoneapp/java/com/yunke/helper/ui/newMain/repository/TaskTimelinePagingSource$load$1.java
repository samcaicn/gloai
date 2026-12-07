package com.yunke.helper.ui.newMain.repository;
final class TaskTimelinePagingSource$load$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource e;
    int f;

    TaskTimelinePagingSource$load$1(com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.load(0, this);
    }
}
