package com.yunke.rpa.business.scripts.custom;
final class CustomLivePlatformListener$startTimerCheck$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $appPackage;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.scripts.custom.d this$0;

    public CustomLivePlatformListener$startTimerCheck$1(com.yunke.rpa.business.scripts.custom.d p1, com.yunke.api.live.model.LivePlatform p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$appPackage = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$startTimerCheck$1 v0_1 = new com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$startTimerCheck$1(this.this$0, this.$livePlatform, this.$appPackage, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$startTimerCheck$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.api.live.model.LivePlatform v7_4;
        com.yunke.api.live.model.LivePlatform v1_1;
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.LivePlatform v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            v7_4 = ((kotlinx.coroutines.m0) this.L$0);
            if (kotlinx.coroutines.n0.e(v7_4)) {
                this.L$0 = v7_4;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(5000, this) != v0_0) {
                    v1_1 = v7_4;
                    com.yunke.api.live.model.LivePlatform v7_5 = this.this$0;
                    long v4_1 = this.$livePlatform;
                    String v5 = this.$appPackage;
                    this.L$0 = v1_1;
                    this.label = 2;
                    p7 = com.yunke.rpa.business.scripts.custom.d.c(v7_5, v4_1, v5, this);
                    if (p7 == v0_0) {
                        return v0_0;
                    } else {
                        if (!((Boolean) p7).booleanValue()) {
                            v7_4 = v1_1;
                        } else {
                            this.this$0.b.invoke(d4.a.a(1), this.$livePlatform, this.$appPackage);
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p7);
            } else {
                if (v1_3 != 2) {
                    String v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
