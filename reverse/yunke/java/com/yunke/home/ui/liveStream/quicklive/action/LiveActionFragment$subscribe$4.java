package com.yunke.home.ui.liveStream.quicklive.action;
final class LiveActionFragment$subscribe$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment this$0;

    public LiveActionFragment$subscribe$4(com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment p1)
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

    public final void invoke(Integer p1)
    {
        com.yunke.home.view.ChooseMaterialEnterView v0_4 = ((com.yunke.home.databinding.FragmentLiveActionBinding) this.this$0.getVb()).cmvSmartReply;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
        v0_4.b(p1.intValue());
        return;
    }
}
