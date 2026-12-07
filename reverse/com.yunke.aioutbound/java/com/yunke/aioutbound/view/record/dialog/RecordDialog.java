package com.yunke.aioutbound.view.record.dialog;
public final class RecordDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public zr3 a;

    public RecordDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.transparentDialog);
        return;
    }

    public final void c()
    {
        com.yunke.lib_common.animation.AnimationUtil v0_1 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v0_1 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_2 = v0_1.contentLayout;
            if (v0_2 != null) {
                v0_2.c();
            }
        }
        int v2_2;
        com.yunke.lib_common.animation.AnimationUtil v0_4 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.contentLayout;
        }
        v0_4.startAnimation(v1, v2_2, com.yunke.module_base.R$anim.view_out_from_down, new cs3(this));
        return;
    }

    public final void initData()
    {
        bs3 v2_0;
        kotlin.jvm.internal.Ref$ObjectRef v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        com.yunke.aioutbound.view.RecordView v1_3 = this.getContext();
        v1_3.getClass();
        bs3 v2_10 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v2_10 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_10.contentLayout;
        }
        v0_1.startAnimation(v1_3, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        kotlin.jvm.internal.Ref$ObjectRef v0_3 = new kotlin.jvm.internal.Ref$ObjectRef();
        com.yunke.aioutbound.view.RecordView v1_0 = System.currentTimeMillis();
        int v3_1 = xr3.b.a();
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(v1_0);
        v4_2.append(v3_1);
        v0_3.element = v4_2.toString();
        com.yunke.aioutbound.view.RecordView v1_4 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v1_4 != null) {
            com.yunke.aioutbound.view.RecordView v1_5 = v1_4.contentLayout;
            if (v1_5 != null) {
                v1_5.setFileName(((String) v0_3.element));
            }
        }
        com.yunke.aioutbound.view.RecordView v1_7 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v1_7 != null) {
            com.yunke.aioutbound.view.RecordView v1_8 = v1_7.contentLayout;
            if (v1_8 != null) {
                v1_8.setCancelListener(new as3(this, v0_3));
            }
        }
        com.yunke.aioutbound.view.RecordView v1_10 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v1_10 != null) {
            com.yunke.aioutbound.view.RecordView v1_11 = v1_10.rootView;
            if (v1_11 != null) {
                v1_11.setOnClickListener(new dt1(7, this, v0_3));
            }
        }
        com.yunke.aioutbound.view.RecordView v1_13 = ((com.yunke.aioutbound.databinding.DialogRecordBinding) this.getMViewBinding());
        if (v1_13 != null) {
            com.yunke.aioutbound.view.RecordView v1_14 = v1_13.contentLayout;
            if (v1_14 != null) {
                v1_14.setConfirmListener(new bs3(this, v0_3));
            }
        }
        return;
    }
}
