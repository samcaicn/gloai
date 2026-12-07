package com.yunke.helper.ui.databinding;
public final class ActivityRestoreFriendsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox check;
    public final android.widget.TextView chooseText;
    public final android.widget.LinearLayout llAdd;
    public final android.widget.LinearLayout llDelete;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView sendMessage;
    public final com.yunke.view.TitlebarUI titlebar;

    private ActivityRestoreFriendsBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, android.widget.TextView p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.TextView p7, com.yunke.view.TitlebarUI p8)
    {
        this.rootView = p1;
        this.check = p2;
        this.chooseText = p3;
        this.llAdd = p4;
        this.llDelete = p5;
        this.rv = p6;
        this.sendMessage = p7;
        this.titlebar = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362073;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362073));
        if (v4_1 != null) {
            v0_0 = 2131362173;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362173));
            if (v5_0 != null) {
                v0_0 = 2131363927;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363927));
                if (v6_1 != null) {
                    v0_0 = 2131363958;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363958));
                    if (v7_1 != null) {
                        v0_0 = 2131364389;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364389));
                        if (v8_1 != null) {
                            v0_0 = 2131364536;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364536));
                            if (v9_1 != null) {
                                v0_0 = 2131364893;
                                com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding v2_1 = p2.inflate(2131558650, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRestoreFriendsBinding.bind(v2_1);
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
