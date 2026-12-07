package com.yunke.helper.ui.databinding;
public final class ItemHomeAddressHeaderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clChattingGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clContactsCount;
    public final androidx.constraintlayout.widget.ConstraintLayout clStartFriendCount;
    public final android.widget.ImageView ivRight;
    public final android.widget.TextView llGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slContactsCount;
    public final com.lihang.ShadowLayout slNotCommunicatedCount;
    public final android.widget.TextView tvContactsCount;
    public final android.widget.TextView tvGroup;
    public final android.widget.TextView tvStartFriendCount;

    private ItemHomeAddressHeaderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.TextView p6, com.lihang.ShadowLayout p7, com.lihang.ShadowLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clChattingGroup = p2;
        this.clContactsCount = p3;
        this.clStartFriendCount = p4;
        this.ivRight = p5;
        this.llGroup = p6;
        this.slContactsCount = p7;
        this.slNotCommunicatedCount = p8;
        this.tvContactsCount = p9;
        this.tvGroup = p10;
        this.tvStartFriendCount = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362286;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362286));
        if (v4_1 != null) {
            v0_0 = 2131362324;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362324));
            if (v5_0 != null) {
                v0_0 = 2131362644;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362644));
                if (v6_1 != null) {
                    v0_0 = 2131363727;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363727));
                    if (v7_1 != null) {
                        v0_0 = 2131363967;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363967));
                        if (v8_1 != null) {
                            v0_0 = 2131364588;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364588));
                            if (v9_1 != null) {
                                v0_0 = 2131364619;
                                com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364619));
                                if (v10_1 != null) {
                                    v0_0 = 2131365205;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365205));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365376;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365376));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365928;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365928));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding v2_1 = p2.inflate(2131559599, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeAddressHeaderBinding.bind(v2_1);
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
