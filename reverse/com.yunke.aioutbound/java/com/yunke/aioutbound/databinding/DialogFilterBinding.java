package com.yunke.aioutbound.databinding;
public final class DialogFilterBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvRemark;

    private DialogFilterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.ibClose = p3;
        this.recyclerView = p4;
        this.tvRemark = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogFilterBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.ibClose;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvRemark;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.DialogFilterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogFilterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogFilterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogFilterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogFilterBinding v2_1 = p2.inflate(ap3.dialog_filter, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogFilterBinding.bind(v2_1);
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
