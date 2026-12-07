package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$changeCameraLayerIndex$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$changeCameraLayerIndex$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$changeCameraLayerIndex$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$changeCameraLayerIndex$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v12_3 = new IllegalStateException;
            v12_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v12_3;
        } else {
            kotlin.e.b(p13);
            com.yunke.home.view.YKLayerTouchView v13_1 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.y0(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v13_1);
            int v2 = 0;
            if (!com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.C0(this.this$0)) {
                com.LanSongSDK.box.LSOGreenMattingType v0_11 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v0_11 != null) {
                    float v5_17 = this.this$0;
                    v0_11.setScaleType(com.LanSongSDK.box.LSOScaleType.NONE);
                    com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v5_17, v0_11, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v5_17));
                    v0_11.setScaledValue(v13_1.getScaleWidth(), v13_1.getScaleHeight());
                    v0_11.setPosition(v13_1.getPositionX(), v13_1.getPositionY());
                    v0_11.setRotation(v13_1.getRotation());
                    v0_11.setVisibility(0);
                }
                com.LanSongSDK.box.LSOGreenMattingType v0_20 = this.this$0;
                v13_1.setScaleType(com.LanSongSDK.box.LSOScaleType.NONE);
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v0_20, v13_1, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v0_20));
                v13_1.setScaledValue(((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_20.getVb()).displayView.getViewWidth()), ((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_20.getVb()).displayView.getViewHeight()));
                v13_1.setPosition((((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_20.getVb()).displayView.getViewWidth()) / 1073741824), (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_20.getVb()).displayView.getViewHeight()) / 1073741824));
                v13_1.setRotation(0);
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).touchView.setShowMirrorIcon(1);
                if (com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(this.this$0) == com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING) {
                    v2 = 1;
                }
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).touchView.setMattingOn(v2);
            } else {
                com.LanSongSDK.box.LSOGreenMattingType v0_5;
                com.LanSongSDK.box.LSOGreenMattingType v0_2 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v0_2 == null) {
                    com.LanSongSDK.box.LSOGreenMattingType v0_4 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                    v0_5 = com.android.lib.base.utils.j.a(v0_4, 1121583104);
                } else {
                    v0_5 = v0_2.getScaleWidth();
                }
                float v6_5;
                float v6_2 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v6_2 == 0) {
                    float v6_4 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "requireContext(...)");
                    v6_5 = com.android.lib.base.utils.j.a(v6_4, 1128464384);
                } else {
                    v6_5 = v6_2.getScaleHeight();
                }
                float v5_3;
                float v7_2 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v7_2 == 0) {
                    float v7_9 = (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).displayView.getViewWidth()) - (v0_5 / ((float) 2)));
                    float v8_4 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireContext(...)");
                    v5_3 = (v7_9 - com.android.lib.base.utils.j.a(v8_4, 1097859072));
                } else {
                    v5_3 = v7_2.getPositionX();
                }
                float v7_18;
                float v7_11 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v7_11 == 0) {
                    v7_18 = (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).displayView.getViewHeight()) / 1073741824);
                } else {
                    v7_18 = v7_11.getPositionY();
                }
                float v8_7;
                float v8_6 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v8_6 == 0) {
                    v8_7 = v13_1.getRotation();
                } else {
                    v8_7 = v8_6.getRotation();
                }
                v13_1.setScaledValue(v0_5, v6_5);
                v13_1.setRotation(v8_7);
                v13_1.setPosition(v5_3, v7_18);
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment v9 = this.this$0;
                com.LanSongSDK.box.LSOScaleType v10 = com.LanSongSDK.box.LSOScaleType.NONE;
                v13_1.setScaleType(v10);
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v9, v13_1, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v9));
                v13_1.setScaledValue(v0_5, v6_5);
                v13_1.setPosition(v5_3, v7_18);
                v13_1.setRotation(v8_7);
                com.LanSongSDK.box.LSOGreenMattingType v0_8 = this.this$0;
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v0_8, v13_1, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v0_8));
                com.yunke.home.view.YKLayerTouchView v13_3 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.q0(this.this$0);
                if (v13_3 != null) {
                    com.LanSongSDK.box.LSOGreenMattingType v0_9 = this.this$0;
                    v13_3.setScaleType(v10);
                    com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.j0(v0_9, v13_3, com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(v0_9));
                    v13_3.setScaledValue(((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_9.getVb()).displayView.getViewWidth()), ((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_9.getVb()).displayView.getViewHeight()));
                    v13_3.setPosition((((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_9.getVb()).displayView.getViewWidth()) / 1073741824), (((float) ((com.yunke.home.databinding.FragmentLiveDigitalBinding) v0_9.getVb()).displayView.getViewHeight()) / 1073741824));
                    v13_3.setRotation(0);
                }
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).touchView.setShowMirrorIcon(1);
                if (com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.u0(this.this$0) == com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING) {
                    v2 = 1;
                }
                ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).touchView.setMattingOn(v2);
            }
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.Q0(this.this$0);
            return kotlin.l.a;
        }
    }
}
