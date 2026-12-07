package com.yunke.aioutbound.dialog;
public final class DateWeekDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public final kotlin.jvm.functions.Function1 a;
    public com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter b;

    public DateWeekDialog(android.content.Context p2, kotlin.jvm.functions.Function1 p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        return;
    }

    public synthetic DateWeekDialog(android.content.Context p1, kotlin.jvm.functions.Function1 p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = new t70(17);
        }
        this(p1, p2);
        return;
    }

    public final void initData()
    {
        int v2_0;
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        xs3 v1_2 = this.getContext();
        v1_2.getClass();
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogDateWeekBinding) this.getMViewBinding());
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_3 = ((com.yunke.aioutbound.databinding.DialogDateWeekBinding) this.getMViewBinding());
        if (v0_3 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_4 = v0_3.contentLayout;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new u2(14));
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_6 = ((com.yunke.aioutbound.databinding.DialogDateWeekBinding) this.getMViewBinding());
        if (v0_6 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new t01(this, 0));
            }
        }
        this.b = new com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter();
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_11 = ((com.yunke.aioutbound.databinding.DialogDateWeekBinding) this.getMViewBinding());
        if (v0_11 != null) {
            com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_12 = v0_11.recyclerView;
            if (v0_12 != null) {
                v0_12.setAdapter(this.b);
            }
        }
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_13 = this.b;
        if (v0_13 != null) {
            v0_13.setOnItemClickListener(new xs3(this, 12));
        }
        return;
    }
}
