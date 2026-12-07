package com.yunke.rpa.data;
final class LivingDataRepository$findBarrage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $msg;
    final synthetic int $msgType;
    final synthetic long $taskId;
    int label;

    public LivingDataRepository$findBarrage$2(long p1, String p3, int p4, kotlin.coroutines.c p5)
    {
        this.$taskId = p1;
        this.$msg = p3;
        this.$msgType = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.data.LivingDataRepository$findBarrage$2(this.$taskId, this.$msg, this.$msgType, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.LivingDataRepository$findBarrage$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v3_5 = new IllegalStateException;
            v3_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_5;
        } else {
            kotlin.e.b(p4);
            try {
                return com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao().findBarrage(this.$taskId, this.$msg, this.$msgType);
            } catch (int v3_3) {
                timber.log.Timber.a.s(v3_3);
                return 0;
            }
        }
    }
}
