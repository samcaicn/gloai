package com.yunke.aioutbound.view.dialog;
public final class DouDouTrialListeningDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int g;
    public final int a;
    public a0 b;
    public android.media.MediaPlayer c;
    public final android.os.Handler d;
    public String e;
    public qh f;

    public DouDouTrialListeningDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.transparentDialog);
        super.a = 34;
        super.d = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public final void c()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        if (v0_0 != null) {
            this.d.removeCallbacks(v0_0);
        }
        oz4.j();
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_4.vbRecord;
            if (v0_1 != null) {
                v0_1.b();
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = 0;
        this.b = 0;
        com.yunke.lib_common.animation.AnimationUtil v1_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v2 = this.getContext();
        v2.getClass();
        int v3_1 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v3_1 != 0) {
            v0_2 = v3_1.contentLayout;
        }
        v1_1.startAnimation(v2, v0_2, com.yunke.module_base.R$anim.view_out_from_down, new y81(this));
        return;
    }

    public final void d(boolean p4)
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            int v0_4 = v0_1.tvTitle;
            if (v0_4 != 0) {
                v0_4.setText(this.getContext().getString(com.yunke.lib_common.R$string.submit_clone));
            }
        }
        if (p4 == null) {
            android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
            if (v4_2 != null) {
                android.widget.TextView v4_3 = v4_2.tvTitle;
                if (v4_3 != null) {
                    v4_3.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_title_color));
                }
            }
        } else {
            android.widget.TextView v4_5 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
            if (v4_5 != null) {
                android.widget.TextView v4_6 = v4_5.tvTitle;
                if (v4_6 != null) {
                    v4_6.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                    return;
                }
            }
        }
        return;
    }

    public final void initData()
    {
        int v2_0;
        com.yunke.lib_common.listener.ViewClick v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        x81 v1_2 = this.getContext();
        v1_2.getClass();
        int v2_9 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        android.widget.ImageButton v3 = 0;
        if (v2_9 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_9.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        com.yunke.lib_common.listener.ViewClick v0_3 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v0_3 != null) {
            com.yunke.lib_common.listener.ViewClick v0_4 = v0_3.rootView;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new t01(this, 3));
            }
        }
        com.yunke.lib_common.listener.ViewClick v0_6 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v0_6 != null) {
            com.yunke.lib_common.listener.ViewClick v0_7 = v0_6.contentLayout;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new u2(15));
            }
        }
        x81 v1_8;
        this.b = new a0(this, 16);
        com.yunke.lib_common.listener.ViewClick v0_10 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        x81 v1_7 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.ibStart;
        }
        x81 v1_11;
        v0_10.setOnTouchListener(v1_8, new x81(this, 0));
        x81 v1_10 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v1_10 == null) {
            v1_11 = 0;
        } else {
            v1_11 = v1_10.ibUpload;
        }
        v0_10.setOnTouchListener(v1_11, new x81(this, 1));
        x81 v1_13 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) this.getMViewBinding());
        if (v1_13 != null) {
            v3 = v1_13.ibClose;
        }
        v0_10.setOnTouchListener(v3, new x81(this, 2));
        this.d(0);
        return;
    }
}
