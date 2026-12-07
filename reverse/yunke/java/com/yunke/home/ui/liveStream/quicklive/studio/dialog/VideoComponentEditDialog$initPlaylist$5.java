package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class VideoComponentEditDialog$initPlaylist$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog this$0;

    public VideoComponentEditDialog$initPlaylist$5(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "updatedList");
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("Playlist order updated", v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.b0(this.this$0).getVideoList().clear();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.b0(this.this$0).getVideoList().addAll(p4);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.a0(this.this$0).invoke();
        return;
    }
}
