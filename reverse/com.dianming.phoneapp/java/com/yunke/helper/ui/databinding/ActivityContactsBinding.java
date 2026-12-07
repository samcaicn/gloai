package com.yunke.helper.ui.databinding;
public final class ActivityContactsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout glGroup;
    public final android.widget.TextView groupBtn;
    public final android.widget.ImageView ivNotAdd;
    public final android.widget.ImageView ivScreening;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvContacts;
    public final com.yunke.view.PTRefresh srlContacts;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvManagement;
    public final android.widget.TextView tvNotAdd;
    public final android.view.View viewLine;

    private ActivityContactsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.ImageView p5, android.widget.ImageView p6, androidx.recyclerview.widget.RecyclerView p7, com.yunke.view.PTRefresh p8, com.yunke.view.TitlebarUI p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.glGroup = p3;
        this.groupBtn = p4;
        this.ivNotAdd = p5;
        this.ivScreening = p6;
        this.rvContacts = p7;
        this.srlContacts = p8;
        this.titlebar = p9;
        this.tvAll = p10;
        this.tvManagement = p11;
        this.tvNotAdd = p12;
        this.viewLine = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362078;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362078));
        if (v5_1 != null) {
            v1_0 = 2131363244;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363244));
            if (v6_1 != null) {
                v1_0 = 2131363265;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363265));
                if (v7_1 != null) {
                    v1_0 = 2131363653;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363653));
                    if (v8_1 != null) {
                        v1_0 = 2131363736;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363736));
                        if (v9_1 != null) {
                            v1_0 = 2131364400;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364400));
                            if (v10_1 != null) {
                                v1_0 = 2131364699;
                                com.yunke.view.PTRefresh v11_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364699));
                                if (v11_1 != null) {
                                    v1_0 = 2131364893;
                                    com.yunke.view.TitlebarUI v12_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364893));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365037;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365037));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365508;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365508));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365617;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365617));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366316;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366316);
                                                    if (v16 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivityContactsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityContactsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityContactsBinding v2_1 = p2.inflate(2131558541, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityContactsBinding.bind(v2_1);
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
