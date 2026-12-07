package com.yunke.home.ui.interactionbank.detail.keyword;
public class ItemDragHelperCallBack extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    public com.yunke.home.ui.interactionbank.detail.keyword.d a;

    public ItemDragHelperCallBack(com.yunke.home.ui.interactionbank.detail.keyword.d p1)
    {
        this.a = p1;
        return;
    }

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        int v0_3;
        int v0_0 = p1.getLayoutManager();
        if ((!(v0_0 instanceof androidx.recyclerview.widget.GridLayoutManager)) && (!(v0_0 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager))) {
            v0_3 = 3;
        } else {
            v0_3 = 15;
        }
        return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(v0_3, 0);
    }

    public boolean isItemViewSwipeEnabled()
    {
        return 0;
    }

    public boolean isLongPressDragEnabled()
    {
        return 0;
    }

    public boolean onMove(androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$ViewHolder p4, androidx.recyclerview.widget.RecyclerView$ViewHolder p5)
    {
        if (p4.getItemViewType() == p5.getItemViewType()) {
            int v3_3 = this.a;
            if ((v3_3 == 0) || (v3_3.c(p5.getAdapterPosition()))) {
                this.a.d(p4.getAdapterPosition(), p5.getAdapterPosition());
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        return;
    }

    public void setOnChannelDragListener(com.yunke.home.ui.interactionbank.detail.keyword.d p1)
    {
        this.a = p1;
        return;
    }
}
