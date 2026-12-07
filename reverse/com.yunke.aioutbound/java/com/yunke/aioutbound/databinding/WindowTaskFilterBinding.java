package com.yunke.aioutbound.databinding;
public final class WindowTaskFilterBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View bgView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowTaskFilterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.rootView = p1;
        this.bgView = p2;
        this.recyclerView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskFilterBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.WindowTaskFilterBinding v0_0 = jo3.bgView;
        android.view.View v1 = ww4.a(v0_0, p3);
        if (v1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.WindowTaskFilterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowTaskFilterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowTaskFilterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowTaskFilterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowTaskFilterBinding v2_1 = p2.inflate(ap3.window_task_filter, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowTaskFilterBinding.bind(v2_1);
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
