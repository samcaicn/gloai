package com.yunke.aioutbound.dialog;
public final class DataSelectWindow extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int d;
    public final kotlin.jvm.functions.Function1 a;
    public int b;
    public final com.yunke.aioutbound.dialog.DataSelectAdapter c;

    public DataSelectWindow(android.content.Context p2, kotlin.jvm.functions.Function1 p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        super.b = -1;
        super.c = new com.yunke.aioutbound.dialog.DataSelectAdapter();
        return;
    }

    public final void c(boolean p6)
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new oz0(p6, this));
        return;
    }

    public final void d()
    {
        this.show();
        android.view.Window v3_1 = this.getWindow();
        if (v3_1 != null) {
            int v0_5 = new android.graphics.Point();
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v3_1.getWindowManager().getDefaultDisplay().getRealSize(v0_5);
            } else {
                int v1_4 = c6.g(c6.v(v3_1.getWindowManager()));
                v1_4.getClass();
                v0_5.x = v1_4.width();
                v0_5.y = v1_4.height();
            }
            v3_1.setLayout(v0_5.x, v0_5.y);
            int v1_7 = v3_1.getAttributes();
            if (v1_7 == 0) {
                v1_7 = 0;
            } else {
                v1_7.width = v0_5.x;
                v1_7.height = v0_5.y;
                v1_7.flags = (v1_7.flags | 768);
                v1_7.layoutInDisplayCutoutMode = 1;
            }
            v3_1.setAttributes(v1_7);
            return;
        } else {
            return;
        }
    }

    public final void e(java.util.List p8, int p9)
    {
        p8.getClass();
        this.b = p9;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p8)));
        com.yunke.aioutbound.dialog.DataSelectAdapter v8_1 = ((Iterable) p8).iterator();
        int v3_0 = 0;
        while (v8_1.hasNext()) {
            String v4_1 = v8_1.next();
            int v5 = (v3_0 + 1);
            if (v3_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v3_1;
            String v4_2 = String.valueOf(v4_1);
            if ((p9 < 0) || (p9 != v3_0)) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            v1_1.add(Boolean.valueOf(v0_1.add(new com.yunke.aioutbound.bean.DataSelectBean(v4_2, v3_1))));
            v3_0 = v5;
        }
        this.c.setList(v0_1);
        if (p9 >= 0) {
            androidx.recyclerview.widget.RecyclerView v7_2 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
            if (v7_2 != null) {
                androidx.recyclerview.widget.RecyclerView v7_3 = v7_2.recyclerView;
                if (v7_3 != null) {
                    v7_3.scrollToPosition(p9);
                }
            }
        }
        return;
    }

    public final void f(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvTitle;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void initData()
    {
        int v2_0;
        android.widget.TextView v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        nz0 v1_3 = this.getContext();
        v1_3.getClass();
        int v2_6 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v2_6 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_6.contentLayout;
        }
        v0_1.startAnimation(v1_3, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.recyclerView;
            if (v0_4 != null) {
                v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        nz0 v1_2 = this.c;
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.recyclerView;
            if (v0_7 != null) {
                v0_7.setAdapter(v1_2);
            }
        }
        v1_2.setOnItemClickListener(this);
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.contentLayout;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new u2(12));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.getRoot();
            if (v0_13 != null) {
                v0_13.setOnClickListener(new nz0(this, 0));
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.WindowDataSelectBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.tvCancel;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new nz0(this, 1));
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p1, int p2, Object p3)
    {
        p1.getClass();
        ((com.yunke.aioutbound.bean.DataSelectBean) p3).getClass();
        this.b = p2;
        this.c(1);
        return;
    }
}
