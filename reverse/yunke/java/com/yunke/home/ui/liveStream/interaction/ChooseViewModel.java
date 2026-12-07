package com.yunke.home.ui.liveStream.interaction;
public final class ChooseViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public java.util.List d;

    public ChooseViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        this.d = new java.util.ArrayList();
        return;
    }

    public final androidx.lifecycle.LiveData a()
    {
        return this.a;
    }

    public final androidx.lifecycle.LiveData b()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final boolean e(java.util.List p3, com.yunke.api.live.model.InteractionAction p4)
    {
        if ((p3 == null) || (!p3.isEmpty())) {
            java.util.Iterator v3_1 = p3.iterator();
            while (v3_1.hasNext()) {
                if (this.g(((com.yunke.api.live.model.InteractionAction) v3_1.next()), p4)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final void f(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        this.d.clear();
        androidx.lifecycle.MutableLiveData v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.api.live.model.InteractionAction v0_2 = ((com.yunke.api.live.model.InteractionAction) v3_1.next());
            if (!this.e(this.d, v0_2)) {
                this.d.add(v0_2);
            }
        }
        this.a.setValue(this.d);
        return;
    }

    public final boolean g(com.yunke.api.live.model.InteractionAction p3, com.yunke.api.live.model.InteractionAction p4)
    {
        int v2_0 = p3.getId();
        String v0 = p4.getId();
        if ((v2_0 != 0) && ((v2_0.length() != 0) && ((v0 != null) && (v0.length() != 0)))) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, v0)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getAction(), p4.getAction()))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(p3, p4);
        }
    }

    public final void h()
    {
        this.a.setValue(this.d);
        return;
    }

    public final boolean i(java.util.List p5, com.yunke.api.live.model.InteractionAction p6)
    {
        java.util.Iterator v0 = p5.iterator();
        int v2 = 0;
        while (v0.hasNext()) {
            if (!this.g(((com.yunke.api.live.model.InteractionAction) v0.next()), p6)) {
                v2++;
            }
            if (v2 >= 0) {
                p5.remove(v2);
                return 1;
            } else {
                return 0;
            }
        }
        v2 = -1;
    }

    public final void j(com.yunke.api.live.model.InteractionAction p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        if (p3 == null) {
            if (this.i(this.d, p2)) {
                this.a.setValue(this.d);
                this.c.setValue(Boolean.FALSE);
            }
        } else {
            if (!this.e(this.d, p2)) {
                this.d.add(p2);
                this.a.setValue(this.d);
                return;
            }
        }
        return;
    }

    public final void k(com.yunke.api.live.model.InteractionAction p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        if (p3 == null) {
            this.i(this.d, p2);
            return;
        } else {
            if (!this.e(this.d, p2)) {
                this.d.add(p2);
            }
            return;
        }
    }

    public final void l(boolean p1)
    {
        this.b.setValue(Boolean.valueOf(p1));
        return;
    }
}
