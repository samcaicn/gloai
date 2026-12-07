package com.yunke.home.ui.liveStream.quicklive.digital;
public final class LiveDigitalFragment$d implements com.yunke.home.view.YKLayerTouchView$l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment a;

    public LiveDigitalFragment$d(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.LanSongSDK.box.LSOCamLayer p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layer");
        if ((p4 == 1119092736) || (p4 == -1028390912)) {
            p3.setScaledValue((p3.getScaleWidth() / (p3.getScaleHeight() / ((float) this.a.c1()))), ((float) this.a.c1()));
            p3.setPosition((((float) this.a.c1()) / ((float) 2)), p3.getPositionY());
        }
        p3.setRotation((p3.getRotation() + p4));
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
        return;
    }

    public void b(com.LanSongSDK.box.LSOCamLayer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "layer");
        if ((p6.getScaleWidth() != ((float) this.a.c1())) || (p6.getScaleHeight() != ((float) this.a.b1()))) {
            p6.setRotation(0);
            p6.setPosition((((float) this.a.c1()) / 1073741824), (((float) this.a.b1()) / 1073741824));
            p6.setScaledValue(((float) this.a.c1()), ((float) this.a.b1()));
        } else {
            p6.setRotation(0);
            com.yunke.home.view.YKLayerTouchView v0_12 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "requireContext(...)");
            com.yunke.home.view.YKLayerTouchView v0_13 = com.android.lib.base.utils.j.a(v0_12, 1121583104);
            android.content.Context v3_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            p6.setScaledValue(v0_13, com.android.lib.base.utils.j.a(v3_5, 1128464384));
            com.yunke.home.view.YKLayerTouchView v0_20 = (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).displayView.getViewWidth()) - (p6.getScaleWidth() / ((float) 2)));
            android.content.Context v3_10 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "requireContext(...)");
            p6.setPosition((v0_20 - com.android.lib.base.utils.j.a(v3_10, 1108606976)), (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).displayView.getViewHeight()) / 1073741824));
        }
        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
        this.onLayerSelected(p6);
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layer");
        com.LanSongSDK.box.LSOGreenMattingType v1_1 = com.LanSongSDK.box.LSOGreenMattingType.NONE;
        if (com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(this.a) != v1_1) {
            p3.setGreenMattingType(v1_1);
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.K0(this.a, v1_1);
        } else {
            com.LanSongSDK.box.LSOGreenMattingType v1_0 = com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING;
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.K0(this.a, v1_0);
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(this.a, p3, v1_0);
        }
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.R0(this.a);
        return;
    }

    public void onLayerMirror(com.LanSongSDK.box.LSOCamLayer p1)
    {
        return;
    }

    public void onLayerMove(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "lsoCamLayer");
        android.view.View v0_4 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).viewMask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "viewMask");
        x.c.r(v0_4);
        return;
    }

    public void onLayerScaleRotate(com.LanSongSDK.box.LSOCamLayer p1, float p2, float p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "lsoCamLayer");
        return;
    }

    public void onLayerSelected(com.LanSongSDK.box.LSOCamLayer p4)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.I0(this.a, p4);
        if (p4 == null) {
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.z0(this.a);
            if (!com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.C0(this.a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.a))) {
                    ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
                }
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.a))) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.a))) {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment v4_5 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.a);
                        if (v4_5 != null) {
                            v4_5.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(this.a.getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
                            return;
                        }
                    }
                } else {
                    ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
                    return;
                }
            }
        } else {
            int v0_9 = this.a;
            if ((p4.getScaleWidth() != ((float) v0_9.c1())) || (p4.getScaleHeight() != ((float) v0_9.b1()))) {
            } else {
                if (!com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.C0(this.a)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.a))) {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.N0(this.a);
                        return;
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.z0(this.a);
                        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
                        return;
                    }
                } else {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.a))) {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.N0(this.a);
                        android.graphics.Bitmap v3_1 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.a);
                        if (v3_1 != null) {
                            v3_1.cancelMaskBitmap();
                            return;
                        }
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.z0(this.a);
                        ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).touchView.g();
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onLayerSwitch(com.LanSongSDK.box.LSOCamLayer p2)
    {
        p2 = this.a;
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.G0(p2, (com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.C0(p2) ^ 1));
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.m0(this.a);
        return;
    }

    public void onLayerTouchUp()
    {
        android.view.View v1_4 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.a.getVb()).viewMask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "viewMask");
        x.c.e(v1_4);
        return;
    }

    public void onTouchOutSide()
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.z0(this.a);
        return;
    }
}
