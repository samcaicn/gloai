package com.yunke.home.data;
final class HBXDataRepository$getStreamInfoByRoom$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $roomId;
    int label;
    final synthetic com.yunke.home.data.HBXDataRepository this$0;

    public HBXDataRepository$getStreamInfoByRoom$2$1(com.yunke.home.data.HBXDataRepository p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.HBXDataRepository$getStreamInfoByRoom$2$1(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HBXDataRepository$getStreamInfoByRoom$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.data.HBXDataRepository.a(this.this$0);
            int v1_1 = this.$roomId;
            this.label = 1;
            IllegalStateException v3_1 = com.yunke.home.data.e.a(v4_3, v1_1, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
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
