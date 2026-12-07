package com.yunke.aioutbound.databinding;
public final class ActivityAiRecordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvImport;

    private ActivityAiRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.tvImport = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityAiRecordBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ActivityAiRecordBinding v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvImport;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ActivityAiRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityAiRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityAiRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityAiRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityAiRecordBinding v2_1 = p2.inflate(ap3.activity_ai_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityAiRecordBinding.bind(v2_1);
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
