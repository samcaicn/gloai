package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$setupToolbarClickListeners$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$setupToolbarClickListeners$2(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        com.yunke.home.view.YKLayerTouchView v4_10 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.r0(this.this$0);
        if (v4_10 != null) {
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment v3_1 = this.this$0;
            String v1_1 = com.LanSongSDK.box.LSOGreenMattingType.NONE;
            if (com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v3_1) != v1_1) {
                v4_10.setGreenMattingType(v1_1);
                int v0_1 = v3_1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_1, "绿幕抠图已关闭");
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.K0(v3_1, v1_1);
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v3_1.getVb()).touchView.setMattingOn(0);
            } else {
                int v0_3 = com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING;
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.K0(v3_1, v0_3);
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v3_1, v4_10, v0_3);
                int v0_4 = v3_1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_4, "绿幕抠图已开启");
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v3_1.getVb()).touchView.setMattingOn(1);
            }
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.R0(v3_1);
        }
        return;
    }
}
