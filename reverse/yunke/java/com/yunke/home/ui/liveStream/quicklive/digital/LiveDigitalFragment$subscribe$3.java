package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$subscribe$3(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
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

    public final void invoke(Integer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        if (p5.intValue() <= 0) {
            ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).cmvDuration.b(0);
            return;
        } else {
            com.yunke.home.view.ChooseMaterialEnterView v4_4 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).cmvDuration;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "cmvDuration");
            com.yunke.home.view.ChooseMaterialEnterView.d(v4_4, a3.k.a(((long) p5.intValue())), 0, 2, 0);
            return;
        }
    }
}
