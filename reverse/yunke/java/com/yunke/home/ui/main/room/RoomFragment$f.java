package com.yunke.home.ui.main.room;
public final class RoomFragment$f implements com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$a {
    public final synthetic com.yunke.home.ui.main.room.RoomFragment a;
    public final synthetic com.yunke.api.live.model.LivePlatform b;

    public RoomFragment$f(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.api.live.model.LivePlatform p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.api.live.model.RoomType p8, com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "canvasRatio");
        com.yunke.api.live.model.LivePlatform v1_1 = com.yunke.api.live.LanSoContext.a;
        if ((v1_1.o()) && (v1_1.n())) {
            com.yunke.api.live.model.RoomType v9_3;
            com.yunke.api.live.model.RoomType v9_2 = com.yunke.home.ui.main.room.RoomFragment$f$a.a[p9.ordinal()];
            if (v9_2 == 1) {
                v9_3 = com.yunke.home.ui.main.room.RoomFragment$CanvasRatio.RATIO_9_16;
            } else {
                if (v9_2 == 2) {
                    v9_3 = com.yunke.home.ui.main.room.RoomFragment$CanvasRatio.RATIO_16_9;
                } else {
                    if (v9_2 != 3) {
                        com.yunke.api.live.model.LivePlatform v7_1 = new kotlin.NoWhenBranchMatchedException;
                        v7_1();
                        throw v7_1;
                    } else {
                        v9_3 = com.yunke.home.ui.main.room.RoomFragment$CanvasRatio.RATIO_4_3;
                    }
                }
            }
            com.yunke.home.ui.main.room.RoomFragment$CanvasRatio v3_0 = v9_3;
            if (p8 != com.yunke.api.live.model.RoomType.SPORT_GAME) {
                com.yunke.home.ui.main.room.RoomFragment.j0(this.a, this.b, p8, v3_0, 0, 8, 0);
                return;
            } else {
                com.yunke.home.ui.main.room.RoomFragment.d0(this.a, this.b, v3_0);
                return;
            }
        } else {
            com.yunke.api.live.LanSoContext.m(v1_1, com.yunke.base.YKAppContext.Companion.getContext(), 0, 0, 6, 0);
            com.yunke.api.live.model.LivePlatform v7_4 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "requireContext(...)");
            com.android.lib.base.utils.l.a.b(v7_4, "环境准备中，请稍后...");
            return;
        }
    }
}
