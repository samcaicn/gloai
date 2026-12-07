package com.yunke.home.databinding;
public final class ViewToolButtonWithBadgeBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.view.View tvBadge;
    public final android.widget.TextView tvButton;

    private ViewToolButtonWithBadgeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvBadge = p2;
        this.tvButton = p3;
        return;
    }

    public static com.yunke.home.databinding.ViewToolButtonWithBadgeBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ViewToolButtonWithBadgeBinding v0_0 = com.yunke.home.R$id.tvBadge;
        String v1_1 = androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0);
        if (v1_1 != null) {
            v0_0 = com.yunke.home.R$id.tvButton;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ViewToolButtonWithBadgeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ViewToolButtonWithBadgeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewToolButtonWithBadgeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewToolButtonWithBadgeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewToolButtonWithBadgeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_tool_button_with_badge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewToolButtonWithBadgeBinding.bind(v2_1);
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
