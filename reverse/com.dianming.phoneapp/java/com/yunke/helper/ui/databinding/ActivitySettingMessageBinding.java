package com.yunke.helper.ui.databinding;
public final class ActivitySettingMessageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etVerify;
    public final android.widget.LinearLayout ll;
    public final android.widget.RadioButton radioButton1;
    public final android.widget.RadioButton radioButton2;
    public final android.widget.RadioButton radioButton3;
    public final android.widget.RadioGroup radioGroup;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView1;
    public final android.widget.TextView textView2;
    public final android.widget.TextView textView3;
    public final android.widget.TextView textView4;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvSave;

    private ActivitySettingMessageBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.LinearLayout p3, android.widget.RadioButton p4, android.widget.RadioButton p5, android.widget.RadioButton p6, android.widget.RadioGroup p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, com.yunke.view.TitlebarUI p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.etVerify = p2;
        this.ll = p3;
        this.radioButton1 = p4;
        this.radioButton2 = p5;
        this.radioButton3 = p6;
        this.radioGroup = p7;
        this.textView1 = p8;
        this.textView2 = p9;
        this.textView3 = p10;
        this.textView4 = p11;
        this.titlebar = p12;
        this.tvSave = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivitySettingMessageBinding bind(android.view.View p17)
    {
        int v1_0 = 2131363120;
        android.widget.EditText v5_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363120));
        if (v5_1 != null) {
            v1_0 = 2131363925;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363925));
            if (v6_1 != null) {
                v1_0 = 2131364292;
                android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364292));
                if (v7_1 != null) {
                    v1_0 = 2131364293;
                    android.widget.RadioButton v8_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364293));
                    if (v8_1 != null) {
                        v1_0 = 2131364294;
                        android.widget.RadioButton v9_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364294));
                        if (v9_1 != null) {
                            v1_0 = 2131364296;
                            android.widget.RadioGroup v10_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364296));
                            if (v10_1 != null) {
                                v1_0 = 2131364823;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364823));
                                if (v11_1 != null) {
                                    v1_0 = 2131364828;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364828));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364835;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364835));
                                        if (v13_1 != null) {
                                            v1_0 = 2131364839;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364839));
                                            if (v14_1 != null) {
                                                v1_0 = 2131364893;
                                                com.yunke.view.TitlebarUI v15_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364893));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365816;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365816));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivitySettingMessageBinding(((android.widget.LinearLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.ActivitySettingMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivitySettingMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivitySettingMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivitySettingMessageBinding v2_1 = p2.inflate(2131558662, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivitySettingMessageBinding.bind(v2_1);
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
