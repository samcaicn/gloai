package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep1$updateLayer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    final synthetic com.LanSongSDK.box.LSOCamLayer $lsoCamLayer;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 this$0;

    public LiveGreenStep1$updateLayer$1(com.LanSongSDK.box.LSOCamLayer p1, com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p2, String p3, kotlin.coroutines.c p4)
    {
        this.$lsoCamLayer = p1;
        this.this$0 = p2;
        this.$filePath = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$updateLayer$1(this.$lsoCamLayer, this.this$0, this.$filePath, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$updateLayer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        float v0_0 = kotlin.coroutines.intrinsics.a.e();
        float v1_5 = this.label;
        if (v1_5 == 0) {
            kotlin.e.b(p6);
            com.LanSongSDK.box.LSOCamLayer v6_8 = kotlinx.coroutines.x0.b();
            float v1_2 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1$updateLayer$1$videoParams$1(this.$filePath, 0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_8, v1_2, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_5 != 1) {
                kotlin.l v5_5 = new IllegalStateException;
                v5_5("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_5;
            } else {
                kotlin.e.b(p6);
            }
        }
        if (((kotlin.Triple) p6) != null) {
            float v1_7 = new StringBuilder();
            v1_7.append("videoMediaFormat:");
            v1_7.append(((kotlin.Triple) p6));
            Object[] v3_2 = new Object[0];
            timber.log.Timber.a.a(v1_7.toString(), v3_2);
            this.$lsoCamLayer.setLooping(1);
            this.$lsoCamLayer.setAudioVolume(0);
            this.$lsoCamLayer.setScaleType(com.LanSongSDK.box.LSOScaleType.FILL_COMPOSITION);
            if (((Number) ((kotlin.Triple) p6).getFirst()).intValue() <= ((Number) ((kotlin.Triple) p6).getSecond()).intValue()) {
                this.$lsoCamLayer.setRotation(0);
                this.$lsoCamLayer.setScaledValue(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).j0()), ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).h0()));
            } else {
                if (com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().e0() != com.yunke.api.live.model.RatioType.RATIO_SOURCE) {
                    this.$lsoCamLayer.setRotation(0);
                    this.$lsoCamLayer.setScaledValue(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).j0()), ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).h0()));
                } else {
                    this.$lsoCamLayer.setRotation(1119092736);
                    this.$lsoCamLayer.setScaledValue(((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).h0()), ((float) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).j0()));
                }
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).y0();
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
