package com.yunke.helper.ui.databinding;
public final class ActivityPushCardBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView circleImageView;
    public final android.widget.EditText etPhone;
    public final android.widget.EditText etRemark;
    public final android.widget.EditText etWid;
    public final android.widget.TextView getCard;
    public final android.widget.ImageView qrCode;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAttribute;
    public final android.widget.TextView tvIndustry;
    public final android.widget.TextView tvOk;
    public final android.widget.TextView tvRegion;

    private ActivityPushCardBinding(android.widget.LinearLayout p1, com.yunke.common.widget.CircleImageView p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.TextView p6, android.widget.ImageView p7, com.yunke.view.TitlebarUI p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.circleImageView = p2;
        this.etPhone = p3;
        this.etRemark = p4;
        this.etWid = p5;
        this.getCard = p6;
        this.qrCode = p7;
        this.titlebar = p8;
        this.tvAttribute = p9;
        this.tvIndustry = p10;
        this.tvOk = p11;
        this.tvRegion = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPushCardBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362175;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362175));
        if (v4_1 != null) {
            v0_0 = 2131363097;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363097));
            if (v5_0 != null) {
                v0_0 = 2131363102;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363102));
                if (v6_1 != null) {
                    v0_0 = 2131363123;
                    android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363123));
                    if (v7_1 != null) {
                        v0_0 = 2131363240;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363240));
                        if (v8_1 != null) {
                            v0_0 = 2131364267;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364267));
                            if (v9_1 != null) {
                                v0_0 = 2131364893;
                                com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364893));
                                if (v10_1 != null) {
                                    v0_0 = 2131365069;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365069));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365411;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365411));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365649;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365649));
                                            if (v13_1 != null) {
                                                v0_0 = 2131365760;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365760));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivityPushCardBinding(((android.widget.LinearLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityPushCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPushCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPushCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPushCardBinding v2_1 = p2.inflate(2131558639, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPushCardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
