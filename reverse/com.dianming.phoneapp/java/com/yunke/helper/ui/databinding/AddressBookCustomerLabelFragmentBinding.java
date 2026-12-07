package com.yunke.helper.ui.databinding;
public final class AddressBookCustomerLabelFragmentBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clHelperEdit;
    public final androidx.constraintlayout.widget.ConstraintLayout clHelperLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clWechatEdit;
    public final androidx.constraintlayout.widget.ConstraintLayout clWechatLabel;
    public final com.zhy.view.flowlayout.TagFlowLayout helperLable;
    public final android.widget.ImageView ivHelperRight;
    public final android.widget.ImageView ivWechatRight;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvHelperEdit;
    public final android.widget.TextView tvHelperLabelTitle;
    public final android.widget.TextView tvWechatEdit;
    public final android.widget.TextView tvWechatLabelTitle;
    public final com.zhy.view.flowlayout.TagFlowLayout wechatLable;

    private AddressBookCustomerLabelFragmentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.zhy.view.flowlayout.TagFlowLayout p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, com.zhy.view.flowlayout.TagFlowLayout p13)
    {
        this.rootView = p1;
        this.clHelperEdit = p2;
        this.clHelperLabel = p3;
        this.clWechatEdit = p4;
        this.clWechatLabel = p5;
        this.helperLable = p6;
        this.ivHelperRight = p7;
        this.ivWechatRight = p8;
        this.tvHelperEdit = p9;
        this.tvHelperLabelTitle = p10;
        this.tvWechatEdit = p11;
        this.tvWechatLabelTitle = p12;
        this.wechatLable = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362411;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362411));
        if (v5_1 != null) {
            v1_0 = 2131362412;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362412));
            if (v6_1 != null) {
                v1_0 = 2131362752;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362752));
                if (v7_1 != null) {
                    v1_0 = 2131362754;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362754));
                    if (v8_1 != null) {
                        v1_0 = 2131363322;
                        com.zhy.view.flowlayout.TagFlowLayout v9_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363322));
                        if (v9_1 != null) {
                            v1_0 = 2131363578;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363578));
                            if (v10_1 != null) {
                                v1_0 = 2131363836;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363836));
                                if (v11_1 != null) {
                                    v1_0 = 2131365397;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365397));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365398;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365398));
                                        if (v13_1 != null) {
                                            v1_0 = 2131366144;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366144));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366148;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366148));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366378;
                                                    com.zhy.view.flowlayout.TagFlowLayout v16_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366378));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding v2_1 = p2.inflate(2131558721, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.AddressBookCustomerLabelFragmentBinding.bind(v2_1);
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
