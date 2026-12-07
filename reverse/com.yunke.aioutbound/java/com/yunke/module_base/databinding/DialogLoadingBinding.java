package com.yunke.module_base.databinding;
public final class DialogLoadingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ProgressBar loadingPb;
    public final android.widget.TextView loadingTv;
    public final android.widget.LinearLayout rootView;
    private final android.widget.LinearLayout rootView_;

    private DialogLoadingBinding(android.widget.LinearLayout p1, android.widget.ProgressBar p2, android.widget.TextView p3, android.widget.LinearLayout p4)
    {
        this.rootView_ = p1;
        this.loadingPb = p2;
        this.loadingTv = p3;
        this.rootView = p4;
        return;
    }

    public static com.yunke.module_base.databinding.DialogLoadingBinding bind(android.view.View p3)
    {
        com.yunke.module_base.databinding.DialogLoadingBinding v0_0 = com.yunke.module_base.R$id.loading_pb;
        android.widget.ProgressBar v1_1 = ((android.widget.ProgressBar) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_base.R$id.loading_tv;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_base.databinding.DialogLoadingBinding(((android.widget.LinearLayout) p3), v1_1, v2_1, ((android.widget.LinearLayout) p3));
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_base.databinding.DialogLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.DialogLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.DialogLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.DialogLoadingBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.dialog_loading, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.DialogLoadingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView_;
    }
}
