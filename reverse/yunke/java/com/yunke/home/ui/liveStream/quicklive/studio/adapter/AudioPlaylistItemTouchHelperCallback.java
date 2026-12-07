package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class AudioPlaylistItemTouchHelperCallback extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter a;

    public AudioPlaylistItemTouchHelperCallback(com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        this.a = p2;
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

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(3, 0);
    }

    public boolean isItemViewSwipeEnabled()
    {
        return 0;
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
        return this.a.A(p3.getBindingAdapterPosition(), p4.getBindingAdapterPosition());
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        return;
    }
}
