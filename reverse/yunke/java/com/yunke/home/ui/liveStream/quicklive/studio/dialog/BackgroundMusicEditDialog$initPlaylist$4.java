package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class BackgroundMusicEditDialog$initPlaylist$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog this$0;

    public BackgroundMusicEditDialog$initPlaylist$4(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.recyclerview.widget.RecyclerView$ViewHolder) p1));
        return kotlin.l.a;
    }

    public final void invoke(androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        androidx.recyclerview.widget.ItemTouchHelper v1_2 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.U(this.this$0);
        if (v1_2 != null) {
            v1_2.startDrag(p2);
        }
        return;
    }
}
