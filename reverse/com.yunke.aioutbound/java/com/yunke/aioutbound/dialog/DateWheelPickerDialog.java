package com.yunke.aioutbound.dialog;
public final class DateWheelPickerDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public long a;
    public x01 b;

    public DateWheelPickerDialog(android.content.Context p3)
    {
        p3.getClass();
        super(p3);
        super.a = System.currentTimeMillis();
        return;
    }

    public final void c()
    {
        this.show();
        android.view.Window v0 = this.getWindow();
        if (v0 != null) {
            int v1_0;
            int v1_1 = this.getWindow();
            if (v1_1 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = v1_1.getAttributes();
                if (v1_0 == 0) {
                } else {
                    v1_0.width = ((com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext()) * 300) / 375);
                    v1_0.height = ((int) ((((double) com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext())) * 4614388178203810202) / 4613937818241073152));
                }
            }
            v0.setAttributes(v1_0);
        }
        return;
    }

    public final void initData()
    {
        com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_4 = ((com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding) this.getMViewBinding());
        if (v0_4 != null) {
            com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_8 = v0_4.tvCancel;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new w01(this, 0));
            }
        }
        com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_2 = ((com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding) this.getMViewBinding());
        if (v0_2 != null) {
            com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new w01(this, 1));
            }
        }
        com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_6 = ((com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding) this.getMViewBinding());
        if (v0_6 != null) {
            com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_7 = v0_6.wheelView;
            if (v0_7 != null) {
                int v2_3 = n01.d(2000, 1, 1);
                n01 v3_1 = n01.d(2100, 12, 30);
                java.util.Calendar v4_1 = java.util.Calendar.getInstance();
                v0_7.n(v2_3, v3_1, n01.d(v4_1.get(1), (v4_1.get(2) + 1), v4_1.get(5)));
            }
        }
        com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_10 = ((com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding) this.getMViewBinding());
        if (v0_10 != null) {
            com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v0_11 = v0_10.wheelView;
            if (v0_11 != null) {
                v0_11.setOnDateSelectedListener(new de(this, 7));
            }
        }
        return;
    }
}
