package com.yunke.aioutbound.databinding;
public final class ItemModelListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout contentLayout;
    public final android.widget.ImageButton ibNext;
    public final android.widget.ImageView ivMore;
    public final androidx.constraintlayout.widget.ConstraintLayout moreLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvMore;
    public final android.widget.TextView tvMoreContent;
    public final android.widget.TextView tvTitle;

    private ItemModelListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.ImageButton p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.recyclerview.widget.RecyclerView p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ibNext = p3;
        this.ivMore = p4;
        this.moreLayout = p5;
        this.recyclerView = p6;
        this.rootView = p7;
        this.tvCount = p8;
        this.tvMore = p9;
        this.tvMoreContent = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemModelListBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.contentLayout;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.ibNext;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.ivMore;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.moreLayout;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCount;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvMore;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvMoreContent;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v12_1 != null) {
                                        v0_0 = jo3.tvTitle;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v13_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ItemModelListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemModelListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemModelListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemModelListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemModelListBinding v2_1 = p2.inflate(ap3.item_model_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemModelListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
