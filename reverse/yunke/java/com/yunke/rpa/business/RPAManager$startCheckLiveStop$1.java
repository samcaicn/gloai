package com.yunke.rpa.business;
final class RPAManager$startCheckLiveStop$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    private synthetic Object L$0;
    int label;

    public RPAManager$startCheckLiveStop$1(com.yunke.api.live.model.LiveInfo p1, kotlin.coroutines.c p2)
    {
        this.$liveInfo = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.RPAManager$startCheckLiveStop$1 v0_1 = new com.yunke.rpa.business.RPAManager$startCheckLiveStop$1(this.$liveInfo, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$startCheckLiveStop$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
            if ((kotlinx.coroutines.n0.e(v1_1)) && ((com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) && (com.yunke.rpa.YKRpaService.Companion.getInstance().isLiving()))) {
                this.L$0 = v1_1;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(60000, this) == v0) {
                    return v0;
                } else {
                    if ((com.yunke.rpa.YKRpaService.Companion.getInstance().isLiving()) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
                        com.yunke.rpa.business.RPAManager$startCheckLiveStop$1$2 v6_12 = com.yunke.rpa.business.b.a[this.$liveInfo.getTaskInfo().getLivePlatform().ordinal()];
                        if (v6_12 == 1) {
                            com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startCheckLiveStop$1$1(this.$liveInfo));
                        } else {
                            if (v6_12 == 4) {
                                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startCheckLiveStop$1$2(this.$liveInfo));
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
