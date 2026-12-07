package com.yunke.helper.ui.databinding;
public final class ViewNavigationBarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivFunction;
    private final android.view.View rootView;
    public final android.widget.TextView tvAvailableNumber;
    public final android.widget.TextView tvCumulative;
    public final android.widget.TextView tvCumulativeNumber;

    private ViewNavigationBarBinding(android.view.View p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivFunction = p2;
        this.tvAvailableNumber = p3;
        this.tvCumulative = p4;
        this.tvCumulativeNumber = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewNavigationBarBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363558;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363558));
        if (v4_1 != null) {
            v0_0 = 2131365077;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365077));
            if (v5_0 != null) {
                v0_0 = 2131365248;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365248));
                if (v6_1 != null) {
                    v0_0 = 2131365249;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365249));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ViewNavigationBarBinding(p8, v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewNavigationBarBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560469, p2);
            return com.yunke.helper.ui.databinding.ViewNavigationBarBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
