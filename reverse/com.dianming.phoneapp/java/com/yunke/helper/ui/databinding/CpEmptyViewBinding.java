package com.yunke.helper.ui.databinding;
public final class CpEmptyViewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout cpEmptyView;
    public final android.widget.ImageView cpNoResultIcon;
    public final android.widget.TextView cpNoResultText;
    private final android.widget.LinearLayout rootView;

    private CpEmptyViewBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.cpEmptyView = p2;
        this.cpNoResultIcon = p3;
        this.cpNoResultText = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpEmptyViewBinding bind(android.view.View p4)
    {
        String v1_1 = 2131362861;
        android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362861));
        if (v2_1 != null) {
            v1_1 = 2131362862;
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362862));
            if (v3_0 != null) {
                return new com.yunke.helper.ui.databinding.CpEmptyViewBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.helper.ui.databinding.CpEmptyViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpEmptyViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpEmptyViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpEmptyViewBinding v2_1 = p2.inflate(2131559051, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpEmptyViewBinding.bind(v2_1);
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
