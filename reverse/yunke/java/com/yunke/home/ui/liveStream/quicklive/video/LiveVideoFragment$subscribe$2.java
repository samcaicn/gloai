package com.yunke.home.ui.liveStream.quicklive.video;
final class LiveVideoFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment this$0;

    public LiveVideoFragment$subscribe$2(com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Integer) p1));
        return kotlin.l.a;
    }

    public final void invoke(Integer p3)
    {
        com.yunke.home.view.ChooseMaterialEnterView v0_3 = ((com.yunke.home.databinding.FragmentLiveVideoBinding) this.this$0.getVb()).cmvAddAudio;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        v0_3.b(p3.intValue());
        if (p3.intValue() <= 0) {
            this.this$0.T().R0(com.yunke.api.live.model.AudioSourceType.BACK);
            return;
        } else {
            this.this$0.T().R0(com.yunke.api.live.model.AudioSourceType.CUSTOM);
            return;
        }
    }
}
