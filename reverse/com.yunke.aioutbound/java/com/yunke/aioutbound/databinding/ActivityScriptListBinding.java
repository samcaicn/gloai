package com.yunke.aioutbound.databinding;
public final class ActivityScriptListBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewNullBinding clNullLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTips;

    private ActivityScriptListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.aioutbound.databinding.ViewNullBinding p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clNullLayout = p2;
        this.recyclerView = p3;
        this.tvTips = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptListBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.clNullLayout;
        com.yunke.aioutbound.databinding.ActivityScriptListBinding v1_1 = ww4.a(v0_0, p4);
        if (v1_1 != null) {
            int v0_2 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_1);
            com.yunke.aioutbound.databinding.ActivityScriptListBinding v1_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p4));
            if (v2_1 != null) {
                v1_0 = jo3.tvTips;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v1_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityScriptListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v0_2, v2_1, v3_1);
                }
            }
            v0_0 = v1_0;
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityScriptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityScriptListBinding v2_1 = p2.inflate(ap3.activity_script_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityScriptListBinding.bind(v2_1);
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
