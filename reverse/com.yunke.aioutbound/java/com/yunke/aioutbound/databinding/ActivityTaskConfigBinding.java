package com.yunke.aioutbound.databinding;
public final class ActivityTaskConfigBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityTaskConfigBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskConfigBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ActivityTaskConfigBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskConfigBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityTaskConfigBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskConfigBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityTaskConfigBinding v2_1 = p2.inflate(ap3.activity_task_config, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityTaskConfigBinding.bind(v2_1);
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
