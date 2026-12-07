package com.yunke.aioutbound.dialog;
public final class DateWheelDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public int a;
    public xs3 b;

    public DateWheelDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_8 = v0_4.wheelView;
            if (v0_8 != null) {
                v0_8.setOnWheelChangedListener(new cs1(this, 13));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new v01(this, 0));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.tvConfirm;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new v01(this, 1));
            }
        }
        return;
    }
}
