package com.yunke.aioutbound.dialog;
public final class SmsWheelDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int f;
    public int a;
    public int b;
    public final java.util.ArrayList c;
    public final java.util.LinkedHashMap d;
    public x44 e;

    public SmsWheelDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.c = new java.util.ArrayList();
        super.d = new java.util.LinkedHashMap();
        return;
    }

    public final void c(boolean p3)
    {
        int v0_6 = ((String) kotlin.collections.CollectionsKt.getOrNull(this.c, this.a));
        if (v0_6 != 0) {
            int v0_2 = ((java.util.List) this.d.get(v0_6));
            if (v0_2 == 0) {
                v0_2 = new java.util.ArrayList();
            }
            boolean v1_2 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
            if (v1_2) {
                boolean v1_3 = v1_2.secondWheelView;
                if (v1_3) {
                    v1_3.setData(v0_2);
                }
            }
            int v0_3 = ((java.util.Collection) v0_2);
            if (!v0_3.isEmpty()) {
                if (p3 != null) {
                    this.b = 0;
                } else {
                    com.github.gzuliyujiang.wheelview.widget.WheelView v3_1 = v0_3.size();
                    int v0_4 = this.b;
                    if ((v0_4 < 0) || (v0_4 >= v3_1)) {
                    }
                }
                com.github.gzuliyujiang.wheelview.widget.WheelView v3_4 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
                if (v3_4 != null) {
                    com.github.gzuliyujiang.wheelview.widget.WheelView v3_5 = v3_4.secondWheelView;
                    if (v3_5 != null) {
                        v3_5.setDefaultPosition(this.b);
                    }
                }
            }
        }
        return;
    }

    public final void initData()
    {
        int v2_0;
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        t01 v1_2 = this.getContext();
        v1_2.getClass();
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_3 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = v0_3.firstWheelView;
            if (v0_4 != null) {
                v0_4.setOnWheelChangedListener(new o34(this, 2));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_6 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.secondWheelView;
            if (v0_7 != null) {
                v0_7.setOnWheelChangedListener(new mq3(this, 5));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_9 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_10 = v0_9.firstWheelView;
            if (v0_10 != null) {
                v0_10.setData(this.c);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_12 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_12 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_13 = v0_12.firstWheelView;
            if (v0_13 != null) {
                v0_13.setDefaultPosition(0);
            }
        }
        this.c(1);
        androidx.constraintlayout.widget.ConstraintLayout v0_16 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_16 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_17 = v0_16.contentLayout;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new u2(27));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_19 = ((com.yunke.aioutbound.databinding.DialogWheelSmsBinding) this.getMViewBinding());
        if (v0_19 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_20 = v0_19.getRoot();
            if (v0_20 != null) {
                v0_20.setOnClickListener(new t01(this, 23));
            }
        }
        return;
    }
}
