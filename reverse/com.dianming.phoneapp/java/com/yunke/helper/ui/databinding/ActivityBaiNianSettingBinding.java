package com.yunke.helper.ui.databinding;
public final class ActivityBaiNianSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    private final android.widget.LinearLayout rootView;
    public final android.widget.Switch switch1;
    public final android.widget.TextView textView5;
    public final android.widget.TextView textView6;
    public final android.widget.TextView textView9;
    public final com.yunke.view.TitlebarUI titlebar;
    public final androidx.viewpager.widget.ViewPager vp;

    private ActivityBaiNianSettingBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.Switch p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, com.yunke.view.TitlebarUI p8, androidx.viewpager.widget.ViewPager p9)
    {
        this.rootView = p1;
        this.btn = p2;
        this.container = p3;
        this.switch1 = p4;
        this.textView5 = p5;
        this.textView6 = p6;
        this.textView9 = p7;
        this.titlebar = p8;
        this.vp = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding bind(android.view.View p12)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131364738;
            android.widget.Switch v6_1 = ((android.widget.Switch) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364738));
            if (v6_1 != null) {
                v0_0 = 2131364840;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364840));
                if (v7_1 != null) {
                    v0_0 = 2131364842;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364842));
                    if (v8_1 != null) {
                        v0_0 = 2131364846;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364846));
                        if (v9_1 != null) {
                            v0_0 = 2131364893;
                            com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364893));
                            if (v10_1 != null) {
                                v0_0 = 2131366362;
                                androidx.viewpager.widget.ViewPager v11_1 = ((androidx.viewpager.widget.ViewPager) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366362));
                                if (v11_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding(((android.widget.LinearLayout) p12), v4_1, ((android.widget.LinearLayout) p12), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding v2_1 = p2.inflate(2131558517, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityBaiNianSettingBinding.bind(v2_1);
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
