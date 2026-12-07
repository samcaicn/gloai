package com.yunke.home.data;
final class HBXDataRepository$startCloudBroadcast$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $needQa;
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.home.data.HBXDataRepository this$0;

    public HBXDataRepository$startCloudBroadcast$2$1(com.yunke.home.data.HBXDataRepository p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        this.$needQa = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.HBXDataRepository$startCloudBroadcast$2$1(this.this$0, this.$scriptId, this.$needQa, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HBXDataRepository$startCloudBroadcast$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            com.yunke.home.data.d v3 = com.yunke.home.data.HBXDataRepository.a(this.this$0);
            int v4 = this.$scriptId;
            int v5 = this.$needQa;
            this.label = 1;
            IllegalStateException v10_1 = com.yunke.home.data.e.c(v3, v4, v5, 0, this, 4, 0);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}
