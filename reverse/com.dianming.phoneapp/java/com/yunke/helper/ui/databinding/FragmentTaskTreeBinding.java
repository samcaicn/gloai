package com.yunke.helper.ui.databinding;
public final class FragmentTaskTreeBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slSearch;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvEdit;

    private FragmentTaskTreeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.lihang.ShadowLayout p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.rv = p2;
        this.slSearch = p3;
        this.titleBar = p4;
        this.tvEdit = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentTaskTreeBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364389;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364389));
        if (v4_1 != null) {
            v0_0 = 2131364640;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364640));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365296;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365296));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.FragmentTaskTreeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentTaskTreeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentTaskTreeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentTaskTreeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentTaskTreeBinding v2_1 = p2.inflate(2131559222, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentTaskTreeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
