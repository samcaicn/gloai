package com.yunke.aioutbound.dialog;
public final class NotInTakeoverTimeDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public q a;
    public q b;

    public NotInTakeoverTimeDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void initData()
    {
        this.setCanceledOnTouchOutside(0);
        this.setCancelable(0);
        eu2 v1_3 = ((com.yunke.aioutbound.databinding.DialogNotInTakeoverTimeBinding) this.getMViewBinding());
        if (v1_3 != null) {
            eu2 v1_4 = v1_3.tvLater;
            if (v1_4 != null) {
                v1_4.setOnClickListener(new eu2(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogNotInTakeoverTimeBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvGoSettings;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new eu2(this, 1));
            }
        }
        return;
    }
}
