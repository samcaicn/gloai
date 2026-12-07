package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$updateLayer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isNew;
    final synthetic com.LanSongSDK.box.LSOCamLayer $lsoCamLayer;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$updateLayer$1(com.LanSongSDK.box.LSOCamLayer p1, com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p2, boolean p3, kotlin.coroutines.c p4)
    {
        this.$lsoCamLayer = p1;
        this.this$0 = p2;
        this.$isNew = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$updateLayer$1(this.$lsoCamLayer, this.this$0, this.$isNew, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$updateLayer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_3 = new IllegalStateException;
            v4_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_3;
        } else {
            kotlin.e.b(p5);
            this.$lsoCamLayer.setVisibility(0);
            this.$lsoCamLayer.setLooping(1);
            this.$lsoCamLayer.setAudioVolume(0);
            this.$lsoCamLayer.setMaskBitmapWithRecycle(android.graphics.BitmapFactory.decodeResource(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).getResources(), com.yunke.base.R$drawable.mask_green_layer), 1);
            com.yunke.home.view.YKLayerTouchView v5_12 = a3.l.a.c(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).T().e0());
            this.$lsoCamLayer.setRotation(0);
            this.this$0.C(0);
            this.$lsoCamLayer.setScaledValue(((Number) v5_12.getFirst()).floatValue(), ((Number) v5_12.getSecond()).floatValue());
            if (this.$isNew) {
                com.yunke.home.view.YKLayerTouchView v5_18 = this.$lsoCamLayer;
                com.lansosdk.box.LSOLayerRender v0_19 = (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).getVb()).displayView.getViewWidth()) - (this.$lsoCamLayer.getScaleWidth() / ((float) 2)));
                float v1_9 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "requireContext(...)");
                v5_18.setPosition((v0_19 - ((float) com.android.lib.base.utils.j.b(v1_9, com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.h(this.this$0)))), (((float) ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).getVb()).displayView.getViewHeight()) / 1073741824));
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).y0();
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).getVb()).touchView.z(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).i0(), this.$lsoCamLayer);
            return kotlin.l.a;
        }
    }
}
