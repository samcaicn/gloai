package glide.i_.a.a.a.i;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.dragswipe.DragAndSwipeCallback;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import glide.i_.a.a.a.g.g;
import java.util.Collections;

/* compiled from: DraggableModule.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public boolean a;
    public boolean b;

    /* renamed from: c, reason: collision with root package name */
    public int f1375c;

    /* renamed from: d, reason: collision with root package name */
    public ItemTouchHelper f1376d;

    /* renamed from: e, reason: collision with root package name */
    public DragAndSwipeCallback f1377e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnTouchListener f1378f;
    public View.OnLongClickListener g;
    public glide.i_.a.a.a.g.e h;
    public g i;
    public boolean j;
    public final BaseQuickAdapter<?, ?> k;

    public a(BaseQuickAdapter<?, ?> baseQuickAdapter) {
        l.m.b.f.f(baseQuickAdapter, "baseQuickAdapter");
        this.k = baseQuickAdapter;
        e();
        this.j = true;
    }

    public final void a(RecyclerView recyclerView) {
        l.m.b.f.f(recyclerView, "recyclerView");
        ItemTouchHelper itemTouchHelper = this.f1376d;
        if (itemTouchHelper != null) {
            itemTouchHelper.attachToRecyclerView(recyclerView);
        } else {
            l.m.b.f.n("itemTouchHelper");
            throw null;
        }
    }

    public final int b(RecyclerView.ViewHolder viewHolder) {
        l.m.b.f.f(viewHolder, "viewHolder");
        return viewHolder.getAdapterPosition() - this.k.getHeaderLayoutCount();
    }

    public boolean c() {
        return this.f1375c != 0;
    }

    public final boolean d(int i) {
        return i >= 0 && i < this.k.getData().size();
    }

    public final void e() {
        DragAndSwipeCallback dragAndSwipeCallback = new DragAndSwipeCallback(this);
        this.f1377e = dragAndSwipeCallback;
        if (dragAndSwipeCallback != null) {
            this.f1376d = new ItemTouchHelper(dragAndSwipeCallback);
        } else {
            l.m.b.f.n("itemTouchHelperCallback");
            throw null;
        }
    }

    public final void f(BaseViewHolder baseViewHolder) {
        View findViewById;
        l.m.b.f.f(baseViewHolder, "holder");
        if (this.a && c() && (findViewById = ((RecyclerView.ViewHolder) baseViewHolder).itemView.findViewById(this.f1375c)) != null) {
            findViewById.setTag(R.id.BaseQuickAdapter_viewholder_support, baseViewHolder);
            if (h()) {
                findViewById.setOnLongClickListener(this.g);
            } else {
                findViewById.setOnTouchListener(this.f1378f);
            }
        }
    }

    public final boolean g() {
        return this.a;
    }

    public boolean h() {
        return this.j;
    }

    public final boolean i() {
        return this.b;
    }

    public void j(RecyclerView.ViewHolder viewHolder) {
        l.m.b.f.f(viewHolder, "viewHolder");
        glide.i_.a.a.a.g.e eVar = this.h;
        if (eVar != null) {
            eVar.a(viewHolder, b(viewHolder));
        }
    }

    public void k(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        l.m.b.f.f(viewHolder, "source");
        l.m.b.f.f(viewHolder2, "target");
        int b = b(viewHolder);
        int b2 = b(viewHolder2);
        if (d(b) && d(b2)) {
            if (b < b2) {
                int i = b;
                while (i < b2) {
                    int i2 = i + 1;
                    Collections.swap(this.k.getData(), i, i2);
                    i = i2;
                }
            } else {
                int i3 = b2 + 1;
                if (b >= i3) {
                    int i4 = b;
                    while (true) {
                        Collections.swap(this.k.getData(), i4, i4 - 1);
                        if (i4 == i3) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                }
            }
            this.k.notifyItemMoved(viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        }
        glide.i_.a.a.a.g.e eVar = this.h;
        if (eVar != null) {
            eVar.b(viewHolder, b, viewHolder2, b2);
        }
    }

    public void l(RecyclerView.ViewHolder viewHolder) {
        l.m.b.f.f(viewHolder, "viewHolder");
        glide.i_.a.a.a.g.e eVar = this.h;
        if (eVar != null) {
            eVar.c(viewHolder, b(viewHolder));
        }
    }

    public void m(RecyclerView.ViewHolder viewHolder) {
        g gVar;
        l.m.b.f.f(viewHolder, "viewHolder");
        if (!this.b || (gVar = this.i) == null) {
            return;
        }
        gVar.c(viewHolder, b(viewHolder));
    }

    public void n(RecyclerView.ViewHolder viewHolder) {
        g gVar;
        l.m.b.f.f(viewHolder, "viewHolder");
        if (!this.b || (gVar = this.i) == null) {
            return;
        }
        gVar.a(viewHolder, b(viewHolder));
    }

    public void o(RecyclerView.ViewHolder viewHolder) {
        g gVar;
        l.m.b.f.f(viewHolder, "viewHolder");
        int b = b(viewHolder);
        if (d(b)) {
            this.k.getData().remove(b);
            this.k.notifyItemRemoved(viewHolder.getAdapterPosition());
            if (!this.b || (gVar = this.i) == null) {
                return;
            }
            gVar.b(viewHolder, b);
        }
    }

    public void p(Canvas canvas, RecyclerView.ViewHolder viewHolder, float f2, float f3, boolean z) {
        g gVar;
        if (!this.b || (gVar = this.i) == null) {
            return;
        }
        gVar.d(canvas, viewHolder, f2, f3, z);
    }

    public final void q(boolean z) {
        this.a = z;
    }

    public void r(glide.i_.a.a.a.g.e eVar) {
        this.h = eVar;
    }
}
