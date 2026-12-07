package com.yunke.helper.ui.databinding;
public final class ActivityRestoreFriendsSettingMessageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etVerify;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView;
    public final android.widget.TextView textView2;
    public final android.widget.TextView textView3;
    public final android.widget.TextView textView4;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvSave;

    private ActivityRestoreFriendsSettingMessageBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.etVerify = p2;
        this.textView = p3;
        this.textView2 = p4;
        this.textView3 = p5;
        this.textView4 = p6;
        this.titlebar = p7;
        this.tvSave = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363120;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363120));
        if (v4_1 != null) {
            v0_0 = 2131364822;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364822));
            if (v5_0 != null) {
                v0_0 = 2131364828;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364828));
                if (v6_1 != null) {
                    v0_0 = 2131364835;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364835));
                    if (v7_1 != null) {
                        v0_0 = 2131364839;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364839));
                        if (v8_1 != null) {
                            v0_0 = 2131364893;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                            if (v9_1 != null) {
                                v0_0 = 2131365816;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365816));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding v2_1 = p2.inflate(2131558651, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRestoreFriendsSettingMessageBinding.bind(v2_1);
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
