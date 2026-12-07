package com.yunke.aioutbound.databinding;
public final class ItemAiRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibMore;
    public final android.widget.ImageButton ibNext;
    public final android.widget.ImageView ivIcon;
    public final androidx.constraintlayout.widget.ConstraintLayout recordLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClose;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private ItemAiRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ibMore = p2;
        this.ibNext = p3;
        this.ivIcon = p4;
        this.recordLayout = p5;
        this.recyclerView = p6;
        this.tvClose = p7;
        this.tvContent = p8;
        this.tvTitle = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecordBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.ibMore;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ibNext;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.ivIcon;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p12));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvClose;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvContent;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvTitle;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v11_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ItemAiRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p12), v8_1, v9_1, v10_1, v11_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemAiRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemAiRecordBinding v2_1 = p2.inflate(ap3.item_ai_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemAiRecordBinding.bind(v2_1);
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
