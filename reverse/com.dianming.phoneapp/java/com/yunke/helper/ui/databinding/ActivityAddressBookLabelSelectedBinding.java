package com.yunke.helper.ui.databinding;
public final class ActivityAddressBookLabelSelectedBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvSelectText;

    private ActivityAddressBookLabelSelectedBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clSelect = p2;
        this.rv = p3;
        this.titleBar = p4;
        this.tvSelectText = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362605;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362605));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364389));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365839;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365839));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding v2_1 = p2.inflate(2131558464, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding.bind(v2_1);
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
