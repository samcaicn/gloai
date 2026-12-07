package com.yunke.aioutbound.view.pay;
public final class PayResultDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int f;
    public kotlin.jvm.functions.Function0 a;
    public Integer b;
    public String c;
    public String d;
    public String e;

    public PayResultDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new s93(this));
        return;
    }

    public final void d(String p1)
    {
        p1.getClass();
        this.e = p1;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void e(String p1)
    {
        p1.getClass();
        this.d = p1;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void f(String p1)
    {
        p1.getClass();
        this.c = p1;
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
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
        android.widget.TextView v0_0 = this.b;
        if (v0_0 != null) {
            android.widget.TextView v0_4 = v0_0.intValue();
            r93 v1_12 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
            if (v1_12 != null) {
                r93 v1_17 = v1_12.ivIcon;
                if (v1_17 != null) {
                    v1_17.setImageResource(v0_4);
                }
            }
        }
        android.widget.TextView v0_1 = this.c;
        if (v0_1 != null) {
            r93 v1_1 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
            if (v1_1 != null) {
                r93 v1_2 = v1_1.tvTitle;
                if (v1_2 != null) {
                    v1_2.setText(v0_1);
                }
            }
        }
        android.widget.TextView v0_2 = this.d;
        if (v0_2 != null) {
            r93 v1_4 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
            if (v1_4 != null) {
                r93 v1_5 = v1_4.tvContent;
                if (v1_5 != null) {
                    v1_5.setText(v0_2);
                }
            }
        }
        android.widget.TextView v0_3 = this.e;
        if (v0_3 != null) {
            r93 v1_7 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
            if (v1_7 != null) {
                r93 v1_8 = v1_7.tvConfirm;
                if (v1_8 != null) {
                    v1_8.setText(v0_3);
                }
            }
        }
        int v2_2;
        android.widget.TextView v0_6 = new com.yunke.lib_common.animation.AnimationUtil();
        r93 v1_9 = this.getContext();
        v1_9.getClass();
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.contentLayout;
        }
        v0_6.startAnimation(v1_9, v2_2, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_8 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v0_8 != null) {
            android.widget.TextView v0_9 = v0_8.contentLayout;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new u2(21));
            }
        }
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v0_11 != null) {
            android.widget.TextView v0_12 = v0_11.getRoot();
            if (v0_12 != null) {
                v0_12.setOnClickListener(new r93(this, 0));
            }
        }
        android.widget.TextView v0_14 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v0_14 != null) {
            android.widget.TextView v0_15 = v0_14.tvConfirm;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new r93(this, 1));
            }
        }
        return;
    }

    public final void setIcon(int p2)
    {
        this.b = Integer.valueOf(p2);
        android.widget.ImageView v1_2 = ((com.yunke.aioutbound.databinding.DialogPayResultBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.ImageView v1_3 = v1_2.ivIcon;
            if (v1_3 != null) {
                v1_3.setImageResource(p2);
            }
        }
        return;
    }
}
