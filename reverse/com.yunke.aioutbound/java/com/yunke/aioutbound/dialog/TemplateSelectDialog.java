package com.yunke.aioutbound.dialog;
public final class TemplateSelectDialog extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int f;
    public final com.yunke.aioutbound.dialog.TemplateSelectDialog$TemplateSelectAdapter a;
    public int b;
    public fk4 c;
    public String d;
    public java.util.ArrayList e;

    public TemplateSelectDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = new com.yunke.aioutbound.dialog.TemplateSelectDialog$TemplateSelectAdapter();
        super.b = -1;
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new hk4(this));
        return;
    }

    public final void d(java.util.ArrayList p6)
    {
        this.e = p6;
        this.a.setList(p6);
        int v0_1 = p6.size();
        int v1 = 0;
        int v2 = 0;
        while (v2 < v0_1) {
            boolean v3_0 = p6.get(v2);
            v2++;
            int v4 = (v1 + 1);
            if (v1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (((gk4) v3_0).c) {
                this.b = v1;
            }
            v1 = v4;
        }
        return;
    }

    public final void e(String p1)
    {
        p1.getClass();
        this.d = p1;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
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
        android.widget.Button v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        ek4 v1_1 = this.getContext();
        v1_1.getClass();
        int v2_7 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        if (v2_7 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_7.contentLayout;
        }
        v0_1.startAnimation(v1_1, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.Button v0_3 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        ek4 v1_0 = this.a;
        if (v0_3 != null) {
            android.widget.Button v0_4 = v0_3.recyclerView;
            if (v0_4 != null) {
                v0_4.setAdapter(v1_0);
            }
        }
        v1_0.setOnItemClickListener(this);
        android.widget.Button v0_5 = this.d;
        if (v0_5 != null) {
            int v2_2 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
            if (v2_2 != 0) {
                int v2_3 = v2_2.tvTitle;
                if (v2_3 != 0) {
                    v2_3.setText(v0_5);
                }
            }
        }
        android.widget.Button v0_6 = this.e;
        if (v0_6 != null) {
            v1_0.setList(v0_6);
            ek4 v1_2 = v0_6.size();
            int v3_0 = 0;
            int v4_1 = 0;
            while (v4_1 < v1_2) {
                boolean v5_0 = v0_6.get(v4_1);
                v4_1++;
                int v6 = (v3_0 + 1);
                if (v3_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (((gk4) v5_0).c) {
                    this.b = v3_0;
                }
                v3_0 = v6;
            }
        }
        android.widget.Button v0_8 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        if (v0_8 != null) {
            android.widget.Button v0_9 = v0_8.contentLayout;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new u2(29));
            }
        }
        android.widget.Button v0_11 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        if (v0_11 != null) {
            android.widget.Button v0_12 = v0_11.getRoot();
            if (v0_12 != null) {
                v0_12.setOnClickListener(new ek4(this, 0));
            }
        }
        android.widget.Button v0_14 = ((com.yunke.aioutbound.databinding.DialogTemplateSelectBinding) this.getMViewBinding());
        if (v0_14 != null) {
            android.widget.Button v0_15 = v0_14.btConfirm;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new ek4(this, 1));
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p3, int p4, Object p5)
    {
        p3.getClass();
        ((gk4) p5).getClass();
        int v3_5 = this.b;
        if (v3_5 != p4) {
            com.yunke.aioutbound.dialog.TemplateSelectDialog$TemplateSelectAdapter v0 = this.a;
            if (v3_5 >= 0) {
                ((gk4) v0.getList().get(this.b)).c = 0;
                v0.notifyItemChanged(this.b);
            }
            ((gk4) p5).c = 1;
            this.b = p4;
            v0.notifyItemChanged(p4);
            return;
        } else {
            return;
        }
    }
}
