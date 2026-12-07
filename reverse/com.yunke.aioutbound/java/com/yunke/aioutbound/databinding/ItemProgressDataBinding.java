package com.yunke.aioutbound.databinding;
public final class ItemProgressDataBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDetail;
    public final android.widget.TextView tvPercent;
    public final android.widget.TextView tvText;

    private ItemProgressDataBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ProgressBar p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.progressBar = p2;
        this.tvDetail = p3;
        this.tvPercent = p4;
        this.tvText = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemProgressDataBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.progressBar;
        android.widget.ProgressBar v4_1 = ((android.widget.ProgressBar) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvDetail;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvPercent;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvText;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemProgressDataBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemProgressDataBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemProgressDataBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemProgressDataBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemProgressDataBinding v2_1 = p2.inflate(ap3.item_progress_data, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemProgressDataBinding.bind(v2_1);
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
