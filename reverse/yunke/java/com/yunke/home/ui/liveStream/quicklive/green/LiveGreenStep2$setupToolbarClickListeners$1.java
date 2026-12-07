package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$setupToolbarClickListeners$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$setupToolbarClickListeners$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1)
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

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        com.yunke.home.view.YKLayerTouchView v3_10 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.e(this.this$0);
        if (v3_10 != null) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 v2_1 = this.this$0;
            com.LanSongSDK.box.LSOGreenMattingType v1 = com.LanSongSDK.box.LSOGreenMattingType.NONE;
            if (v3_10.getGreenMattingType() != v1) {
                v3_10.setGreenMattingType(v1);
                ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v2_1).getVb()).touchView.setMattingOn(0);
            } else {
                v3_10.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
                ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v2_1).getVb()).touchView.setMattingOn(1);
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.n(v2_1);
        }
        return;
    }
}
