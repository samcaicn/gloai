package com.yunke.home.ui.main.room;
final class RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.ui.dialog.ChooseRoomPlatformDialog $dialog;
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p1, com.yunke.home.ui.main.room.RoomFragment p2, kotlin.coroutines.c p3)
    {
        this.$dialog = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1(this.$dialog, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            java.util.List v6_3 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1 v1_0 = new com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1$platformList$1(this.this$0, 0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_3, v1_0, this);
            if (p6 == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        this.$dialog.setData(((java.util.List) p6));
        return kotlin.l.a;
    }
}
