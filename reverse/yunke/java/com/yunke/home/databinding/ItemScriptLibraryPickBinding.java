package com.yunke.home.databinding;
public final class ItemScriptLibraryPickBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Barrier barrierEnd;
    public final android.widget.ImageView cbSelected;
    public final android.widget.ImageView ivMore;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUpdateTime;

    private ItemScriptLibraryPickBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Barrier p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.barrierEnd = p2;
        this.cbSelected = p3;
        this.ivMore = p4;
        this.tvContent = p5;
        this.tvTitle = p6;
        this.tvUpdateTime = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemScriptLibraryPickBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.barrier_end;
        androidx.constraintlayout.widget.Barrier v4_1 = ((androidx.constraintlayout.widget.Barrier) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cb_selected;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_more;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_content;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_title;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_update_time;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ItemScriptLibraryPickBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemScriptLibraryPickBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemScriptLibraryPickBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemScriptLibraryPickBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemScriptLibraryPickBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_script_library_pick, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemScriptLibraryPickBinding.bind(v2_1);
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
