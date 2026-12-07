package com.yunke.home.ui.script;
public final class ScriptComposeGoodsItemTouchHelperCallback extends androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback {
    public final j4.p a;

    public ScriptComposeGoodsItemTouchHelperCallback(j4.p p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMove");
        super(3, 0);
        super.a = p3;
        return;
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
        Integer v2_4 = p3.getBindingAdapterPosition();
        Integer v3_2 = p4.getBindingAdapterPosition();
        if ((v2_4 != -1) && (v3_2 != -1)) {
            this.a.invoke(Integer.valueOf(v2_4), Integer.valueOf(v3_2));
            return 1;
        } else {
            return 0;
        }
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        return;
    }
}
