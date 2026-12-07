package com.yunke.aioutbound.databinding;
public final class ViewCreateTaskBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etPhone;
    public final androidx.constraintlayout.widget.ConstraintLayout inputLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final androidx.constraintlayout.widget.ConstraintLayout tvLayout;
    public final android.widget.TextView tvMust;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhoneCount;
    public final android.widget.TextView tvTitle;

    private ViewCreateTaskBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView_ = p1;
        this.etPhone = p2;
        this.inputLayout = p3;
        this.rootView = p4;
        this.tvLayout = p5;
        this.tvMust = p6;
        this.tvName = p7;
        this.tvPhoneCount = p8;
        this.tvTitle = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.etPhone;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.inputLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.tvLayout;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
                if (v7_1 != null) {
                    v0_0 = jo3.tvMust;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvName;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvPhoneCount;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvTitle;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v11_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ViewCreateTaskBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p12), v7_1, v8_1, v9_1, v10_1, v11_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewCreateTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewCreateTaskBinding v2_1 = p2.inflate(ap3.view_create_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewCreateTaskBinding.bind(v2_1);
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
