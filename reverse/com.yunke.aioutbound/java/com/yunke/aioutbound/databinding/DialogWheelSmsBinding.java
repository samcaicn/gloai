package com.yunke.aioutbound.databinding;
public final class DialogWheelSmsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout contentLayout;
    public final com.github.gzuliyujiang.wheelview.widget.WheelView firstWheelView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.github.gzuliyujiang.wheelview.widget.WheelView secondWheelView;

    private DialogWheelSmsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, com.github.gzuliyujiang.wheelview.widget.WheelView p3, com.github.gzuliyujiang.wheelview.widget.WheelView p4)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.firstWheelView = p3;
        this.secondWheelView = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSmsBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelSmsBinding v0_0 = jo3.contentLayout;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.firstWheelView;
            com.github.gzuliyujiang.wheelview.widget.WheelView v2_1 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.secondWheelView;
                com.github.gzuliyujiang.wheelview.widget.WheelView v3_1 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.DialogWheelSmsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSmsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogWheelSmsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSmsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelSmsBinding v2_1 = p2.inflate(ap3.dialog_wheel_sms, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogWheelSmsBinding.bind(v2_1);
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
