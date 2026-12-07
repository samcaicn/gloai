package com.yunke.rpa.data;
final class RoomInfoRepository$uploadEndLive$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.EndLive $endLive;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$uploadEndLive$2(com.yunke.rpa.model.EndLive p1, com.yunke.rpa.data.h p2, kotlin.coroutines.c p3)
    {
        this.$endLive = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$uploadEndLive$2(this.$endLive, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$uploadEndLive$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.h v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.yunke.rpa.data.h v1_3 = this.$endLive;
            com.yunke.rpa.model.EndLive v3_4 = new StringBuilder();
            v3_4.append("uploadEndLive:");
            v3_4.append(v1_3);
            com.yunke.rpa.model.EndLive v3_1 = new Object[0];
            timber.log.Timber.a.a(v3_4.toString(), v3_1);
            String v6_2 = new com.yunke.rpa.data.RoomInfoRepository$uploadEndLive$2$1(this.this$0, this.$endLive, 0);
            this.label = 1;
            IllegalStateException v5_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_2, this, 1, 0);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}
