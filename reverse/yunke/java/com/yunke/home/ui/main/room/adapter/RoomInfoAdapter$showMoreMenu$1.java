package com.yunke.home.ui.main.room.adapter;
final class RoomInfoAdapter$showMoreMenu$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic int $position;
    final synthetic com.yunke.home.model.request.RoomInfo $roomInfo;
    final synthetic com.yunke.home.ui.main.room.adapter.RoomInfoAdapter this$0;

    public RoomInfoAdapter$showMoreMenu$1(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p1, com.yunke.home.model.request.RoomInfo p2, int p3)
    {
        this.this$0 = p1;
        this.$roomInfo = p2;
        this.$position = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        j4.p v0_1 = com.yunke.home.ui.main.room.adapter.RoomInfoAdapter.y(this.this$0);
        if (v0_1 != null) {
            v0_1.invoke(this.$roomInfo, Integer.valueOf(this.$position));
        }
        return;
    }
}
