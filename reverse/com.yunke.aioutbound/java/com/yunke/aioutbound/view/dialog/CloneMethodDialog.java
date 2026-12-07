package com.yunke.aioutbound.view.dialog;
public final class CloneMethodDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public kotlin.jvm.functions.Function0 a;
    public kotlin.jvm.functions.Function0 b;
    public kotlin.jvm.functions.Function0 c;

    public CloneMethodDialog(android.content.Context p2)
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
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new pg0(this));
        return;
    }

    public final void d(int p10)
    {
        int v0_3;
        String v5 = this.getContext().getString(com.yunke.lib_common.R$string.remaining_clone_count, new Object[] {String.valueOf(p10)}));
        v5.getClass();
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.tvRemaining;
        }
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v0_3, v5, String.valueOf(p10), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    public final void initData()
    {
        int v2_0;
        android.widget.TextView v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        og0 v1_2 = this.getContext();
        v1_2.getClass();
        int v2_7 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v2_7 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_7.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.contentLayout;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new u2(6));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new og0(this, 0));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.tvRecord;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new og0(this, 1));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.tvUpload;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new og0(this, 2));
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.tvCallRecord;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new og0(this, 3));
            }
        }
        android.widget.TextView v0_18 = ((com.yunke.aioutbound.databinding.DialogCloneMethodBinding) this.getMViewBinding());
        if (v0_18 != null) {
            android.widget.TextView v0_19 = v0_18.tvCancel;
            if (v0_19 != null) {
                v0_19.setOnClickListener(new og0(this, 4));
            }
        }
        return;
    }
}
