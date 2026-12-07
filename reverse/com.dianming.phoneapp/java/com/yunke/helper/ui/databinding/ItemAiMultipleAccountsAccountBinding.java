package com.yunke.helper.ui.databinding;
public final class ItemAiMultipleAccountsAccountBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivAvatar;
    public final android.widget.ImageView ivCheck;
    public final android.widget.ImageView ivStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemAiMultipleAccountsAccountBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivAvatar = p2;
        this.ivCheck = p3;
        this.ivStatus = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363452;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363452));
        if (v4_1 != null) {
            v0_0 = 2131363478;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363478));
            if (v5_0 != null) {
                v0_0 = 2131363770;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363770));
                if (v6_1 != null) {
                    v0_0 = 2131365595;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365595));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding v2_1 = p2.inflate(2131559535, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiMultipleAccountsAccountBinding.bind(v2_1);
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
