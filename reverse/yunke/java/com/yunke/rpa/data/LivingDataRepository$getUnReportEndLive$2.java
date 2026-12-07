package com.yunke.rpa.data;
final class LivingDataRepository$getUnReportEndLive$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LivingDataRepository$getUnReportEndLive$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.data.LivingDataRepository$getUnReportEndLive$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.LivingDataRepository$getUnReportEndLive$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.List v1_7 = new IllegalStateException;
            v1_7("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_7;
        } else {
            kotlin.e.b(p2);
            try {
                return com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().endLiveDao().findUnUploadList(0, 10);
            } catch (java.util.List v1_5) {
                timber.log.Timber.a.s(v1_5);
                return kotlin.collections.o.j();
            }
        }
    }
}
