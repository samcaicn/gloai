package com.yunke.aioutbound.databinding;
public final class ItemSpecialPermissionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAction;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvPermissionDesc;
    public final android.widget.TextView tvPermissionName;
    public final android.widget.TextView tvStatus;

    private ItemSpecialPermissionBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnAction = p2;
        this.tvPermissionDesc = p3;
        this.tvPermissionName = p4;
        this.tvStatus = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.btnAction;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvPermissionDesc;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvPermissionName;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvStatus;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding v2_1 = p2.inflate(ap3.item_special_permission, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSpecialPermissionBinding.bind(v2_1);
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
