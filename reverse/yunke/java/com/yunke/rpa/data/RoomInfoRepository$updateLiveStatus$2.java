package com.yunke.rpa.data;
final class RoomInfoRepository$updateLiveStatus$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.UpdateLiveStatusRequest $body;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$updateLiveStatus$2(com.yunke.rpa.data.h p1, com.yunke.rpa.model.UpdateLiveStatusRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$body = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$updateLiveStatus$2(this.this$0, this.$body, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$updateLiveStatus$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.h v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$a v6_1 = new com.yunke.rpa.data.RoomInfoRepository$updateLiveStatus$2$1(this.this$0, this.$body, 0);
                this.label = 1;
                kotlin.l v5_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_1, this, 1, 0);
                if (v5_1 != v0) {
                    return v5_1;
                } else {
                    return v0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                    return p6;
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
            return kotlin.l.a;
        }
    }
}
