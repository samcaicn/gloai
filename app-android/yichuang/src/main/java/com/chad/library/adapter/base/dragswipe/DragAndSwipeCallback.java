package com.chad.library.adapter.base.dragswipe;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.R;
import glide.i_.a.a.a.i.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class DragAndSwipeCallback extends ItemTouchHelper.Callback {
    public a a;
    public float b = 0.1f;

    /* renamed from: c, reason: collision with root package name */
    public float f259c = 0.7f;

    /* renamed from: d, reason: collision with root package name */
    public int f260d = 15;

    /* renamed from: e, reason: collision with root package name */
    public int f261e = 32;

    public DragAndSwipeCallback(a aVar) {
        this.a = aVar;
    }

    public final boolean a(@NonNull RecyclerView.ViewHolder viewHolder) {
        int itemViewType = viewHolder.getItemViewType();
        return itemViewType == 268435729 || itemViewType == 268436002 || itemViewType == 268436275 || itemViewType == 268436821;
    }

    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        Boolean bool = Boolean.FALSE;
        super.clearView(recyclerView, viewHolder);
        if (a(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        int i = R.id.BaseQuickAdapter_dragging_support;
        if (view.getTag(i) != null && ((Boolean) viewHolder.itemView.getTag(i)).booleanValue()) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.j(viewHolder);
            }
            viewHolder.itemView.setTag(i, bool);
        }
        View view2 = viewHolder.itemView;
        int i2 = R.id.BaseQuickAdapter_swiping_support;
        if (view2.getTag(i2) == null || !((Boolean) viewHolder.itemView.getTag(i2)).booleanValue()) {
            return;
        }
        a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.m(viewHolder);
        }
        viewHolder.itemView.setTag(i2, bool);
    }

    public float getMoveThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.b;
    }

    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        if (a(viewHolder)) {
            return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
        }
        return ItemTouchHelper.Callback.makeMovementFlags(this.f260d, this.f261e);
    }

    public float getSwipeThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.f259c;
    }

    public boolean isItemViewSwipeEnabled() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.i();
        }
        return false;
    }

    public boolean isLongPressDragEnabled() {
        a aVar = this.a;
        return (aVar == null || !aVar.g() || this.a.c()) ? false : true;
    }

    public void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float f2, float f3, int i, boolean z) {
        super.onChildDrawOver(canvas, recyclerView, viewHolder, f2, f3, i, z);
        if (i != 1 || a(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        canvas.save();
        if (f2 > 0.0f) {
            canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f2, view.getBottom());
            canvas.translate(view.getLeft(), view.getTop());
        } else {
            canvas.clipRect(view.getRight() + f2, view.getTop(), view.getRight(), view.getBottom());
            canvas.translate(view.getRight() + f2, view.getTop());
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.p(canvas, viewHolder, f2, f3, z);
        }
        canvas.restore();
    }

    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        return viewHolder.getItemViewType() == viewHolder2.getItemViewType();
    }

    public void onMoved(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
        super.onMoved(recyclerView, viewHolder, i, viewHolder2, i2, i3, i4);
        a aVar = this.a;
        if (aVar != null) {
            aVar.k(viewHolder, viewHolder2);
        }
    }

    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        Boolean bool = Boolean.TRUE;
        if (i == 2 && !a(viewHolder)) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.l(viewHolder);
            }
            viewHolder.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, bool);
        } else if (i == 1 && !a(viewHolder)) {
            a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.n(viewHolder);
            }
            viewHolder.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, bool);
        }
        super.onSelectedChanged(viewHolder, i);
    }

    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar;
        if (a(viewHolder) || (aVar = this.a) == null) {
            return;
        }
        aVar.o(viewHolder);
    }
}
