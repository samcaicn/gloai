package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class TaskDragCallback extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    public static final int b = 8;
    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter a;

    static TaskDragCallback()
    {
        return;
    }

    public TaskDragCallback(com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        this.a = p2;
        return;
    }

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$ViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        if (this.a.isDragEnabled()) {
            return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(3, 0);
        } else {
            return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(0, 0);
        }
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
        if (this.a.isDragEnabled()) {
            int v2_1 = p3.getAdapterPosition();
            int v3_1 = p4.getAdapterPosition();
            if ((v2_1 != -1) && ((v3_1 != -1) && ((v2_1 >= 0) && ((v3_1 >= 0) && ((v2_1 < this.a.getData().size()) && (v3_1 < this.a.getData().size())))))) {
                this.a.swapItems(v2_1, v3_1);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3)
    {
        super.onSelectedChanged(p2, p3);
        android.view.ViewParent v2_3 = this.a.getRecyclerView();
        if (v2_3 != null) {
            if (p3 != 2) {
                android.view.ViewParent v2_4 = v2_3.getParent();
                if (v2_4 != null) {
                    v2_4.requestDisallowInterceptTouchEvent(0);
                }
            } else {
                android.view.ViewParent v2_2 = v2_3.getParent();
                if (v2_2 != null) {
                    v2_2.requestDisallowInterceptTouchEvent(1);
                    return;
                }
            }
        }
        return;
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        return;
    }
}
