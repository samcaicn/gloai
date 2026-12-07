package com.yunke.helper.ui.databinding;
public final class ActivityAccurateGuestBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView addFriend;
    public final android.widget.TextView clear;
    public final android.widget.CheckBox image;
    public final android.widget.TextView inBatch;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAll;

    private ActivityAccurateGuestBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.CheckBox p4, android.widget.TextView p5, androidx.recyclerview.widget.RecyclerView p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.addFriend = p2;
        this.clear = p3;
        this.image = p4;
        this.inBatch = p5;
        this.rv = p6;
        this.titlebar = p7;
        this.tvAll = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361888;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361888));
        if (v4_1 != null) {
            v0_0 = 2131362797;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362797));
            if (v5_0 != null) {
                v0_0 = 2131363351;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363351));
                if (v6_1 != null) {
                    v0_0 = 2131363374;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363374));
                    if (v7_1 != null) {
                        v0_0 = 2131364389;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364389));
                        if (v8_1 != null) {
                            v0_0 = 2131364893;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                            if (v9_1 != null) {
                                v0_0 = 2131365037;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365037));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding v2_1 = p2.inflate(2131558446, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAccurateGuestBinding.bind(v2_1);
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
