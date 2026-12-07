package com.yunke.home.data;
final class StudioRepository$updateRoomStatus$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.request.RoomInfo $roomInfo;
    final synthetic int $status;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$updateRoomStatus$2(com.yunke.home.model.request.RoomInfo p1, int p2, com.yunke.home.data.StudioRepository p3, kotlin.coroutines.c p4)
    {
        this.$roomInfo = p1;
        this.$status = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.StudioRepository$updateRoomStatus$2(this.$roomInfo, this.$status, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$updateRoomStatus$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$updateRoomStatus$2$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.yunke.home.data.StudioRepository$updateRoomStatus$2$1 v1_1 = new com.yunke.home.data.StudioRepository$updateRoomStatus$2$1(this.this$0, new com.yunke.home.model.request.UpdateRoomStatusRequest(this.$roomInfo.getRoomId(), this.$status), 0);
            this.label = 1;
            if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v1_1, this, 1, 0) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.Result v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.l.a));
    }
}
