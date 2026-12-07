package com.yunke.rpa.data;
final class RoomInfoRepository$startLive$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $taskId;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$startLive$2(com.yunke.rpa.data.h p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.rpa.data.RoomInfoRepository$startLive$2 v0_1 = new com.yunke.rpa.data.RoomInfoRepository$startLive$2(this.this$0, this.$taskId, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$startLive$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        com.yunke.rpa.data.RoomInfoRepository$startLive$2 v11;
        kotlinx.coroutines.flow.d v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.flow.d v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p15);
            v1_0 = ((kotlinx.coroutines.flow.d) this.L$0);
            com.yunke.rpa.data.RoomInfoRepository$startLive$2$2 v10_1 = new com.yunke.rpa.data.RoomInfoRepository$startLive$2$2(this.this$0, this.$taskId, 0);
            this.L$0 = v1_0;
            this.label = 1;
            v11 = this;
            p15 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallRetryNullable$default(20, 10000, 0, com.yunke.rpa.data.RoomInfoRepository$startLive$2$1.INSTANCE, v10_1, this, 4, 0);
            if (p15 != v0) {
                v11.L$0 = 0;
                v11.label = 2;
                if (v1_0.emit(p15, v11) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p15);
                v11 = this;
            } else {
                if (v1_1 != 2) {
                    kotlin.l v14_2 = new IllegalStateException;
                    v14_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_2;
                } else {
                    kotlin.e.b(p15);
                }
            }
        }
        return kotlin.l.a;
    }
}
