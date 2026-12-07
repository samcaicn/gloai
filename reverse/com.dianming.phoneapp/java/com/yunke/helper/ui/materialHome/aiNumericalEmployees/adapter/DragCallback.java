package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class DragCallback extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    public static final int b;
    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter a;

    static DragCallback()
    {
        return;
    }

    public DragCallback(com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        this.a = p2;
        return;
    }

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$ViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(3, 0);
    }

    public boolean isLongPressDragEnabled()
    {
        return 1;
    }

    public boolean onMove(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$ViewHolder p3, androidx.recyclerview.widget.RecyclerView$ViewHolder p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "target");
        this.a.swapItems(p3.getAdapterPosition(), p4.getAdapterPosition());
        return 1;
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        return;
    }
}
