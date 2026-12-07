package com.yunke.aioutbound.dialog;
public final class ReplayRulesWindow extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int a;

    public ReplayRulesWindow(android.content.Context p2)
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
        int v2_2 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new ev3(this));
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

    public final void initData()
    {
        int v2_0;
        android.widget.ImageButton v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        dv3 v1_2 = this.getContext();
        v1_2.getClass();
        int v2_6 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v2_6 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_6.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.ImageButton v0_3 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.ImageButton v0_4 = v0_3.recyclerView;
            if (v0_4 != null) {
                v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        android.widget.ImageButton v0_6 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.ImageButton v0_7 = v0_6.recyclerView;
            if (v0_7 != null) {
                dv3 v1_4 = new com.yunke.aioutbound.dialog.ReplayRulesWindow$ReplayRulesAdapter();
                int v2_3 = new java.util.ArrayList();
                v2_3.add(this.getContext().getString(com.yunke.lib_common.R$string.replay_rules_remark_text1));
                v2_3.add(this.getContext().getString(com.yunke.lib_common.R$string.replay_rules_remark_text2));
                v2_3.add(this.getContext().getString(com.yunke.lib_common.R$string.replay_rules_remark_text3));
                v1_4.setList(v2_3);
                v0_7.setAdapter(v1_4);
            }
        }
        android.widget.ImageButton v0_9 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.ImageButton v0_10 = v0_9.contentLayout;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new u2(24));
            }
        }
        android.widget.ImageButton v0_12 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.ImageButton v0_13 = v0_12.getRoot();
            if (v0_13 != null) {
                v0_13.setOnClickListener(new dv3(this, 0));
            }
        }
        android.widget.ImageButton v0_15 = ((com.yunke.aioutbound.databinding.WindowReplayRulesBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.ImageButton v0_16 = v0_15.ibClose;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new dv3(this, 1));
            }
        }
        return;
    }
}
