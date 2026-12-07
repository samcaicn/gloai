package com.yunke.aioutbound.databinding;
public final class ItemKnowledgeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibClose;
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvSize;
    public final android.widget.TextView tvTag;

    private ItemKnowledgeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ibClose = p2;
        this.ivIcon = p3;
        this.tvName = p4;
        this.tvSize = p5;
        this.tvTag = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemKnowledgeBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ibClose;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.ivIcon;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvName;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvSize;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTag;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemKnowledgeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemKnowledgeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemKnowledgeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemKnowledgeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemKnowledgeBinding v2_1 = p2.inflate(ap3.item_knowledge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemKnowledgeBinding.bind(v2_1);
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
