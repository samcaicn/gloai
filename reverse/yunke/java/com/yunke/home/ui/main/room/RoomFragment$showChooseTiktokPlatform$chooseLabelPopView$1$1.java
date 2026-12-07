package com.yunke.home.ui.main.room;
public final class RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1 implements com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$a {
    public final synthetic com.yunke.home.ui.main.room.RoomFragment a;
    public final synthetic com.yunke.home.ui.dialog.ChooseRoomPlatformDialog b;

    public RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.home.model.vo.PlatformVersionVo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "livePlatform");
        com.yunke.home.ui.main.room.RoomFragment.S(this.a).u(p8);
        com.yunke.home.ui.dialog.ChooseRoomPlatformDialog v8_3 = this.a.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v8_3), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1$onSave$1(this.b, this.a, 0), 3, 0);
        return;
    }
}
