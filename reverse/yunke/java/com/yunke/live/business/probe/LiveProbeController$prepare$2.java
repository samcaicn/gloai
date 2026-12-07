package com.yunke.live.business.probe;
final class LiveProbeController$prepare$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.base.YKAppContext $context;
    final synthetic String $id;
    int label;

    public LiveProbeController$prepare$2(com.yunke.base.YKAppContext p1, String p2, kotlin.coroutines.c p3)
    {
        this.$context = p1;
        this.$id = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.probe.LiveProbeController$prepare$2(this.$context, this.$id, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.probe.LiveProbeController$prepare$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.base.probe.h.a.a(this.$context, this.$id);
            return kotlin.l.a;
        }
    }
}
