package com.yunke.helper.ui.databinding;
public final class ActivityTaskTreeHierarchicalBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btnConfirm;
    public final android.widget.LinearLayout llEmpty;
    public final android.widget.LinearLayout llLoading;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final com.lihang.ShadowLayout slSearch;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvSearch;

    private ActivityTaskTreeHierarchicalBinding(android.widget.LinearLayout p1, com.lihang.ShadowLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, androidx.recyclerview.widget.RecyclerView p5, com.lihang.ShadowLayout p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btnConfirm = p2;
        this.llEmpty = p3;
        this.llLoading = p4;
        this.recyclerView = p5;
        this.slSearch = p6;
        this.titleBar = p7;
        this.tvSearch = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361979;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361979));
        if (v4_1 != null) {
            v0_0 = 2131363962;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363962));
            if (v5_0 != null) {
                v0_0 = 2131363989;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363989));
                if (v6_1 != null) {
                    v0_0 = 2131364323;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364323));
                    if (v7_1 != null) {
                        v0_0 = 2131364640;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364640));
                        if (v8_1 != null) {
                            v0_0 = 2131364887;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364887));
                            if (v9_1 != null) {
                                v0_0 = 2131365836;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365836));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding v2_1 = p2.inflate(2131558678, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding.bind(v2_1);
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
