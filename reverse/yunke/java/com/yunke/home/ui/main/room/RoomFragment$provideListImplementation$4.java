package com.yunke.home.ui.main.room;
final class RoomFragment$provideListImplementation$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$provideListImplementation$4(com.yunke.home.ui.main.room.RoomFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.request.RoomInfo) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.request.RoomInfo p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomInfo");
        com.yunke.home.ui.main.room.RoomFragment.b0(this.this$0, p2, p3);
        return;
    }
}
