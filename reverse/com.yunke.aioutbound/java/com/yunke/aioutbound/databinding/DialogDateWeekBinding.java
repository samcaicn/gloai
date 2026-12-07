package com.yunke.aioutbound.databinding;
public final class DialogDateWeekBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private DialogDateWeekBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.recyclerView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogDateWeekBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.DialogDateWeekBinding v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.DialogDateWeekBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogDateWeekBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogDateWeekBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogDateWeekBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogDateWeekBinding v2_1 = p2.inflate(ap3.dialog_date_week, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogDateWeekBinding.bind(v2_1);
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
