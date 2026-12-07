package com.yunke.aioutbound.view.dialog;
public final class TrialListeningDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int g;
    public final int a;
    public fn4 b;
    public android.media.MediaPlayer c;
    public final android.os.Handler d;
    public String e;
    public kotlin.jvm.functions.Function0 f;

    public TrialListeningDialog(android.content.Context p2)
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
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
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
        int v3_1 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v3_1 != 0) {
            v0_2 = v3_1.contentLayout;
        }
        v1_1.startAnimation(v2, v0_2, com.yunke.module_base.R$anim.view_out_from_down, new uo4(this));
        return;
    }

    public final void d(boolean p3)
    {
        if (p3 == null) {
            android.widget.TextView v3_8 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
            if (v3_8 != null) {
                android.widget.TextView v3_12 = v3_8.tvTitle;
                if (v3_12 != null) {
                    v3_12.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_title_color));
                }
            }
            android.widget.TextView v3_2 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
            if (v3_2 != null) {
                android.widget.TextView v3_3 = v3_2.tvTitle;
                if (v3_3 != null) {
                    v3_3.setText(this.getContext().getString(com.yunke.lib_common.R$string.listen_to_sound));
                }
            }
        } else {
            android.widget.TextView v3_6 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
            if (v3_6 != null) {
                android.widget.TextView v3_7 = v3_6.tvTitle;
                if (v3_7 != null) {
                    v3_7.setText(this.getContext().getString(com.yunke.lib_common.R$string.listening_to_sample));
                }
            }
            android.widget.TextView v3_10 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
            if (v3_10 != null) {
                android.widget.TextView v3_11 = v3_10.tvTitle;
                if (v3_11 != null) {
                    v3_11.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                    return;
                }
            }
        }
        return;
    }

    public final void initData()
    {
        so4 v2_0;
        com.yunke.lib_common.listener.ViewClick v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_1 = this.getContext();
        v1_1.getClass();
        so4 v2_7 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        android.widget.ImageButton v3 = 0;
        if (v2_7 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_7.contentLayout;
        }
        v0_1.startAnimation(v1_1, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        com.yunke.lib_common.listener.ViewClick v0_3 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v0_3 != null) {
            com.yunke.lib_common.listener.ViewClick v0_4 = v0_3.rootView;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new ro4(this, 0));
            }
        }
        com.yunke.lib_common.listener.ViewClick v0_6 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v0_6 != null) {
            com.yunke.lib_common.listener.ViewClick v0_7 = v0_6.contentLayout;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new so4(0));
            }
        }
        to4 v4_3;
        this.b = new fn4(this, 2);
        com.yunke.lib_common.listener.ViewClick v0_10 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        to4 v4_2 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v4_2 == null) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.ibStart;
        }
        to4 v4_6;
        v0_10.setOnTouchListener(v4_3, new to4(this, 0));
        to4 v4_5 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v4_5 == null) {
            v4_6 = 0;
        } else {
            v4_6 = v4_5.ibUpload;
        }
        v0_10.setOnTouchListener(v4_6, new to4(this, 1));
        to4 v4_8 = ((com.yunke.aioutbound.databinding.DialogTrialListeningBinding) this.getMViewBinding());
        if (v4_8 != null) {
            v3 = v4_8.ibClose;
        }
        v0_10.setOnTouchListener(v3, new to4(this, 2));
        this.d(0);
        return;
    }
}
