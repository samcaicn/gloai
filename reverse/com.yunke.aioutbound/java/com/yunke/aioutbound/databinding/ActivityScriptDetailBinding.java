package com.yunke.aioutbound.databinding;
public final class ActivityScriptDetailBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewRecordListBinding recordLayout;
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView scriptRecyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout tagLayout;
    public final android.widget.TextView tvScript;

    private ActivityScriptDetailBinding(androidx.core.widget.NestedScrollView p1, com.yunke.aioutbound.databinding.ViewRecordListBinding p2, androidx.recyclerview.widget.RecyclerView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.recordLayout = p2;
        this.scriptRecyclerView = p3;
        this.tagLayout = p4;
        this.tvScript = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptDetailBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.recordLayout;
        android.view.View v1_1 = ww4.a(v0_0, p8);
        if (v1_1 != null) {
            com.yunke.aioutbound.databinding.ViewRecordListBinding v4 = com.yunke.aioutbound.databinding.ViewRecordListBinding.bind(v1_1);
            v0_0 = jo3.scriptRecyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tagLayout;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvScript;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ActivityScriptDetailBinding(((androidx.core.widget.NestedScrollView) p8), v4, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityScriptDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityScriptDetailBinding v2_1 = p2.inflate(ap3.activity_script_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityScriptDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
