package com.yunke.aioutbound.databinding;
public final class ActivityChooseIdentityBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    public final android.widget.ImageButton ibBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.appcompat.widget.AppCompatTextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private ActivityChooseIdentityBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, androidx.recyclerview.widget.RecyclerView p4, androidx.appcompat.widget.AppCompatTextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clAll = p2;
        this.ibBack = p3;
        this.rv = p4;
        this.tvConfirm = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding bind(android.view.View p7)
    {
        com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding v0_0 = jo3.ibBack;
        android.widget.ImageButton v3_1 = ((android.widget.ImageButton) ww4.a(v0_0, p7));
        if (v3_1 != null) {
            v0_0 = jo3.rv;
            androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p7));
            if (v4_1 != null) {
                v0_0 = jo3.tv_confirm;
                androidx.appcompat.widget.AppCompatTextView v5_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p7));
                if (v5_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                    if (v6_1 != null) {
                        return new com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), ((androidx.constraintlayout.widget.ConstraintLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding v2_1 = p2.inflate(ap3.activity_choose_identity, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding.bind(v2_1);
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
