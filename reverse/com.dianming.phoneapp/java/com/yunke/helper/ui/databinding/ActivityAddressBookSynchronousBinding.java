package com.yunke.helper.ui.databinding;
public final class ActivityAddressBookSynchronousBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivAll;
    public final android.widget.ImageView ivQuick;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAllHint;
    public final android.widget.TextView tvQuickHint;

    private ActivityAddressBookSynchronousBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivAll = p2;
        this.ivQuick = p3;
        this.titleBar = p4;
        this.tvAllHint = p5;
        this.tvQuickHint = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363442;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363442));
        if (v4_1 != null) {
            v0_0 = 2131363703;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363703));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365038;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365038));
                    if (v7_1 != null) {
                        v0_0 = 2131365735;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365735));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding v2_1 = p2.inflate(2131558465, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddressBookSynchronousBinding.bind(v2_1);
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
