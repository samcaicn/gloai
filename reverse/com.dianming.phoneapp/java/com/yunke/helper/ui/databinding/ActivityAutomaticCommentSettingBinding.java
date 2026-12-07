package com.yunke.helper.ui.databinding;
public final class ActivityAutomaticCommentSettingBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.EditText etVerify;
    public final android.widget.ImageView image2;
    public final android.widget.LinearLayout ll;
    public final android.widget.LinearLayout llAddCount;
    private final android.widget.LinearLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton switch1;
    public final android.widget.TextView textView26;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvVideo;

    private ActivityAutomaticCommentSettingBinding(android.widget.LinearLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.EditText p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, com.kyleduo.switchbutton.SwitchButton p8, android.widget.TextView p9, com.yunke.view.TitlebarUI p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.etVerify = p4;
        this.image2 = p5;
        this.ll = p6;
        this.llAddCount = p7;
        this.switch1 = p8;
        this.textView26 = p9;
        this.titlebar = p10;
        this.tvVideo = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding bind(android.view.View p14)
    {
        int v0_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v4_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131361917));
        if (v4_1 != null) {
            v0_0 = 2131361952;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131361952));
            if (v5_0 != null) {
                v0_0 = 2131363120;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363120));
                if (v6_1 != null) {
                    v0_0 = 2131363353;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363353));
                    if (v7_1 != null) {
                        v0_0 = 2131363925;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363925));
                        if (v8_1 != null) {
                            v0_0 = 2131363928;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363928));
                            if (v9_1 != null) {
                                v0_0 = 2131364738;
                                com.kyleduo.switchbutton.SwitchButton v10_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364738));
                                if (v10_1 != null) {
                                    v0_0 = 2131364832;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364832));
                                    if (v11_1 != null) {
                                        v0_0 = 2131364893;
                                        com.yunke.view.TitlebarUI v12_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364893));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366117;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366117));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding(((android.widget.LinearLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding v2_1 = p2.inflate(2131558509, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAutomaticCommentSettingBinding.bind(v2_1);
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
