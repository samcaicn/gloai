package com.yunke.home.ui.main.room;
final class RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1(com.yunke.home.ui.main.room.RoomFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.ui.main.room.RoomFragment.S(this.this$0);
            this.label = 1;
            IllegalStateException v3_1 = v4_3.s(this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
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
