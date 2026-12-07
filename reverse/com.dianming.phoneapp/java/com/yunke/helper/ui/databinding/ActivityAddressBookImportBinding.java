package com.yunke.helper.ui.databinding;
public final class ActivityAddressBookImportBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clNot;
    public final android.widget.ImageView image;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvContacts;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAndroid;
    public final android.widget.TextView tvAndroidHint;
    public final android.widget.TextView tvIos;

    private ActivityAddressBookImportBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clNot = p3;
        this.image = p4;
        this.rvContacts = p5;
        this.titleBar = p6;
        this.tvAndroid = p7;
        this.tvAndroidHint = p8;
        this.tvIos = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding bind(android.view.View p12)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362514;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362514));
            if (v5_0 != null) {
                v0_0 = 2131363351;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363351));
                if (v6_1 != null) {
                    v0_0 = 2131364400;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364400));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131365045;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365045));
                            if (v9_1 != null) {
                                v0_0 = 2131365046;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365046));
                                if (v10_1 != null) {
                                    v0_0 = 2131365431;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365431));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding v2_1 = p2.inflate(2131558462, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddressBookImportBinding.bind(v2_1);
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
