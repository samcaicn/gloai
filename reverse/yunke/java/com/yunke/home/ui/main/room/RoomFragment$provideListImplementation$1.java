package com.yunke.home.ui.main.room;
final class RoomFragment$provideListImplementation$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$provideListImplementation$1(com.yunke.home.ui.main.room.RoomFragment p1)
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
        if (!com.yunke.home.ui.main.room.RoomFragment.T(this.this$0)) {
            if (p3 != null) {
                com.yunke.home.ui.main.room.RoomFragment.U(this.this$0, p2.getRoomId(), com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p2.getPlatform()));
                return;
            } else {
                com.yunke.home.ui.main.room.RoomFragment.V(this.this$0, 1);
                return;
            }
        } else {
            com.yunke.home.ui.main.room.RoomFragment v1_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_3, "正在直播中，请先关闭直播");
            return;
        }
    }
}
