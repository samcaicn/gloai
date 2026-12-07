package com.yunke.module_call.databinding;
public final class WindowRiskCheckBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAbort;
    public final android.widget.ProgressBar riskCheckPb;
    public final android.widget.TextView riskCheckTv;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;

    private WindowRiskCheckBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.ProgressBar p3, android.widget.TextView p4, androidx.constraintlayout.widget.ConstraintLayout p5)
    {
        this.rootView_ = p1;
        this.btnAbort = p2;
        this.riskCheckPb = p3;
        this.riskCheckTv = p4;
        this.rootView = p5;
        return;
    }

    public static com.yunke.module_call.databinding.WindowRiskCheckBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.module_call.R$id.btn_abort;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.risk_check_pb;
            android.widget.ProgressBar v5_0 = ((android.widget.ProgressBar) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.risk_check_tv;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    return new com.yunke.module_call.databinding.WindowRiskCheckBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p8));
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowRiskCheckBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowRiskCheckBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowRiskCheckBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowRiskCheckBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_risk_check, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowRiskCheckBinding.bind(v2_1);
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
