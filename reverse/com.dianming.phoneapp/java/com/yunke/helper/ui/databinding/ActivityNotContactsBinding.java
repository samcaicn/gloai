package com.yunke.helper.ui.databinding;
public final class ActivityNotContactsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout glGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvContacts;
    public final com.yunke.view.PTRefresh srlContacts;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvAll;

    private ActivityNotContactsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, com.yunke.view.PTRefresh p5, android.widget.TextView p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.glGroup = p3;
        this.rvContacts = p4;
        this.srlContacts = p5;
        this.titleBar = p6;
        this.titlebar = p7;
        this.tvAdd = p8;
        this.tvAll = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityNotContactsBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362078;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362078));
        if (v4_1 != null) {
            v0_0 = 2131363244;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363244));
            if (v5_0 != null) {
                v0_0 = 2131364400;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364400));
                if (v6_1 != null) {
                    v0_0 = 2131364699;
                    com.yunke.view.PTRefresh v7_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364699));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131364893;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364893));
                            if (v9_1 != null) {
                                v0_0 = 2131364967;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364967));
                                if (v10_1 != null) {
                                    v0_0 = 2131365037;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365037));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityNotContactsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityNotContactsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityNotContactsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityNotContactsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityNotContactsBinding v2_1 = p2.inflate(2131558621, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityNotContactsBinding.bind(v2_1);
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
