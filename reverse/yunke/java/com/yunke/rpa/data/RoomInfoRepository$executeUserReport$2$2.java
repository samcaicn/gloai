package com.yunke.rpa.data;
final class RoomInfoRepository$executeUserReport$2$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $nickname;
    final synthetic String $taskId;
    final synthetic String $userId;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$executeUserReport$2$2(com.yunke.rpa.data.h p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$userId = p3;
        this.$nickname = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2$2(this.this$0, this.$taskId, this.$userId, this.$nickname, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2$2) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.rpa.model.ExecuteUserReportRequest v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            String v7_1 = ((com.yunke.rpa.data.c) this.this$0.a.getValue());
            com.yunke.api.rpa.model.ExecuteUserReportRequest v1_1 = new com.yunke.api.rpa.model.ExecuteUserReportRequest(this.$taskId, this.$userId, this.$nickname, 1);
            this.label = 1;
            IllegalStateException v6_1 = v7_1.d(v1_1, this);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
