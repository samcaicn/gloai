package com.yunke.live.business;
final class DirectorController$stopLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.DirectorController this$0;

    public DirectorController$stopLive$1(com.yunke.live.business.DirectorController p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.DirectorController$stopLive$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.DirectorController$stopLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(20000, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        kotlin.l v3_2 = this.this$0;
        try {
            if (com.yunke.live.business.DirectorController.a(v3_2) == null) {
                kotlin.l v3_3 = com.yunke.live.business.DirectorController.b(v3_2);
                if (v3_3 != null) {
                    v3_3.release();
                }
            }
        } catch (kotlin.l v3_4) {
            timber.log.Timber.a.s(v3_4);
        }
        return kotlin.l.a;
    }
}
