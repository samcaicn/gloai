package com.yunke.helper.ui.databinding;
public final class ItemHomeMaterialBottomBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout clCopy;
    public final android.widget.LinearLayout clDelete;
    public final android.widget.LinearLayout clDownload;
    public final android.widget.LinearLayout clShare;
    private final android.widget.LinearLayout rootView;

    private ItemHomeMaterialBottomBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5)
    {
        this.rootView = p1;
        this.clCopy = p2;
        this.clDelete = p3;
        this.clDownload = p4;
        this.clShare = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362329;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362329));
        if (v4_1 != null) {
            v0_0 = 2131362348;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362348));
            if (v5_0 != null) {
                v0_0 = 2131362356;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362356));
                if (v6_1 != null) {
                    v0_0 = 2131362620;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362620));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding v2_1 = p2.inflate(2131559608, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeMaterialBottomBinding.bind(v2_1);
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
