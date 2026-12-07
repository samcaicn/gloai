package com.yunke.enterprise.databinding;
public final class FlLoadingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clContainer;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private FlLoadingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ProgressBar p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clContainer = p2;
        this.progressBar = p3;
        this.tvContent = p4;
        return;
    }

    public static com.yunke.enterprise.databinding.FlLoadingBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.enterprise.R$id.progress_bar;
        android.widget.ProgressBar v2_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.enterprise.R$id.tv_content;
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.enterprise.databinding.FlLoadingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.enterprise.databinding.FlLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.FlLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.FlLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.FlLoadingBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.fl_loading, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.FlLoadingBinding.bind(v2_1);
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
