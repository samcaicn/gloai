package com.yunke.helper.ui.databinding;
public final class ActivitySetLableRemarkSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    public final android.widget.EditText etLable;
    public final android.widget.EditText etRemark;
    public final android.widget.ImageView image;
    public final android.widget.LinearLayout llLabel;
    private final android.widget.LinearLayout rootView;
    public final android.widget.RelativeLayout settingLabel;
    public final android.widget.TextView textView28;
    public final android.widget.TextView textView31;
    public final android.widget.TextView textView32;
    public final android.widget.TextView textView33;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.LinearLayout tvFriendAll;
    public final android.widget.LinearLayout tvFriendLabel;
    public final android.widget.LinearLayout tvNoFriendLabel;

    private ActivitySetLableRemarkSettingBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.ImageView p6, android.widget.LinearLayout p7, android.widget.RelativeLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, com.yunke.view.TitlebarUI p13, android.widget.LinearLayout p14, android.widget.LinearLayout p15, android.widget.LinearLayout p16)
    {
        this.rootView = p1;
        this.btn = p2;
        this.container = p3;
        this.etLable = p4;
        this.etRemark = p5;
        this.image = p6;
        this.llLabel = p7;
        this.settingLabel = p8;
        this.textView28 = p9;
        this.textView31 = p10;
        this.textView32 = p11;
        this.textView33 = p12;
        this.titlebar = p13;
        this.tvFriendAll = p14;
        this.tvFriendLabel = p15;
        this.tvNoFriendLabel = p16;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding bind(android.view.View p20)
    {
        int v1_0 = 2131361952;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131361952));
        if (v5_1 != null) {
            v1_0 = 2131363077;
            android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363077));
            if (v7_1 != null) {
                v1_0 = 2131363102;
                android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363102));
                if (v8_1 != null) {
                    v1_0 = 2131363351;
                    android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363351));
                    if (v9_1 != null) {
                        v1_0 = 2131363981;
                        android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363981));
                        if (v10_1 != null) {
                            v1_0 = 2131364540;
                            android.widget.RelativeLayout v11_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364540));
                            if (v11_1 != null) {
                                v1_0 = 2131364833;
                                android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364833));
                                if (v12_1 != null) {
                                    v1_0 = 2131364836;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364836));
                                    if (v13_1 != null) {
                                        v1_0 = 2131364837;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364837));
                                        if (v14_1 != null) {
                                            v1_0 = 2131364838;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364838));
                                            if (v15_1 != null) {
                                                v1_0 = 2131364893;
                                                com.yunke.view.TitlebarUI v16_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364893));
                                                if (v16_1 != null) {
                                                    v1_0 = 2131365354;
                                                    android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365354));
                                                    if (v17_1 != null) {
                                                        v1_0 = 2131365356;
                                                        android.widget.LinearLayout v18_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365356));
                                                        if (v18_1 != null) {
                                                            v1_0 = 2131365613;
                                                            android.widget.LinearLayout v19_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365613));
                                                            if (v19_1 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding(((android.widget.LinearLayout) p20), v5_1, ((android.widget.LinearLayout) p20), v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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

    public static com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding v2_1 = p2.inflate(2131558661, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivitySetLableRemarkSettingBinding.bind(v2_1);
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
