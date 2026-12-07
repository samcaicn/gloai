package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$setupToolbarClickListeners$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$setupToolbarClickListeners$2(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1)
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

    public final void invoke(android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "it");
        com.yunke.home.view.YKLayerTouchView v6_6 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.e(this.this$0);
        if (v6_6 != null) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 v5_1 = this.this$0;
            if ((v6_6.getScaleWidth() != ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).j0())) || (v6_6.getScaleHeight() != ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).h0()))) {
                v6_6.setRotation(0);
                v6_6.setPosition((((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).j0()) / 1073741824), (((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).h0()) / 1073741824));
                v6_6.setScaledValue(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).j0()), ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).h0()));
            } else {
                v6_6.setRotation(0);
                float v0_12 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "requireContext(...)");
                float v0_13 = com.android.lib.base.utils.j.a(v0_12, 1121583104);
                android.content.Context v3_5 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
                v6_6.setScaledValue(v0_13, com.android.lib.base.utils.j.a(v3_5, 1128464384));
                float v0_21 = (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).getVb()).displayView.getViewWidth()) - (v6_6.getScaleWidth() / ((float) 2)));
                android.content.Context v3_10 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "requireContext(...)");
                v6_6.setPosition((v0_21 - ((float) com.android.lib.base.utils.j.b(v3_10, com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.h(v5_1)))), (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).getVb()).displayView.getViewHeight()) / 1073741824));
            }
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(v5_1).getVb()).touchView.g();
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.i(v5_1);
        }
        return;
    }
}
