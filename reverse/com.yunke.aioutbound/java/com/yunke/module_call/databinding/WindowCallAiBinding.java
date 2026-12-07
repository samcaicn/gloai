package com.yunke.module_call.databinding;
public final class WindowCallAiBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowCallAiBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        return;
    }

    public static com.yunke.module_call.databinding.WindowCallAiBinding bind(android.view.View p2)
    {
        String v0_0 = com.yunke.module_call.R$id.ivIcon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.module_call.databinding.WindowCallAiBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_1);
        }
    }

    public static com.yunke.module_call.databinding.WindowCallAiBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowCallAiBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowCallAiBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowCallAiBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_call_ai, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowCallAiBinding.bind(v2_1);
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
