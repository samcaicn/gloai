package com.yunke.api.home;
final class DigitalPersonConfigManager$getDevInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DigitalPersonConfigManager$getDevInfo$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p5);
                timber.log.Timber$a v5_5 = new com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1$devInfo$1(0);
                this.label = 1;
                p5 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v5_5, this, 1, 0);
                if (p5 == v0) {
                    return v0;
                }
            } else {
                if (v1 != 1) {
                    com.yunke.api.home.DigitalPersonConfigManager v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.yunke.api.home.DigitalPersonConfigManager v4_3) {
            timber.log.Timber.a.s(v4_3);
            return 0;
        }
        if (!((com.yunke.api.home.model.HBXDevInfo) p5).isValid()) {
            return 0;
        } else {
            com.yunke.api.home.DigitalPersonConfigManager.b(com.yunke.api.home.DigitalPersonConfigManager.a, ((com.yunke.api.home.model.HBXDevInfo) p5));
            return ((com.yunke.api.home.model.HBXDevInfo) p5);
        }
    }
}
