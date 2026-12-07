package com.yunke.aioutbound.databinding;
public final class ViewCreateTaskEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvMust;
    public final android.widget.TextView tvTitle;

    private ViewCreateTaskEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.etName = p2;
        this.tvCount = p3;
        this.tvMust = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.etName;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvCount;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvMust;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding v2_1 = p2.inflate(ap3.view_create_task_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding.bind(v2_1);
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
