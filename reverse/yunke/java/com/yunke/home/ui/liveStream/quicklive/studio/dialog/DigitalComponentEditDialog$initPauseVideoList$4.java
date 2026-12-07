package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class DigitalComponentEditDialog$initPauseVideoList$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog this$0;

    public DigitalComponentEditDialog$initPauseVideoList$4(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1)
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

    public final void invoke(com.yunke.api.live.model.VideoInfo p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v2_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.W(this.this$0);
        if ((p3 >= 0) && (p3 < v2_4.size())) {
            v2_4.remove(p3);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.a0(this.this$0).D(p3);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.Y(this.this$0).invoke();
        }
        return;
    }
}
