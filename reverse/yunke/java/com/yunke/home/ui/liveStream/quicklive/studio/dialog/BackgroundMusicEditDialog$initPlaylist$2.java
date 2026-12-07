package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class BackgroundMusicEditDialog$initPlaylist$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog this$0;

    public BackgroundMusicEditDialog$initPlaylist$2(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1)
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

    public final void invoke(com.yunke.api.live.model.AudioInfo p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioInfo");
        long v0_3 = new StringBuilder();
        v0_3.append("Audio item clicked: position=");
        v0_3.append(p4);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v0_3.toString(), v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.S(this.this$0).w(p4, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.V(this.this$0).E(p4);
        return;
    }
}
