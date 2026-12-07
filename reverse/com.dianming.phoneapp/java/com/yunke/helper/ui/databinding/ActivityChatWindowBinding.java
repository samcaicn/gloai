package com.yunke.helper.ui.databinding;
public final class ActivityChatWindowBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    private final android.widget.LinearLayout rootView;
    public final android.widget.LinearLayout text;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvVideo;

    private ActivityChatWindowBinding(android.widget.LinearLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.LinearLayout p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.text = p4;
        this.titlebar = p5;
        this.tvVideo = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityChatWindowBinding bind(android.view.View p9)
    {
        int v0_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v4_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131361917));
        if (v4_1 != null) {
            v0_0 = 2131361952;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131361952));
            if (v5_0 != null) {
                v0_0 = 2131364812;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364812));
                if (v6_1 != null) {
                    v0_0 = 2131364893;
                    com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364893));
                    if (v7_1 != null) {
                        v0_0 = 2131366117;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366117));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityChatWindowBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityChatWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityChatWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityChatWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityChatWindowBinding v2_1 = p2.inflate(2131558528, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityChatWindowBinding.bind(v2_1);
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
