package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterLayerHelper$f implements com.yunke.home.view.layer.PasterLayerTouchView$k {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper a;

    public PasterLayerHelper$f(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.LanSongSDK.box.LSOCamLayer p1, float p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "layer");
        return;
    }

    public void onLayerDeleted(com.LanSongSDK.box.LSOCamLayer p5)
    {
        java.util.List v0_3 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().g();
        int v1 = v0_3.size();
        int v2 = 0;
        while (v2 < v1) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v0_3.get(v2)).d(), p5)) {
                v2++;
            }
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().removeAt(v2);
            this.a.J();
            return;
        }
        v2 = -1;
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().removeAt(v2);
        this.a.J();
        return;
    }

    public void onLayerMirror(com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layer");
        com.LanSongSDK.box.LSOGreenMattingType v1 = com.LanSongSDK.box.LSOGreenMattingType.NONE;
        if (p4.getGreenMattingType() != v1) {
            p4.setGreenMattingType(v1);
            android.content.Context v3_2 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_2, "绿幕抠图已关闭");
            return;
        } else {
            p4.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
            android.content.Context v3_5 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_5, "绿幕抠图已开启");
            return;
        }
    }

    public void onLayerMove(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3)
    {
        return;
    }

    public void onLayerScaleRotate(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3, float p4)
    {
        return;
    }

    public void onLayerSelected(com.LanSongSDK.box.LSOCamLayer p6)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.e(this.a))) {
            java.util.List v0_2 = com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().g();
            int v1 = v0_2.size();
            int v2 = 0;
            while (v2 < v1) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v0_2.get(v2)).d(), p6)) {
                    v2++;
                }
                if ((v2 != -1) && (v2 != com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().F())) {
                    com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().J(v2);
                }
                return;
            }
            v2 = -1;
        } else {
            ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).getVb()).touchView.i();
            return;
        }
    }

    public void onLayerSwitch(com.LanSongSDK.box.LSOCamLayer p1)
    {
        return;
    }

    public void onLayerTouchUp()
    {
        return;
    }

    public void onTouchOutSide()
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.a).P().J(-1);
        return;
    }
}
