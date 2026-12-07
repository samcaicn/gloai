package com.yunke.module_call.databinding;
public final class WindowWheelDateBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout wheelView;

    private WindowWheelDateBinding(android.widget.FrameLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.FrameLayout p3, android.widget.TextView p4, android.widget.TextView p5, com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout p6)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.rootView = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.wheelView = p6;
        return;
    }

    public static com.yunke.module_call.databinding.WindowWheelDateBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvCancel;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v6_1 != null) {
                v0_0 = com.yunke.module_call.R$id.tvConfirm;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v7_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.wheelView;
                    com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout v8_1 = ((com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout) ww4.a(v0_0, p9));
                    if (v8_1 != null) {
                        return new com.yunke.module_call.databinding.WindowWheelDateBinding(((android.widget.FrameLayout) p9), v4_1, ((android.widget.FrameLayout) p9), v6_1, v7_1, v8_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowWheelDateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowWheelDateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowWheelDateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowWheelDateBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_wheel_date, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowWheelDateBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
