package com.yunke.aioutbound.dialog;
public final class CalendarDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public com.yunke.lib_common.listener.OnCallbackListener a;

    public CalendarDialog(android.content.Context p2)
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
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new m20(this));
        return;
    }

    public final void d(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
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
        com.yunke.lib_common.listener.ViewClick v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        f v1_2 = this.getContext();
        v1_2.getClass();
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        android.widget.ImageButton v3 = 0;
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        com.yunke.lib_common.listener.ViewClick v0_3 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        if (v0_3 != null) {
            com.yunke.lib_common.listener.ViewClick v0_4 = v0_3.contentLayout;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new u2(4));
            }
        }
        com.yunke.lib_common.listener.ViewClick v0_6 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        if (v0_6 != null) {
            com.yunke.lib_common.listener.ViewClick v0_7 = v0_6.getRoot();
            if (v0_7 != null) {
                v0_7.setOnClickListener(new i(this, 10));
            }
        }
        com.yunke.lib_common.listener.ViewClick v0_9 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        if (v0_9 != null) {
            com.yunke.lib_common.listener.ViewClick v0_10 = v0_9.calendarView;
            if (v0_10 != null) {
                v0_10.setListener(new l20(this));
            }
        }
        f v1_8 = ((com.yunke.aioutbound.databinding.DialogCalendarBinding) this.getMViewBinding());
        if (v1_8 != null) {
            v3 = v1_8.ibClose;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v3, new f(this, 12));
        return;
    }
}
