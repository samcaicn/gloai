package com.yunke.rpa.data;
final class HBXDataRepository$stopLiveStream$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.rpa.data.b this$0;

    public HBXDataRepository$stopLiveStream$2$1(int p1, com.yunke.rpa.data.b p2, kotlin.coroutines.c p3)
    {
        this.$scriptId = p1;
        this.this$0 = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2$1(this.$scriptId, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p15);
            com.yunke.rpa.model.HBRoomManageRequest v3_0 = new com.yunke.rpa.model.HBRoomManageRequest(this.$scriptId, 0, 0, 0, 99, 0, 0, -1, 106, 0);
            String v15_4 = ((com.yunke.rpa.data.a) this.this$0.a.getValue());
            this.label = 1;
            IllegalStateException v14_1 = v15_4.a(v3_0, this);
            if (v14_1 != v0) {
                return v14_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v14_2 = new IllegalStateException;
                v14_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v14_2;
            } else {
                kotlin.e.b(p15);
                return p15;
            }
        }
    }
}
