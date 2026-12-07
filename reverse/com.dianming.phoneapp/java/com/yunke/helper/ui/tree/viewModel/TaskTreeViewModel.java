package com.yunke.helper.ui.tree.viewModel;
public final class TaskTreeViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private final java.util.Set a;
    private final java.util.HashMap b;
    private final java.util.HashMap c;
    private final androidx.lifecycle.MutableLiveData d;
    private androidx.lifecycle.MutableLiveData e;

    static TaskTreeViewModel()
    {
        return;
    }

    public TaskTreeViewModel()
    {
        this.a = new java.util.LinkedHashSet();
        this.b = new java.util.HashMap();
        this.c = new java.util.HashMap();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        this.c.put(p2, p3);
        return;
    }

    public final void b()
    {
        this.d.setValue(Boolean.TRUE);
        return;
    }

    public final java.util.List c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        return ((java.util.List) this.c.get(p2));
    }

    public final java.util.HashMap d()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.e;
    }

    public final java.util.Set f()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.d;
    }

    public final boolean h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return this.a.contains(p2);
    }

    public final void i()
    {
        this.a.clear();
        this.b.clear();
        return;
    }

    public final void j()
    {
        this.e.setValue(Boolean.TRUE);
        return;
    }

    public final void k(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void l(boolean p3, com.yunke.common.net.entity.WxzTreeEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        if (p3 == null) {
            if (this.a.contains(p4.getId())) {
                this.a.remove(p4.getId());
            }
            this.b.remove(p4.getId());
            return;
        } else {
            if (!this.a.contains(p4.getId())) {
                java.util.HashMap v3_4 = this.a;
                String v1_0 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "entity.id");
                v3_4.add(v1_0);
            }
            java.util.HashMap v3_6 = this.b;
            String v1_1 = p4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "entity.id");
            v3_6.put(v1_1, p4);
            return;
        }
    }
}
