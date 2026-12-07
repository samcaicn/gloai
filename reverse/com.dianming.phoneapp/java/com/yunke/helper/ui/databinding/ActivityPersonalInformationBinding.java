package com.yunke.helper.ui.databinding;
public final class ActivityPersonalInformationBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView ivAvatar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvHead;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNameLeft;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvPhoneLeft;
    public final android.widget.TextView tvWechat;
    public final android.widget.TextView tvWechatLeft;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;
    public final android.view.View viewLine3;

    private ActivityPersonalInformationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, com.yunke.view.TitlebarUI p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11, android.view.View p12, android.view.View p13)
    {
        this.rootView = p1;
        this.ivAvatar = p2;
        this.titleBar = p3;
        this.tvHead = p4;
        this.tvName = p5;
        this.tvNameLeft = p6;
        this.tvPhone = p7;
        this.tvPhoneLeft = p8;
        this.tvWechat = p9;
        this.tvWechatLeft = p10;
        this.viewLine = p11;
        this.viewLine2 = p12;
        this.viewLine3 = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding bind(android.view.View p17)
    {
        int v1_0 = 2131363452;
        com.yunke.common.widget.CircleImageView v5_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363452));
        if (v5_1 != null) {
            v1_0 = 2131364887;
            com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364887));
            if (v6_1 != null) {
                v1_0 = 2131365394;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365394));
                if (v7_1 != null) {
                    v1_0 = 2131365595;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365595));
                    if (v8_1 != null) {
                        v1_0 = 2131365599;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365599));
                        if (v9_1 != null) {
                            v1_0 = 2131365688;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365688));
                            if (v10_1 != null) {
                                v1_0 = 2131365691;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365691));
                                if (v11_1 != null) {
                                    v1_0 = 2131366143;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366143));
                                    if (v12_1 != null) {
                                        v1_0 = 2131366149;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366149));
                                        if (v13_1 != null) {
                                            v1_0 = 2131366316;
                                            android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366316);
                                            if (v14 != null) {
                                                v1_0 = 2131366324;
                                                android.view.View v15 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366324);
                                                if (v15 != null) {
                                                    v1_0 = 2131366325;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366325);
                                                    if (v16 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14, v15, v16);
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

    public static com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding v2_1 = p2.inflate(2131558626, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPersonalInformationBinding.bind(v2_1);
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
