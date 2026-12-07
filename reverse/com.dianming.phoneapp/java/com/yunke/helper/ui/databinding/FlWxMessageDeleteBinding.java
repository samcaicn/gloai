package com.yunke.helper.ui.databinding;
public final class FlWxMessageDeleteBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout clContainer;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvDelete;

    private FlWxMessageDeleteBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clContainer = p2;
        this.tvCancel = p3;
        this.tvDelete = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding bind(android.view.View p4)
    {
        String v1_1 = 2131365114;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365114));
        if (v2_1 != null) {
            v1_1 = 2131365278;
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365278));
            if (v3_0 != null) {
                return new com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding v2_1 = p2.inflate(2131559162, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FlWxMessageDeleteBinding.bind(v2_1);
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
