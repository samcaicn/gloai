package com.yunke.aioutbound.databinding;
public final class ItemPromptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibDelete;
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvUse;

    private ItemPromptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ibDelete = p2;
        this.ivCheck = p3;
        this.tvContent = p4;
        this.tvName = p5;
        this.tvUse = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemPromptBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ibDelete;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.ivCheck;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvContent;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvUse;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemPromptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemPromptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemPromptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemPromptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemPromptBinding v2_1 = p2.inflate(ap3.item_prompt, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemPromptBinding.bind(v2_1);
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
