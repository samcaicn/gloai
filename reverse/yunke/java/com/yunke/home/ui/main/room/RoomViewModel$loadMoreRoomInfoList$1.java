package com.yunke.home.ui.main.room;
final class RoomViewModel$loadMoreRoomInfoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomViewModel this$0;

    public RoomViewModel$loadMoreRoomInfoList$1(com.yunke.home.ui.main.room.RoomViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.main.room.RoomViewModel$loadMoreRoomInfoList$1(this.this$0, this.$pageNum, this.$pageSize, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomViewModel$loadMoreRoomInfoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                androidx.lifecycle.MutableLiveData v5_9 = com.yunke.home.ui.main.room.RoomViewModel.b(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_2 = this.$pageNum;
                int v3 = this.$pageSize;
                this.label = 1;
                p5 = v5_9.n(v1_2, v3, this);
                if (p5 != v0_0) {
                    if (((java.util.List) p5).isEmpty()) {
                        com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5)));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v5_6) {
            com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_6));
        }
        return kotlin.l.a;
    }
}
