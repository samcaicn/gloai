package com.yunke.aioutbound.databinding;
public final class DialogCheckListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageView ivBack;
    public final android.widget.ImageView ivIcon;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvTitle;

    private DialogCheckListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, androidx.recyclerview.widget.RecyclerView p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ivBack = p3;
        this.ivIcon = p4;
        this.recyclerView = p5;
        this.rootView = p6;
        this.tvRemark = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCheckListBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ivBack;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.ivIcon;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvRemark;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v10_1 != null) {
                                return new com.yunke.aioutbound.databinding.DialogCheckListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCheckListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCheckListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCheckListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCheckListBinding v2_1 = p2.inflate(ap3.dialog_check_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCheckListBinding.bind(v2_1);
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
