package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$setupToolbarClickListeners$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$setupToolbarClickListeners$3(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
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
        com.yunke.home.view.YKLayerTouchView v6_2 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.r0(this.this$0);
        if (v6_2 != null) {
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment v5_1 = this.this$0;
            if ((v6_2.getScaleWidth() != ((float) v5_1.c1())) || (v6_2.getScaleHeight() != ((float) v5_1.b1()))) {
                v6_2.setRotation(0);
                v6_2.setPosition((((float) v5_1.c1()) / 1073741824), (((float) v5_1.b1()) / 1073741824));
                v6_2.setScaledValue(((float) v5_1.c1()), ((float) v5_1.b1()));
            } else {
                v6_2.setRotation(0);
                float v0_9 = v5_1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "requireContext(...)");
                float v0_10 = com.android.lib.base.utils.j.a(v0_9, 1121583104);
                android.content.Context v3_3 = v5_1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
                v6_2.setScaledValue(v0_10, com.android.lib.base.utils.j.a(v3_3, 1128464384));
                float v0_16 = (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v5_1.getVb()).displayView.getViewWidth()) - (v6_2.getScaleWidth() / ((float) 2)));
                android.content.Context v3_7 = v5_1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "requireContext(...)");
                v6_2.setPosition((v0_16 - com.android.lib.base.utils.j.a(v3_7, 1097859072)), (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v5_1.getVb()).displayView.getViewHeight()) / 1073741824));
            }
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v5_1.getVb()).touchView.g();
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.z0(v5_1);
        }
        return;
    }
}
