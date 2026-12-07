package com.yunke.home.ui.liveStream.quicklive.mix;
final class LiveMixFragment$startLiveImmediateReally$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment this$0;

    public LiveMixFragment$startLiveImmediateReally$1(com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment$startLiveImmediateReally$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment$startLiveImmediateReally$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            com.android.lib.base.utils.l v3_10;
            kotlin.e.b(p3);
            String v0_1 = 0;
            if (!((com.yunke.home.databinding.FragmentLiveMixBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v3_10 = 0;
            } else {
                com.android.lib.base.utils.l v3_9 = ((com.yunke.home.databinding.FragmentLiveMixBinding) this.this$0.getVb()).etLiveTitle.getText();
                if (v3_9 == null) {
                } else {
                    v3_10 = v3_9.toString();
                }
            }
            if (((com.yunke.home.databinding.FragmentLiveMixBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                if (android.text.TextUtils.isEmpty(com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.o0(this.this$0))) {
                    v0_1 = String.valueOf(com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.p0(this.this$0));
                } else {
                    v0_1 = com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.o0(this.this$0);
                }
            }
            com.yunke.api.live.model.MixWindowParam v1_6 = com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment.l0(this.this$0);
            if (v1_6 != null) {
                this.this$0.G(v3_10, v0_1, v1_6);
                return kotlin.l.a;
            } else {
                kotlin.l v2_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_5, "图层创建失败，请重试");
                return kotlin.l.a;
            }
        }
    }
}
