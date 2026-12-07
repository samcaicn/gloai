package com.yunke.aioutbound.dialog;
public final class FilterDialog extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int c;
    public final kotlin.Lazy a;
    public nb3 b;

    public FilterDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = kotlin.LazyKt.lazy(new f(super, 24));
        return;
    }

    public final com.yunke.aioutbound.dialog.FilterAdapter c()
    {
        return ((com.yunke.aioutbound.dialog.FilterAdapter) this.a.getValue());
    }

    public final void d(jz0 p7)
    {
        p7.getClass();
        java.util.Iterator v0_3 = ((Iterable) this.c().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_0 = v0_3.iterator();
        while (v0_0.hasNext()) {
            kotlin.Unit v2_2 = ((jz0) v0_0.next());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.c(), this.getContext().getString(com.yunke.lib_common.R$string.flexible_verification))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p7.c(), v2_2.c())) {
                    v2_2.f(p7.d());
                }
            } else {
                v2_2.f(0);
            }
            v1_1.add(kotlin.Unit.INSTANCE);
        }
        this.c().notifyDataSetChanged();
        return;
    }

    public final void e()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogFilterBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new ak1(this));
        return;
    }

    public final void initData()
    {
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.DialogFilterBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_11 = v0_4.contentLayout;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new u2(16));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.DialogFilterBinding) this.getMViewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.ibClose;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new zj1(this, 0));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = ((com.yunke.aioutbound.databinding.DialogFilterBinding) this.getMViewBinding());
        if (v0_6 != null) {
            androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new zj1(this, 1));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = ((com.yunke.aioutbound.databinding.DialogFilterBinding) this.getMViewBinding());
        if (v0_9 != null) {
            androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.recyclerView;
            if (v0_10 != null) {
                v0_10.setAdapter(this.c());
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p1, int p2, Object p3)
    {
        p1.getClass();
        ((jz0) p3).getClass();
        nb3 v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.onItemClick(p1, p2, ((jz0) p3));
        }
        return;
    }
}
