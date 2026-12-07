package com.yunke.rpa.data;
final class RoomInfoRepository$updateReplyStatus$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic com.yunke.rpa.model.UpdateReplyStatusRequest $body;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$updateReplyStatus$2$1(com.yunke.rpa.data.h p1, com.yunke.rpa.model.UpdateReplyStatusRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$body = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$updateReplyStatus$2$1(this.this$0, this.$body, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$updateReplyStatus$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.UpdateReplyStatusRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_1 = ((com.yunke.rpa.data.c) this.this$0.a.getValue());
            com.yunke.rpa.model.UpdateReplyStatusRequest v1_0 = this.$body;
            this.label = 1;
            IllegalStateException v3_1 = v4_1.p(v1_0, this);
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
