package com.yunke.aioutbound.dialog;
public final class WorkerDialog extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int d;
    public fs2 a;
    public String b;
    public final com.yunke.aioutbound.dialog.WorkerAdapter c;

    public WorkerDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.b = "";
        super.c = new com.yunke.aioutbound.dialog.WorkerAdapter();
        return;
    }

    public final void c(boolean p6)
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new c35(this, p6));
        return;
    }

    public final void initData()
    {
        b35 v2_0;
        android.widget.TextView v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_3 = this.getContext();
        v1_3.getClass();
        b35 v2_9 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v2_9 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_9.contentLayout;
        }
        v0_1.startAnimation(v1_3, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.recyclerView;
            if (v0_4 != null) {
                v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        int v1_2 = this.c;
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.recyclerView;
            if (v0_7 != null) {
                v0_7.setAdapter(v1_2);
            }
        }
        v1_2.setOnItemClickListener(this);
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.contentLayout;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new so4(1));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.getRoot();
            if (v0_13 != null) {
                v0_13.setOnClickListener(new b35(this, 0));
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogWorkerBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.tvCancel;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new b35(this, 1));
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p6, int p7, Object p8)
    {
        p6.getClass();
        ((com.yunke.module_api.bean.WorkModelBean) p8).getClass();
        int v6_2 = ((com.yunke.module_api.bean.WorkModelBean) p8).getCode();
        if ((v6_2 != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, v6_2))) {
            com.yunke.aioutbound.dialog.WorkerAdapter v7_0 = this.c;
            java.util.Iterator v8_4 = ((Iterable) v7_0.getList()).iterator();
            int v0 = 0;
            while (v8_4.hasNext()) {
                com.yunke.module_api.bean.WorkModelBean v1_1 = v8_4.next();
                int v2 = (v0 + 1);
                if (v0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.yunke.module_api.bean.WorkModelBean v1_2 = ((com.yunke.module_api.bean.WorkModelBean) v1_1);
                boolean v3_1 = kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getCode(), v6_2);
                if (v1_2.isSelect() != v3_1) {
                    v1_2.setSelect(v3_1);
                    v7_0.notifyItemChanged(v0);
                }
                v0 = v2;
            }
            this.b = v6_2;
            this.c(1);
            return;
        } else {
            return;
        }
    }
}
