package com.yunke.home.ui;
final class MainViewModel$bindSessionIfNeeded$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $bound;
    int label;

    public MainViewModel$bindSessionIfNeeded$1$1(String p1, kotlin.coroutines.c p2)
    {
        this.$bound = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$1(this.$bound, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            com.yunke.base.data.d.D(com.yunke.base.data.d.a, this.$bound, 0, 2, 0);
            return kotlin.l.a;
        }
    }
}
