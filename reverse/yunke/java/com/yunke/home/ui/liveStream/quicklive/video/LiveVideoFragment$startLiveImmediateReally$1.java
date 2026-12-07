package com.yunke.home.ui.liveStream.quicklive.video;
final class LiveVideoFragment$startLiveImmediateReally$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment this$0;

    public LiveVideoFragment$startLiveImmediateReally$1(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$startLiveImmediateReally$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment$startLiveImmediateReally$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            String v2;
            kotlin.e.b(p8);
            String v0_1 = 0;
            if (!((com.yunke.home.databinding.FragmentLiveVideoBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                v2 = 0;
            } else {
                int v8_9 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.this$0.getVb()).etLiveTitle.getText();
                if (v8_9 == 0) {
                } else {
                    v2 = v8_9.toString();
                }
            }
            if (((com.yunke.home.databinding.FragmentLiveVideoBinding) this.this$0.getVb()).btnCoverSwitch.isChecked()) {
                if (android.text.TextUtils.isEmpty(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.g0(this.this$0))) {
                    v0_1 = String.valueOf(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.h0(this.this$0));
                } else {
                    v0_1 = com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment.g0(this.this$0);
                }
            }
            com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.H(this.this$0, v2, v0_1, 0, 4, 0);
            return kotlin.l.a;
        }
    }
}
