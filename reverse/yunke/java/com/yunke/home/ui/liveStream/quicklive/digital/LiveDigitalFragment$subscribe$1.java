package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$subscribe$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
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
        String v0_5;
        String v0_8 = ((com.yunke.home.databinding.FragmentLiveDigitalBinding) this.this$0.getVb()).cmvRemote;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        v0_8.b(p5.intValue());
        String v0_2 = this.this$0.T().H();
        if (v0_2 == null) {
            v0_5 = 0;
        } else {
            String v0_4 = ((com.yunke.home.model.response.VideoLibrary) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
            if (v0_4 == null) {
            } else {
                v0_5 = v0_4.getUrl();
            }
        }
        if ((this.this$0.T().s0()) && ((this.this$0.T().T() == null) && ((v0_5 != null) && (v0_5.length() != 0)))) {
            java.io.File v1_8 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v0_5));
            if (v1_8.exists()) {
                v0_5 = v1_8.getAbsolutePath();
            }
        }
        if ((p5.intValue() != 0) && ((v0_5 != null) && (v0_5.length() != 0))) {
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.D0(this.this$0, v0_5, 0);
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.A0(this.this$0);
            return;
        }
    }
}
