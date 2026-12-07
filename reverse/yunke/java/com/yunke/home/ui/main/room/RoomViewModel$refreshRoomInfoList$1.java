package com.yunke.home.ui.main.room;
final class RoomViewModel$refreshRoomInfoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomViewModel this$0;

    public RoomViewModel$refreshRoomInfoList$1(com.yunke.home.ui.main.room.RoomViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.room.RoomViewModel$refreshRoomInfoList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomViewModel$refreshRoomInfoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_10 = com.yunke.home.ui.main.room.RoomViewModel.b(this.this$0);
                this.label = 1;
                p5 = v5_10.o(this);
                if (p5 != v0_0) {
                    if (((java.util.List) p5) != null) {
                        if (!((java.util.List) p5).isEmpty()) {
                            androidx.lifecycle.MutableLiveData v0_3 = com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0);
                            com.android.lib.base.data.Resource v5_3 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.List) p5));
                            v5_3.add(0, com.yunke.home.ui.main.room.RoomViewModel.a(this.this$0));
                            v0_3.setValue(com.android.lib.base.data.Resource.Companion.success(v5_3));
                        } else {
                        }
                    }
                    com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.collections.n.e(com.yunke.home.ui.main.room.RoomViewModel.a(this.this$0))));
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
        } catch (com.android.lib.base.data.Resource v5_5) {
            com.yunke.home.ui.main.room.RoomViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_5));
        }
        return kotlin.l.a;
    }
}
