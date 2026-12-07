package com.yunke.module_call.databinding;
public final class DialogEarphoneWearGuideBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout boxSteps;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvSteps;
    public final android.widget.TextView tvTitle;

    private DialogEarphoneWearGuideBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.boxSteps = p2;
        this.tvConfirm = p3;
        this.tvContent = p4;
        this.tvHint = p5;
        this.tvSteps = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.module_call.R$id.boxSteps;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvConfirm;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvContent;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvHint;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvSteps;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_earphone_wear_guide, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding.bind(v2_1);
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
