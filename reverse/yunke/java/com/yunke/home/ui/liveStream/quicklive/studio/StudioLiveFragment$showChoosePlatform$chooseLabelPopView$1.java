package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$showChoosePlatform$chooseLabelPopView$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$showChoosePlatform$chooseLabelPopView$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.ui.dialog.ChooseRoomPlatformDialog) p1), ((com.yunke.api.live.model.LivePlatform) p2));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p2, com.yunke.api.live.model.LivePlatform p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dialog");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        if (p3 != com.yunke.api.live.model.LivePlatform.SHOPEE) {
            if (p3 == com.yunke.api.live.model.LivePlatform.TIKTOK) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.f1(this.this$0, p2);
            }
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e1(this.this$0, p2);
            return;
        }
    }
}
