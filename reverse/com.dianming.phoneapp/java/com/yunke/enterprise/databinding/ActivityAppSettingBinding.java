package com.yunke.enterprise.databinding;
public final class ActivityAppSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnLogout;
    public final com.yunke.common.widget.CircleImageView civAvater;
    public final android.widget.ImageView iv;
    public final android.widget.ImageView iv2;
    public final android.widget.ImageView ivUpdate;
    public final android.widget.ImageView ivWechatSupport;
    public final android.widget.LinearLayout llParent;
    public final android.widget.RelativeLayout rlBack;
    public final android.widget.RelativeLayout rlLogin;
    public final android.widget.RelativeLayout rlUpdateAppVersion;
    public final android.widget.RelativeLayout rlWechatSupport;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCurrentVersion;
    public final android.widget.TextView tvCurrentWechatConfig;
    public final android.widget.TextView tvHost;
    public final android.widget.TextView tvHostServer;
    public final android.widget.TextView tvLoginName;

    private ActivityAppSettingBinding(android.widget.LinearLayout p1, android.widget.Button p2, com.yunke.common.widget.CircleImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.LinearLayout p8, android.widget.RelativeLayout p9, android.widget.RelativeLayout p10, android.widget.RelativeLayout p11, android.widget.RelativeLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.btnLogout = p2;
        this.civAvater = p3;
        this.iv = p4;
        this.iv2 = p5;
        this.ivUpdate = p6;
        this.ivWechatSupport = p7;
        this.llParent = p8;
        this.rlBack = p9;
        this.rlLogin = p10;
        this.rlUpdateAppVersion = p11;
        this.rlWechatSupport = p12;
        this.tvCurrentVersion = p13;
        this.tvCurrentWechatConfig = p14;
        this.tvHost = p15;
        this.tvHostServer = p16;
        this.tvLoginName = p17;
        return;
    }

    public static com.yunke.enterprise.databinding.ActivityAppSettingBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.enterprise.R$id.btn_logout;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.enterprise.R$id.civ_avater;
            com.yunke.common.widget.CircleImageView v6_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.enterprise.R$id.iv;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.enterprise.R$id.iv2;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.enterprise.R$id.iv_update;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.enterprise.R$id.iv_wechat_support;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.enterprise.R$id.rl_back;
                                android.widget.RelativeLayout v12_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.enterprise.R$id.rl_login;
                                    android.widget.RelativeLayout v13_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.enterprise.R$id.rl_update_app_version;
                                        android.widget.RelativeLayout v14_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.enterprise.R$id.rl_wechat_support;
                                            android.widget.RelativeLayout v15_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.enterprise.R$id.tv_current_version;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.enterprise.R$id.tv_current_wechat_config;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.enterprise.R$id.tv_host;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.enterprise.R$id.tv_host_server;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.enterprise.R$id.tv_login_name;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v20_1 != null) {
                                                                    return new com.yunke.enterprise.databinding.ActivityAppSettingBinding(((android.widget.LinearLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, ((android.widget.LinearLayout) p21), v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.enterprise.databinding.ActivityAppSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ActivityAppSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ActivityAppSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ActivityAppSettingBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.activity_app_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ActivityAppSettingBinding.bind(v2_1);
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
