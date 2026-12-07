package com.yunke.module_call.databinding;
public final class WindowLoadingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ProgressBar loadingPb;
    public final android.widget.TextView loadingTv;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;

    private WindowLoadingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ProgressBar p2, android.widget.TextView p3, androidx.constraintlayout.widget.ConstraintLayout p4)
    {
        this.rootView_ = p1;
        this.loadingPb = p2;
        this.loadingTv = p3;
        this.rootView = p4;
        return;
    }

    public static com.yunke.module_call.databinding.WindowLoadingBinding bind(android.view.View p3)
    {
        com.yunke.module_call.databinding.WindowLoadingBinding v0_0 = com.yunke.module_call.R$id.loading_pb;
        android.widget.ProgressBar v1_1 = ((android.widget.ProgressBar) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.loading_tv;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_call.databinding.WindowLoadingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1, ((androidx.constraintlayout.widget.ConstraintLayout) p3));
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowLoadingBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_loading, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowLoadingBinding.bind(v2_1);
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
