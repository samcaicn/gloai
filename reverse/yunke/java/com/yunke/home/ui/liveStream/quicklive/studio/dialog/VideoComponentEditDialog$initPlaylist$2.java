package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class VideoComponentEditDialog$initPlaylist$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog this$0;

    public VideoComponentEditDialog$initPlaylist$2(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.api.live.model.VideoInfo) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.live.model.VideoInfo p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        String v0_2 = new StringBuilder();
        v0_2.append("Video item clicked: position=");
        v0_2.append(p4);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.c0(this.this$0).o0(p4);
        return;
    }
}
