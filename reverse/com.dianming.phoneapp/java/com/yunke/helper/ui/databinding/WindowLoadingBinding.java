package com.yunke.helper.ui.databinding;
public final class WindowLoadingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RelativeLayout rlContainer;
    private final android.widget.RelativeLayout rootView;

    private WindowLoadingBinding(android.widget.RelativeLayout p1, android.widget.RelativeLayout p2)
    {
        this.rootView = p1;
        this.rlContainer = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowLoadingBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364356));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364356)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowLoadingBinding(((android.widget.RelativeLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowLoadingBinding v2_1 = p2.inflate(2131560541, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowLoadingBinding.bind(v2_1);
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
