package com.yunke.aioutbound.databinding;
public final class ItemScriptListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibMore;
    public final androidx.recyclerview.widget.RecyclerView recordRecyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final androidx.recyclerview.widget.RecyclerView scriptRecyclerView;
    public final android.widget.TextView tvAiReply;
    public final android.widget.TextView tvScript;

    private ItemScriptListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, androidx.recyclerview.widget.RecyclerView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.ibMore = p2;
        this.recordRecyclerView = p3;
        this.rootView = p4;
        this.scriptRecyclerView = p5;
        this.tvAiReply = p6;
        this.tvScript = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemScriptListBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.ibMore;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.recordRecyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.scriptRecyclerView;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = jo3.tvAiReply;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvScript;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemScriptListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemScriptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemScriptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemScriptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemScriptListBinding v2_1 = p2.inflate(ap3.item_script_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemScriptListBinding.bind(v2_1);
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
