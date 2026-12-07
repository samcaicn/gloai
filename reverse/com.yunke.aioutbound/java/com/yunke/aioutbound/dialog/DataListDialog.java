package com.yunke.aioutbound.dialog;
public final class DataListDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public final kotlin.Lazy a;

    public DataListDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = kotlin.LazyKt.lazy(new g70(19));
        return;
    }

    public final com.yunke.aioutbound.dialog.DataListAdapter c()
    {
        return ((com.yunke.aioutbound.dialog.DataListAdapter) this.a.getValue());
    }

    public final void d(int p7)
    {
        java.util.Iterator v0_3 = ((Iterable) this.c().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        int v3_0 = 0;
        while (v0_1.hasNext()) {
            jz0 v4_1 = v0_1.next();
            int v5 = (v3_0 + 1);
            if (v3_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v3_1;
            if (v3_0 != p7) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            ((jz0) v4_1).f(v3_1);
            v1_1.add(kotlin.Unit.INSTANCE);
            v3_0 = v5;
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
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new lz0(this));
        return;
    }

    public final void f()
    {
        int v4_1;
        this.show();
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v4_3 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v4_3 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_3.contentLayout;
        }
        v0_1.startAnimation(v1, v4_1, com.yunke.module_base.R$anim.view_in_from_down, 0);
        return;
    }

    public final void g(java.util.List p1)
    {
        p1.getClass();
        this.c().setList(p1);
        return;
    }

    public final void initData()
    {
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_11 = v0_4.contentLayout;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new u2(11));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new kz0(this, 0));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v0_6 != null) {
            androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new kz0(this, 1));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = ((com.yunke.aioutbound.databinding.DialogDataListBinding) this.getMViewBinding());
        if (v0_9 != null) {
            androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.recyclerView;
            if (v0_10 != null) {
                v0_10.setAdapter(this.c());
            }
        }
        return;
    }
}
