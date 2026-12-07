package com.yunke.aioutbound.databinding;
public final class ActivityRecordListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btAdd;
    public final android.widget.FrameLayout flRecordLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvTips;

    private ActivityRecordListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.FrameLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btAdd = p2;
        this.flRecordLayout = p3;
        this.recyclerView = p4;
        this.tvRecord = p5;
        this.tvTips = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityRecordListBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.btAdd;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.flRecordLayout;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvRecord;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTips;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityRecordListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityRecordListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityRecordListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityRecordListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityRecordListBinding v2_1 = p2.inflate(ap3.activity_record_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityRecordListBinding.bind(v2_1);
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
