package com.yunke.helper.ui.materialHome.listener;
public class ItemDragHelperCallBack extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    private com.yunke.helper.ui.materialHome.listener.OnChannelDragListener a;

    public ItemDragHelperCallBack(com.yunke.helper.ui.materialHome.listener.OnChannelDragListener p1)
    {
        this.a = p1;
        return;
    }

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        int v1_4;
        int v1_1 = p1.getLayoutManager();
        if ((!(v1_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) && (!(v1_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager))) {
            v1_4 = 3;
        } else {
            v1_4 = 15;
        }
        return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(v1_4, 0);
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
            int v3_4 = this.a;
            if ((v3_4 == 0) || (v3_4.e(p5.getAdapterPosition()))) {
                this.a.f(p4.getAdapterPosition(), p5.getAdapterPosition());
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

    public void setOnChannelDragListener(com.yunke.helper.ui.materialHome.listener.OnChannelDragListener p1)
    {
        this.a = p1;
        return;
    }
}
