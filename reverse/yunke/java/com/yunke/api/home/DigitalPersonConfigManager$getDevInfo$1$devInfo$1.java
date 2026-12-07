package com.yunke.api.home;
final class DigitalPersonConfigManager$getDevInfo$1$devInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;

    public DigitalPersonConfigManager$getDevInfo$1$devInfo$1(kotlin.coroutines.c p2)
    {
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p1)
    {
        this = new com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1$devInfo$1;
        this(p1);
        return this;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1$devInfo$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.api.home.DigitalPersonConfigManager.a(com.yunke.api.home.DigitalPersonConfigManager.a);
            this.label = 1;
            IllegalStateException v3_1 = com.yunke.base.data.a$a.a(v4_3, 0, this, 1, 0);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
