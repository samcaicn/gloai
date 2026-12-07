package com.yunke.helper.ui.databinding;
public final class CpListItemLocationLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout clLocation;
    public final android.widget.TextView cpListItemLocation;
    public final android.widget.FrameLayout cpListItemLocationLayout;
    private final android.widget.LinearLayout rootView;

    private CpListItemLocationLayoutBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.FrameLayout p4)
    {
        this.rootView = p1;
        this.clLocation = p2;
        this.cpListItemLocation = p3;
        this.cpListItemLocationLayout = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding bind(android.view.View p4)
    {
        String v1_1 = 2131362858;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362858));
        if (v2_1 != null) {
            v1_1 = 2131362859;
            android.widget.FrameLayout v3_0 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362859));
            if (v3_0 != null) {
                return new com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding v2_1 = p2.inflate(2131559055, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpListItemLocationLayoutBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
