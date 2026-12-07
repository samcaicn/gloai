package com.yunke.aioutbound.databinding;
public final class DialogWheelDataBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout contentLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.github.gzuliyujiang.wheelview.widget.WheelView wheelView;

    private DialogWheelDataBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, com.github.gzuliyujiang.wheelview.widget.WheelView p3)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.wheelView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelDataBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.DialogWheelDataBinding v0_0 = jo3.contentLayout;
        android.widget.FrameLayout v1_1 = ((android.widget.FrameLayout) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.wheelView;
            com.github.gzuliyujiang.wheelview.widget.WheelView v2_1 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.DialogWheelDataBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelDataBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogWheelDataBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogWheelDataBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelDataBinding v2_1 = p2.inflate(ap3.dialog_wheel_data, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogWheelDataBinding.bind(v2_1);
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
