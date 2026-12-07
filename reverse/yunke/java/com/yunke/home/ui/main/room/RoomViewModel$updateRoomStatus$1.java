package com.yunke.home.ui.main.room;
final class RoomViewModel$updateRoomStatus$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.home.ui.main.room.RoomViewModel this$0;

    public RoomViewModel$updateRoomStatus$1(com.yunke.home.ui.main.room.RoomViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        kotlin.Result v2_2 = this.this$0.k(0, 0, this);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.Result.box-impl(v2_2);
        } else {
            return v2_2;
        }
    }
}
