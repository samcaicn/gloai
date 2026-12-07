package com.yunke.aioutbound.databinding;
public final class DialogWheelPickerDateBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;
    public final com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout wheelView;

    private DialogWheelPickerDateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout p5)
    {
        this.rootView = p1;
        this.tvCancel = p2;
        this.tvConfirm = p3;
        this.tvTitle = p4;
        this.wheelView = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.tvCancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvConfirm;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvTitle;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.wheelView;
                    com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout v7_1 = ((com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding v2_1 = p2.inflate(ap3.dialog_wheel_picker_date, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogWheelPickerDateBinding.bind(v2_1);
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
