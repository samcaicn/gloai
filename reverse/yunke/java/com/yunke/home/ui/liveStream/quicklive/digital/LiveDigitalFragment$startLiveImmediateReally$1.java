package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$startLiveImmediateReally$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$startLiveImmediateReally$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediateReally$1 v0_1 = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediateReally$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$startLiveImmediateReally$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v6_1 = new IllegalStateException;
            v6_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_1;
        } else {
            com.android.lib.base.utils.l v7_11;
            kotlin.e.b(p7);
            if (!((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v7_11 = 0;
            } else {
                com.android.lib.base.utils.l v7_10 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).etLiveTitle.getText();
                if (v7_10 == null) {
                } else {
                    v7_11 = v7_10.toString();
                }
            }
            String v1_5;
            if (!((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v1_5 = 0;
            } else {
                if (android.text.TextUtils.isEmpty(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.o0(this.this$0))) {
                    v1_5 = String.valueOf(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.p0(this.this$0));
                } else {
                    v1_5 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.o0(this.this$0);
                }
            }
            com.yunke.api.live.model.MixWindowParam v2_1 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.l0(this.this$0);
            if (v2_1 != null) {
                kotlin.Result$Companion v3 = this.this$0;
                androidx.media3.exoplayer.ExoPlayer v4_0 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.s0(v3);
                if (v4_0 != null) {
                    v4_0.removeListener(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.t0(v3));
                }
                androidx.media3.exoplayer.ExoPlayer v4_1 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.s0(v3);
                if (v4_1 != null) {
                    v4_1.stop();
                }
                androidx.media3.exoplayer.ExoPlayer v4_2 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.s0(v3);
                if (v4_2 != null) {
                    v4_2.release();
                }
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.J0(v3, 0);
                kotlin.Result.constructor-impl(kotlin.l.a);
                this.this$0.G(v7_11, v1_5, v2_1);
                return kotlin.l.a;
            } else {
                kotlin.l v6_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v6_5, "图层创建失败，请重试");
                return kotlin.l.a;
            }
        }
    }
}
