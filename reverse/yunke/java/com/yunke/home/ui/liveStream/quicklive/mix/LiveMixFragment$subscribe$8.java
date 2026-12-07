package com.yunke.home.ui.liveStream.quicklive.mix;
final class LiveMixFragment$subscribe$8 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment this$0;

    public LiveMixFragment$subscribe$8(com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment p1)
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

    public final void invoke(Integer p2)
    {
        int v0 = 1;
        if ((p2 != 0) && (p2.intValue() == 1)) {
            v0 = 0;
        }
        ((com.yunke.home.databinding.FragmentLiveMixBinding) this.this$0.getVb()).cmvSmartReply.setEnabled(v0);
        return;
    }
}
