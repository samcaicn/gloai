package com.yunke.aioutbound.dialog;
public final class DataWheelDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public int a;
    public j01 b;

    public DataWheelDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        return;
    }

    public final void c(java.util.List p2, int p3)
    {
        p2.getClass();
        com.github.gzuliyujiang.wheelview.widget.WheelView v0_1 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
        if (v0_1 != null) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v0_2 = v0_1.wheelView;
            if (v0_2 != null) {
                v0_2.setData(p2);
            }
        }
        if ((p3 < 0) || (p3 >= p2.size())) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_2 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
            if (v1_2 != null) {
                com.github.gzuliyujiang.wheelview.widget.WheelView v1_3 = v1_2.wheelView;
                if (v1_3 != null) {
                    v1_3.setDefaultPosition(0);
                }
            }
        } else {
            this.a = p3;
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_5 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
            if (v1_5 != null) {
                com.github.gzuliyujiang.wheelview.widget.WheelView v1_6 = v1_5.wheelView;
                if (v1_6 != null) {
                    v1_6.setDefaultPosition(p3);
                    return;
                }
            }
        }
        return;
    }

    public final void initData()
    {
        int v2_0;
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        i v1_2 = this.getContext();
        v1_2.getClass();
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
        if (v0_3 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = v0_3.wheelView;
            if (v0_4 != null) {
                v0_4.setOnWheelChangedListener(new fs2(this, 12));
            }
        }
        this.getMViewBinding();
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
        if (v0_7 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_8 = v0_7.contentLayout;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new u2(13));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = ((com.yunke.aioutbound.databinding.DialogWheelDataBinding) this.getMViewBinding());
        if (v0_10 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_10.getRoot();
            if (v0_11 != null) {
                v0_11.setOnClickListener(new i(this, 29));
            }
        }
        return;
    }
}
