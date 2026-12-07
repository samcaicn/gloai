package com.yunke.aioutbound.databinding;
public final class ViewNullBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clNullRoot;
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvNullTips;

    private ViewNullBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btAdd = p2;
        this.clNullRoot = p3;
        this.ivIcon = p4;
        this.tvNullTips = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewNullBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.btAdd;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.ivIcon;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v6_1 != null) {
                v0_0 = jo3.tvNullTips;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v7_1 != null) {
                    return new com.yunke.aioutbound.databinding.ViewNullBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p8), v6_1, v7_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewNullBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewNullBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewNullBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewNullBinding v2_1 = p2.inflate(ap3.view_null, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewNullBinding.bind(v2_1);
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
