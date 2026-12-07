package com.yunke.aioutbound.dialog;
public final class AddWxStrategyDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public final boolean a;
    public int b;
    public k8 c;

    public AddWxStrategyDialog(android.content.Context p2, boolean p3)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        return;
    }

    public synthetic AddWxStrategyDialog(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static void c(android.widget.LinearLayout p0, android.widget.TextView p1, android.widget.ImageView p2, boolean p3, int p4, int p5, int p6, int p7)
    {
        if (!p3) {
            p4 = p5;
        }
        p0.setBackgroundResource(p4);
        if (p1 == 0) {
            p1 = 0;
        }
        if (p1 != 0) {
            if (!p3) {
                p6 = p7;
            }
            p1.setTextColor(p6);
        }
        int v0_1;
        if (!p3) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        p2.setVisibility(v0_1);
        return;
    }

    public final void d()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new l8(this));
        return;
    }

    public final void e()
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            int v4_1;
            int v5 = co3.shape_add_wx_strategy_item_selected;
            int v6 = co3.shape_add_wx_strategy_item_unselected;
            int v7 = this.getContext().getColor(com.yunke.lib_common.R$color.app_theme_color);
            int v8 = this.getContext().getColor(com.yunke.lib_common.R$color.app_text_color);
            android.widget.LinearLayout v1_1 = v0_1.optionStopAtLimit;
            v1_1.getClass();
            android.widget.TextView v2_1 = v0_1.tvTitleStopAtLimit;
            v2_1.getClass();
            android.widget.ImageView v3_0 = v0_1.ivCheckStopAtLimit;
            v3_0.getClass();
            if (this.b != 0) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            int v4_3;
            com.yunke.aioutbound.dialog.AddWxStrategyDialog.c(v1_1, v2_1, v3_0, v4_1, v5, v6, v7, v8);
            android.widget.LinearLayout v1_2 = v0_1.optionRotate;
            v1_2.getClass();
            android.widget.TextView v2_2 = v0_1.tvTitleRotate;
            v2_2.getClass();
            android.widget.ImageView v3_1 = v0_1.ivCheckRotate;
            v3_1.getClass();
            if (this.b != 1) {
                v4_3 = 0;
            } else {
                v4_3 = 1;
            }
            int v4_4;
            com.yunke.aioutbound.dialog.AddWxStrategyDialog.c(v1_2, v2_2, v3_1, v4_3, v5, v6, v7, v8);
            android.widget.LinearLayout v1_3 = v0_1.optionAlternate;
            v1_3.getClass();
            android.widget.TextView v2_3 = v0_1.tvTitleAlternate;
            v2_3.getClass();
            android.widget.ImageView v3_2 = v0_1.ivCheckAlternate;
            v3_2.getClass();
            if (this.b != 2) {
                v4_4 = 0;
            } else {
                v4_4 = 1;
            }
            com.yunke.aioutbound.dialog.AddWxStrategyDialog.c(v1_3, v2_3, v3_2, v4_4, v5, v6, v7, v8);
            return;
        } else {
            return;
        }
    }

    public final void initData()
    {
        int v2_0;
        android.widget.LinearLayout v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        j8 v1_1 = this.getContext();
        v1_1.getClass();
        int v2_13 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v2_13 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_13.contentLayout;
        }
        v0_1.startAnimation(v1_1, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.LinearLayout v0_3 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.LinearLayout v0_4 = v0_3.contentLayout;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new u2(1));
            }
        }
        android.widget.LinearLayout v0_6 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.LinearLayout v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new j8(this, 0));
            }
        }
        if (this.a) {
            android.widget.LinearLayout v0_10 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
            if (v0_10 != null) {
                v0_10.tvTitle.setText(com.yunke.lib_common.R$string.choose_add_qy_wx_strategy);
                v0_10.tvDescStopAtLimit.setText(com.yunke.lib_common.R$string.add_qy_wx_strategy_stop_at_limit_desc);
                v0_10.tvDescRotate.setText(com.yunke.lib_common.R$string.add_qy_wx_strategy_rotate_desc);
                v0_10.tvDescAlternate.setText(com.yunke.lib_common.R$string.add_qy_wx_strategy_alternate_desc);
            }
        }
        android.widget.LinearLayout v0_13 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_13 != null) {
            android.widget.LinearLayout v0_14 = v0_13.optionStopAtLimit;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new j8(this, 1));
            }
        }
        android.widget.LinearLayout v0_16 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_16 != null) {
            android.widget.LinearLayout v0_17 = v0_16.optionRotate;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new j8(this, 2));
            }
        }
        android.widget.LinearLayout v0_19 = ((com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding) this.getMViewBinding());
        if (v0_19 != null) {
            android.widget.LinearLayout v0_20 = v0_19.optionAlternate;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new j8(this, 3));
            }
        }
        this.e();
        return;
    }
}
