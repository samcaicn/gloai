package com.bytedance.android.livesdk.widget.recyclerview;

import android.view.View;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;

/* compiled from: SimpleItemAnimator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class r extends LiveOuterRecyclerView.ItemAnimator {
    boolean h = true;

    public abstract boolean a(LiveOuterRecyclerView.v vVar);

    public abstract boolean a(LiveOuterRecyclerView.v vVar, int i, int i2, int i3, int i4);

    public abstract boolean a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.v vVar2, int i, int i2, int i3, int i4);

    public abstract boolean b(LiveOuterRecyclerView.v vVar);

    public void c(LiveOuterRecyclerView.v vVar, boolean z) {
    }

    public void d(LiveOuterRecyclerView.v vVar, boolean z) {
    }

    public void o(LiveOuterRecyclerView.v vVar) {
    }

    public void p(LiveOuterRecyclerView.v vVar) {
    }

    public void q(LiveOuterRecyclerView.v vVar) {
    }

    public void r(LiveOuterRecyclerView.v vVar) {
    }

    public void s(LiveOuterRecyclerView.v vVar) {
    }

    public void t(LiveOuterRecyclerView.v vVar) {
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean h(LiveOuterRecyclerView.v vVar) {
        return !this.h || vVar.n();
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2) {
        int i = cVar.a;
        int i2 = cVar.b;
        View view = vVar.a;
        int left = cVar2 == null ? view.getLeft() : cVar2.a;
        int top = cVar2 == null ? view.getTop() : cVar2.b;
        if (!vVar.q() && (i != left || i2 != top)) {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            return a(vVar, i, i2, left, top);
        }
        return a(vVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean b(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2) {
        if (cVar != null && (cVar.a != cVar2.a || cVar.b != cVar2.b)) {
            return a(vVar, cVar.a, cVar.b, cVar2.a, cVar2.b);
        }
        return b(vVar);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean c(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2) {
        if (cVar.a != cVar2.a || cVar.b != cVar2.b) {
            return a(vVar, cVar.a, cVar.b, cVar2.a, cVar2.b);
        }
        j(vVar);
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator
    public boolean a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.v vVar2, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.b;
        if (vVar2.c()) {
            int i5 = cVar.a;
            i2 = cVar.b;
            i = i5;
        } else {
            i = cVar2.a;
            i2 = cVar2.b;
        }
        return a(vVar, vVar2, i3, i4, i, i2);
    }

    public final void i(LiveOuterRecyclerView.v vVar) {
        p(vVar);
        f(vVar);
    }

    public final void j(LiveOuterRecyclerView.v vVar) {
        t(vVar);
        f(vVar);
    }

    public final void k(LiveOuterRecyclerView.v vVar) {
        r(vVar);
        f(vVar);
    }

    public final void a(LiveOuterRecyclerView.v vVar, boolean z) {
        d(vVar, z);
        f(vVar);
    }

    public final void l(LiveOuterRecyclerView.v vVar) {
        o(vVar);
    }

    public final void m(LiveOuterRecyclerView.v vVar) {
        s(vVar);
    }

    public final void n(LiveOuterRecyclerView.v vVar) {
        q(vVar);
    }

    public final void b(LiveOuterRecyclerView.v vVar, boolean z) {
        c(vVar, z);
    }
}
