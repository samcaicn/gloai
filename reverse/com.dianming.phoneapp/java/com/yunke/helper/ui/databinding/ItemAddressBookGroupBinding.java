package com.yunke.helper.ui.databinding;
public final class ItemAddressBookGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final com.zhy.view.flowlayout.TagFlowLayout glLable2;
    public final com.yunke.common.widget.CircleImageView ivAvatar;
    public final android.widget.ImageView ivCall;
    public final android.widget.ImageView ivGender;
    public final android.widget.ImageView ivMassage;
    public final android.widget.ImageView ivTop;
    public final android.widget.ImageView ivWechat;
    public final android.widget.ImageView ivWework;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChatTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvState;

    private ItemAddressBookGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.zhy.view.flowlayout.TagFlowLayout p5, com.yunke.common.widget.CircleImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, android.widget.ImageView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.clItem = p3;
        this.clLabel = p4;
        this.glLable2 = p5;
        this.ivAvatar = p6;
        this.ivCall = p7;
        this.ivGender = p8;
        this.ivMassage = p9;
        this.ivTop = p10;
        this.ivWechat = p11;
        this.ivWework = p12;
        this.tvChatTime = p13;
        this.tvName = p14;
        this.tvState = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362078;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362078));
        if (v5_1 != null) {
            v1_0 = 2131362433;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362433));
            if (v6_1 != null) {
                v1_0 = 2131362451;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362451));
                if (v7_1 != null) {
                    v1_0 = 2131363246;
                    com.zhy.view.flowlayout.TagFlowLayout v8_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363246));
                    if (v8_1 != null) {
                        v1_0 = 2131363452;
                        com.yunke.common.widget.CircleImageView v9_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363452));
                        if (v9_1 != null) {
                            v1_0 = 2131363470;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363470));
                            if (v10_1 != null) {
                                v1_0 = 2131363560;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363560));
                                if (v11_1 != null) {
                                    v1_0 = 2131363627;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363627));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363808;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363808));
                                        if (v13_1 != null) {
                                            v1_0 = 2131363831;
                                            android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363831));
                                            if (v14_1 != null) {
                                                v1_0 = 2131363839;
                                                android.widget.ImageView v15_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363839));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365127;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365127));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365595;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365595));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131365941;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365941));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding v2_1 = p2.inflate(2131559509, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAddressBookGroupBinding.bind(v2_1);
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
