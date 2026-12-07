package com.yunke.helper.ui.databinding;
public final class ActivityFragemntAddBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout fragment;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;

    private ActivityFragemntAddBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, com.yunke.view.TitlebarUI p3)
    {
        this.rootView = p1;
        this.fragment = p2;
        this.titleBar = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityFragemntAddBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityFragemntAddBinding v0_0 = 2131363227;
        String v1_2 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363227));
        if (v1_2 != null) {
            v0_0 = 2131364887;
            com.yunke.view.TitlebarUI v2_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364887));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityFragemntAddBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityFragemntAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityFragemntAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityFragemntAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityFragemntAddBinding v2_1 = p2.inflate(2131558555, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityFragemntAddBinding.bind(v2_1);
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
