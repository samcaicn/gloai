package com.yunke.home.ui.main.room;
public final class RoomFragment$e implements com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a {
    public final synthetic com.yunke.home.ui.main.room.RoomFragment a;
    public final synthetic boolean b;

    public RoomFragment$e(com.yunke.home.ui.main.room.RoomFragment p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.api.live.model.LivePlatform p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livePlatform");
        boolean v0_6 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p4);
        if ((v0_6.length() <= 0) || (com.android.lib.base.utils.a.i(v0_6))) {
            if (!com.yunke.home.ui.main.room.RoomFragment.T(this.a)) {
                if (this.b) {
                    com.yunke.home.ui.main.room.RoomFragment.X(this.a, p4);
                }
                return;
            } else {
                com.yunke.home.ui.main.room.RoomFragment v3_3 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v3_3, "正在直播中，请先关闭直播");
                return;
            }
        } else {
            com.yunke.home.ui.main.room.RoomFragment v3_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            com.android.lib.base.utils.l v4_2 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformAppDisplayName(p4);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("请先安装");
            v1_1.append(v4_2);
            com.android.lib.base.utils.l.a.d(v3_5, v1_1.toString());
            return;
        }
    }
}
