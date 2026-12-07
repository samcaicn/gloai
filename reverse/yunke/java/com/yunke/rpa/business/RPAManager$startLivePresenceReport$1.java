package com.yunke.rpa.business;
final class RPAManager$startLivePresenceReport$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    private synthetic Object L$0;
    int label;

    public RPAManager$startLivePresenceReport$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveTaskId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.RPAManager$startLivePresenceReport$1 v0_1 = new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1(this.$liveTaskId, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$startLivePresenceReport$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.m0 v4_0;
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v0_1 = this.label;
        try {
            if (v0_1 == null) {
                kotlin.e.b(p11);
                v4_0 = ((kotlinx.coroutines.m0) this.L$0);
                kotlinx.coroutines.g.b(v4_0, 0, 0, new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1$1(this.$liveTaskId, 0), 3, 0);
                if ((!kotlinx.coroutines.n0.e(v4_0)) || (!com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
                    return kotlin.l.a;
                } else {
                    this.L$0 = v4_0;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(60000, this) != v1) {
                        if (!com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
                            return kotlin.l.a;
                        } else {
                            Object v11_11 = this.$liveTaskId;
                            timber.log.Timber$a v0_6 = new com.yunke.rpa.data.h();
                            this.L$0 = v4_0;
                            this.label = 2;
                            if (v0_6.l(v11_11, this) == v1) {
                            }
                        }
                    }
                }
            } else {
                if (v0_1 == 1) {
                    timber.log.Timber$a v0_3 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p11);
                    v4_0 = v0_3;
                } else {
                    if (v0_1 != 2) {
                        kotlin.l v10_1 = new IllegalStateException;
                        v10_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_1;
                    } else {
                        v4_0 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p11);
                    }
                }
            }
        } catch (timber.log.Timber$a v0_7) {
            timber.log.Timber.a.s(v0_7);
        }
        return v1;
    }
}
