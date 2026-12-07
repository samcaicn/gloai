package com.yunke.helper.ui.databinding;
public final class ActivityWechatStepNumberBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    public final android.widget.TextView editText;
    public final android.widget.ImageView image;
    public final android.widget.LinearLayout label;
    public final android.widget.LinearLayout llAdd;
    public final android.widget.LinearLayout llAddCount;
    private final android.widget.LinearLayout rootView;
    public final android.widget.RelativeLayout settingLabel;
    public final com.kyleduo.switchbutton.SwitchButton switch1;
    public final android.widget.TextView textView2;
    public final android.widget.TextView textView9;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tv;
    public final android.widget.TextView tvVideo;

    private ActivityWechatStepNumberBinding(android.widget.LinearLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.ImageView p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, android.widget.RelativeLayout p10, com.kyleduo.switchbutton.SwitchButton p11, android.widget.TextView p12, android.widget.TextView p13, com.yunke.view.TitlebarUI p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.container = p4;
        this.editText = p5;
        this.image = p6;
        this.label = p7;
        this.llAdd = p8;
        this.llAddCount = p9;
        this.settingLabel = p10;
        this.switch1 = p11;
        this.textView2 = p12;
        this.textView9 = p13;
        this.titlebar = p14;
        this.tv = p15;
        this.tvVideo = p16;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding bind(android.view.View p20)
    {
        int v1_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v5_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131361917));
        if (v5_1 != null) {
            v1_0 = 2131361952;
            android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131361952));
            if (v6_1 != null) {
                v1_0 = 2131362947;
                android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362947));
                if (v8_1 != null) {
                    v1_0 = 2131363351;
                    android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363351));
                    if (v9_1 != null) {
                        v1_0 = 2131363864;
                        android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363864));
                        if (v10_1 != null) {
                            v1_0 = 2131363927;
                            android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363927));
                            if (v11_1 != null) {
                                v1_0 = 2131363928;
                                android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363928));
                                if (v12_1 != null) {
                                    v1_0 = 2131364540;
                                    android.widget.RelativeLayout v13_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364540));
                                    if (v13_1 != null) {
                                        v1_0 = 2131364738;
                                        com.kyleduo.switchbutton.SwitchButton v14_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364738));
                                        if (v14_1 != null) {
                                            v1_0 = 2131364828;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364828));
                                            if (v15_1 != null) {
                                                v1_0 = 2131364846;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364846));
                                                if (v16_1 != null) {
                                                    v1_0 = 2131364893;
                                                    com.yunke.view.TitlebarUI v17_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364893));
                                                    if (v17_1 != null) {
                                                        v1_0 = 2131364914;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364914));
                                                        if (v18_1 != null) {
                                                            v1_0 = 2131366117;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131366117));
                                                            if (v19_1 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding(((android.widget.LinearLayout) p20), v5_1, v6_1, ((android.widget.LinearLayout) p20), v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding v2_1 = p2.inflate(2131558702, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWechatStepNumberBinding.bind(v2_1);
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
