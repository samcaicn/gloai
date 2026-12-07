package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenFragment$a implements com.yunke.home.view.YKLayerTouchView$l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment a;

    public LiveGreenFragment$a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.LanSongSDK.box.LSOCamLayer p6, float p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "layer");
        if (this.a.k0().r() != 1119092736) {
            if ((p7 == 1119092736) || (p7 == -1028390912)) {
                p6.setScaledValue((p6.getScaleWidth() / (p6.getScaleHeight() / ((float) this.a.j0()))), ((float) this.a.j0()));
                p6.setPosition((((float) this.a.j0()) / ((float) 2)), p6.getPositionY());
            }
            p6.setRotation((p6.getRotation() + p7));
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).touchView.g();
            return;
        } else {
            if ((p7 != 1119092736) && (p7 != -1028390912)) {
                p6.setRotation((p7 + 1119092736));
            } else {
                p6.setScaledValue(((float) this.a.j0()), (p6.getScaleHeight() / (p6.getScaleWidth() / ((float) this.a.j0()))));
                p6.setPosition((((float) this.a.j0()) / ((float) 2)), p6.getPositionY());
                p6.setRotation((p7 + 1119092736));
            }
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).touchView.g();
            return;
        }
    }

    public void b(com.LanSongSDK.box.LSOCamLayer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "layer");
        if ((p6.getScaleWidth() != ((float) this.a.j0())) || (p6.getScaleHeight() != ((float) this.a.h0()))) {
            p6.setRotation(0);
            p6.setPosition((((float) this.a.j0()) / 1073741824), (((float) this.a.h0()) / 1073741824));
            p6.setScaledValue(((float) this.a.j0()), ((float) this.a.h0()));
        } else {
            p6.setRotation(0);
            com.yunke.home.view.YKLayerTouchView v0_12 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "requireContext(...)");
            com.yunke.home.view.YKLayerTouchView v0_13 = com.android.lib.base.utils.j.a(v0_12, 1121583104);
            android.content.Context v3_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            p6.setScaledValue(v0_13, com.android.lib.base.utils.j.a(v3_5, 1128464384));
            com.yunke.home.view.YKLayerTouchView v0_20 = (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).displayView.getViewWidth()) - (p6.getScaleWidth() / ((float) 2)));
            android.content.Context v3_10 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "requireContext(...)");
            p6.setPosition((v0_20 - ((float) com.android.lib.base.utils.j.b(v3_10, 37))), (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).displayView.getViewHeight()) / 1073741824));
        }
        ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).touchView.g();
        this.onLayerSelected(p6);
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layer");
        com.LanSongSDK.box.LSOGreenMattingType v1 = com.LanSongSDK.box.LSOGreenMattingType.NONE;
        if (p4.getGreenMattingType() != v1) {
            p4.setGreenMattingType(v1);
            android.content.Context v3_1 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_1, "绿幕抠图已关闭");
            return;
        } else {
            p4.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
            android.content.Context v3_3 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_3, "绿幕抠图已开启");
            return;
        }
    }

    public void onLayerMirror(com.LanSongSDK.box.LSOCamLayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "layer");
        return;
    }

    public void onLayerMove(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3)
    {
        androidx.appcompat.widget.LinearLayoutCompat v0_4 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).llDragTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "llDragTips");
        x.c.e(v0_4);
        return;
    }

    public void onLayerScaleRotate(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3, float p4)
    {
        return;
    }

    public void onLayerSelected(com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layer");
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("onLayerSelected", v1_1);
        this.a.k0().A(p4);
        return;
    }

    public void onLayerSwitch(com.LanSongSDK.box.LSOCamLayer p1)
    {
        return;
    }

    public void onLayerTouchUp()
    {
        timber.log.Timber$a v2_4 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.a.getVb()).llDragTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "llDragTips");
        x.c.e(v2_4);
        Object[] v0_0 = new Object[0];
        timber.log.Timber.a.a("onLayerTouchUp", v0_0);
        return;
    }

    public void onTouchOutSide()
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onTouchOutSide", v0_1);
        return;
    }
}
