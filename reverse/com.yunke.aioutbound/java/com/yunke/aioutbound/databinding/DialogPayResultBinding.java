package com.yunke.aioutbound.databinding;
public final class DialogPayResultBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageView ivIcon;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private DialogPayResultBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ivIcon = p3;
        this.rootView = p4;
        this.tvConfirm = p5;
        this.tvContent = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogPayResultBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.ivIcon;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvConfirm;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = jo3.tvContent;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogPayResultBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogPayResultBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogPayResultBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogPayResultBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogPayResultBinding v2_1 = p2.inflate(ap3.dialog_pay_result, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogPayResultBinding.bind(v2_1);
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
