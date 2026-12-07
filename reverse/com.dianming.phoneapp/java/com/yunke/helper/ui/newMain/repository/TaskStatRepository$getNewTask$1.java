package com.yunke.helper.ui.newMain.repository;
final class TaskStatRepository$getNewTask$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.newMain.repository.TaskStatRepository b;
    int c;

    TaskStatRepository$getNewTask$1(com.yunke.helper.ui.newMain.repository.TaskStatRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.a(0, 0, 0, this);
    }
}
