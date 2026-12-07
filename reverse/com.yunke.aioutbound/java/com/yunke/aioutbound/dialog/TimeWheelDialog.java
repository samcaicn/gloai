package com.yunke.aioutbound.dialog;
public final class TimeWheelDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public int a;
    public dm4 b;

    public TimeWheelDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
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

    public final void d(java.util.List p2, int p3)
    {
        p2.getClass();
        this.a = p3;
        com.github.gzuliyujiang.wheelview.widget.WheelView v0_1 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
        if (v0_1 != null) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v0_2 = v0_1.wheelView;
            if (v0_2 != null) {
                v0_2.setData(p2);
            }
        }
        if ((p3 < 0) || (p3 >= p2.size())) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_2 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
            if (v1_2 != null) {
                com.github.gzuliyujiang.wheelview.widget.WheelView v1_3 = v1_2.wheelView;
                if (v1_3 != null) {
                    v1_3.setDefaultPosition(0);
                }
            }
        } else {
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_5 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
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

    public final void e(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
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
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_8 = v0_4.wheelView;
            if (v0_8 != null) {
                v0_8.setOnWheelChangedListener(new o34(this, 6));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new cm4(this, 0));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.tvConfirm;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new cm4(this, 1));
            }
        }
        return;
    }
}
