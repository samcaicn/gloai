package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class ImagePlaylistItemTouchHelperCallback extends androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback {
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter a;

    public ImagePlaylistItemTouchHelperCallback(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        super(3, 0);
        super.a = p3;
        return;
    }

    public void clearView(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$ViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        super.clearView(p2, p3);
        this.a.B();
        return;
    }

    public boolean isLongPressDragEnabled()
    {
        return 0;
    }

    public boolean onMove(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$ViewHolder p3, androidx.recyclerview.widget.RecyclerView$ViewHolder p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "target");
        return this.a.A(p3.getAdapterPosition(), p4.getAdapterPosition());
    }

    public void onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        super.onSelectedChanged(p1, p2);
        return;
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        return;
    }
}
