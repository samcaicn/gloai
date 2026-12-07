package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$subscribe$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1)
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

    public final void invoke(Integer p6)
    {
        String v0_2;
        String v0_5 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).T().P();
        if (v0_5 == null) {
            v0_2 = 0;
        } else {
            String v0_1 = ((com.yunke.home.model.response.VideoLibrary) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_5));
            if (v0_1 == null) {
            } else {
                v0_2 = v0_1.getUrl();
            }
        }
        boolean v2_2;
        java.io.File v1_2 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.d(this.this$0).cmvRemoteGreenVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
        v1_2.b(p6.intValue());
        com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding vtmp8 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.d(this.this$0);
        com.yunke.base.YKAppContext v3_0 = 1;
        if (p6.intValue() < 0) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        vtmp8.cmvRemoteGreenVideo.setEnabled(v2_2);
        if (p6.intValue() > 0) {
            v3_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.d(this.this$0).cmvLocalGreenVideo.setEnabled(v3_0);
        if ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).T().s0()) && ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).T().T() == null) && ((v0_2 != null) && (v0_2.length() != 0)))) {
            java.io.File v1_19 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v0_2));
            if (v1_19.exists()) {
                v0_2 = v1_19.getAbsolutePath();
            }
        }
        if ((p6.intValue() != 0) && ((v0_2 != null) && (v0_2.length() != 0))) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.k(this.this$0, v0_2, 0);
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.j(this.this$0);
            return;
        }
    }
}
