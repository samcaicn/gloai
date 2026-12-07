package com.yunke.helper.ui.databinding;
public final class ActivityCleanPublicAccountBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    public final android.widget.EditText etExclude;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvVideo;

    private ActivityCleanPublicAccountBinding(android.widget.LinearLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.LinearLayout p4, android.widget.EditText p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.container = p4;
        this.etExclude = p5;
        this.titlebar = p6;
        this.tvVideo = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding bind(android.view.View p10)
    {
        int v0_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v4_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361917));
        if (v4_1 != null) {
            v0_0 = 2131361952;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361952));
            if (v5_0 != null) {
                v0_0 = 2131363063;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363063));
                if (v7_1 != null) {
                    v0_0 = 2131364893;
                    com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364893));
                    if (v8_1 != null) {
                        v0_0 = 2131366117;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366117));
                        if (v9_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, ((android.widget.LinearLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding v2_1 = p2.inflate(2131558533, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityCleanPublicAccountBinding.bind(v2_1);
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
