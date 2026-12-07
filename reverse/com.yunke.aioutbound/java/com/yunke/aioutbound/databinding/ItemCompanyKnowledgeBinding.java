package com.yunke.aioutbound.databinding;
public final class ItemCompanyKnowledgeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvSize;

    private ItemCompanyKnowledgeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.tvName = p3;
        this.tvSize = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding v0_0 = jo3.ivIcon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tvName;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvSize;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding v2_1 = p2.inflate(ap3.item_company_knowledge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding.bind(v2_1);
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
