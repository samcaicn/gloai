package com.yunke.helper.ui.databinding;
public final class IteamWindowSelectContactLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCancel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private IteamWindowSelectContactLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivCancel = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding v0_0 = 2131363472;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363472));
        if (v1_2 != null) {
            v0_0 = 2131365595;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365595));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding v2_1 = p2.inflate(2131559502, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.IteamWindowSelectContactLabelBinding.bind(v2_1);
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
