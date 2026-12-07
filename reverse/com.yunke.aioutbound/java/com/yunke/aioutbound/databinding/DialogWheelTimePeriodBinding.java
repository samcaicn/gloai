package com.yunke.aioutbound.databinding;
public final class DialogWheelTimePeriodBinding implements androidx.viewbinding.ViewBinding {
    public final com.github.gzuliyujiang.wheelview.widget.WheelView endWheelView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.github.gzuliyujiang.wheelview.widget.WheelView startWheelView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private DialogWheelTimePeriodBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.github.gzuliyujiang.wheelview.widget.WheelView p2, com.github.gzuliyujiang.wheelview.widget.WheelView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.endWheelView = p2;
        this.startWheelView = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.endWheelView;
        com.github.gzuliyujiang.wheelview.widget.WheelView v4_1 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.startWheelView;
            com.github.gzuliyujiang.wheelview.widget.WheelView v5_0 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvConfirm;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding v2_1 = p2.inflate(ap3.dialog_wheel_time_period, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogWheelTimePeriodBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
