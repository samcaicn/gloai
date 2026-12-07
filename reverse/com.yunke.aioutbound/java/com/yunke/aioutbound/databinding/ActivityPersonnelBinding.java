package com.yunke.aioutbound.databinding;
public final class ActivityPersonnelBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View lineView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.aioutbound.databinding.ViewSearchBinding searchView;
    public final android.widget.TextView tvPersonnel;
    public final android.widget.TextView tvPersonnelDept;

    private ActivityPersonnelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.aioutbound.databinding.ViewSearchBinding p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.lineView = p2;
        this.recyclerView = p3;
        this.searchView = p4;
        this.tvPersonnel = p5;
        this.tvPersonnelDept = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonnelBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.lineView;
        android.view.View v3 = ww4.a(v0_0, p8);
        if (v3 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
            if (v4_1 != null) {
                v0_0 = jo3.searchView;
                com.yunke.aioutbound.databinding.ActivityPersonnelBinding v1_0 = ww4.a(v0_0, p8);
                if (v1_0 != null) {
                    com.yunke.aioutbound.databinding.ViewSearchBinding v5 = com.yunke.aioutbound.databinding.ViewSearchBinding.bind(v1_0);
                    v0_0 = jo3.tvPersonnel;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvPersonnelDept;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                        if (v7_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityPersonnelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v3, v4_1, v5, v6_1, v7_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonnelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityPersonnelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonnelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityPersonnelBinding v2_1 = p2.inflate(ap3.activity_personnel, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityPersonnelBinding.bind(v2_1);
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
