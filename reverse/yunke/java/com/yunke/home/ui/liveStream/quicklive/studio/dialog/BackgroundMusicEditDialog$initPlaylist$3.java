package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class BackgroundMusicEditDialog$initPlaylist$3 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog this$0;

    public BackgroundMusicEditDialog$initPlaylist$3(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.api.live.model.AudioInfo) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.live.model.AudioInfo p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioInfo");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.X(this.this$0, p2, p3);
        return;
    }
}
