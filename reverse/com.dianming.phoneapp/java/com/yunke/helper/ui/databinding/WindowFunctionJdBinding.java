package com.yunke.helper.ui.databinding;
public final class WindowFunctionJdBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivStartImage;
    public final android.widget.RelativeLayout llContainer;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvToast;

    private WindowFunctionJdBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.RelativeLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivStartImage = p2;
        this.llContainer = p3;
        this.tvToast = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionJdBinding bind(android.view.View p4)
    {
        int v0_0 = 2131363768;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363768));
        if (v1_2 != null) {
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366070));
            if (v3_0 == null) {
                v0_0 = 2131366070;
            } else {
                return new com.yunke.helper.ui.databinding.WindowFunctionJdBinding(((android.widget.RelativeLayout) p4), v1_2, ((android.widget.RelativeLayout) p4), v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionJdBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionJdBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionJdBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionJdBinding v2_1 = p2.inflate(2131560531, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionJdBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
