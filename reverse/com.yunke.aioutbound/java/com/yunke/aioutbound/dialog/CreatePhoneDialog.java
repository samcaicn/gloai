package com.yunke.aioutbound.dialog;
public final class CreatePhoneDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public final kotlin.Lazy a;

    public CreatePhoneDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = kotlin.LazyKt.lazy(new g70(16));
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new qp0(this));
        return;
    }

    public final void initData()
    {
        int v0_4 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v0_4 != 0) {
            int v0_10 = v0_4.contentLayout;
            if (v0_10 != 0) {
                v0_10.setOnClickListener(new u2(10));
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.getRoot();
            if (v0_3 != 0) {
                v0_3.setOnClickListener(new i(this, 24));
            }
        }
        int v0_6 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v0_6 != 0) {
            int v0_7 = v0_6.recyclerView;
            if (v0_7 != 0) {
                v0_7.setAdapter(((com.yunke.aioutbound.dialog.CreateTaskSelectAdapter) this.a.getValue()));
            }
        }
        int v0_9 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
        int v1_7 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v1_7 != 0) {
            int v1_8 = v1_7.recyclerView;
            if (v1_8 != 0) {
                ee.x(v0_9, 0, v0_9, 0, v1_8);
            }
        }
        int v0_13;
        int v0_12 = ((com.yunke.aioutbound.databinding.DialogCreatePhoneBinding) this.getMViewBinding());
        if (v0_12 == 0) {
            v0_13 = 0;
        } else {
            v0_13 = v0_12.tvTitle;
        }
        int v4 = v0_13;
        String v5 = this.getContext().getString(com.yunke.lib_common.R$string.create_phone);
        v5.getClass();
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v4, v5, "手动创 ", fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_title_color));
        return;
    }
}
