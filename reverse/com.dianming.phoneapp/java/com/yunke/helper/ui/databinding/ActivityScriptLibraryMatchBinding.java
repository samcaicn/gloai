package com.yunke.helper.ui.databinding;
public final class ActivityScriptLibraryMatchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivExpand;
    public final androidx.constraintlayout.widget.ConstraintLayout parent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout sl;
    public final com.yunke.view.PTRefresh srlRefresh;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityScriptLibraryMatchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, com.lihang.ShadowLayout p5, com.yunke.view.PTRefresh p6, com.hjq.bar.TitleBar p7)
    {
        this.rootView = p1;
        this.ivExpand = p2;
        this.parent = p3;
        this.rv = p4;
        this.sl = p5;
        this.srlRefresh = p6;
        this.titleBar = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding bind(android.view.View p10)
    {
        int v0_0 = 2131363545;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363545));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364389));
            if (v6_1 != null) {
                v0_0 = 2131364560;
                com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364560));
                if (v7_1 != null) {
                    v0_0 = 2131364703;
                    com.yunke.view.PTRefresh v8_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364703));
                    if (v8_1 != null) {
                        v0_0 = 2131364887;
                        com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364887));
                        if (v9_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v6_1, v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding v2_1 = p2.inflate(2131558655, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding.bind(v2_1);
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
