package com.yunke.home.databinding;
public final class LayoutDownloadProgressBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ProgressBar pbDownload;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvProgress;

    private LayoutDownloadProgressBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ProgressBar p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.pbDownload = p2;
        this.tvProgress = p3;
        return;
    }

    public static com.yunke.home.databinding.LayoutDownloadProgressBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.LayoutDownloadProgressBinding v0_0 = com.yunke.home.R$id.pb_download;
        String v1_2 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_progress;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.LayoutDownloadProgressBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutDownloadProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutDownloadProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutDownloadProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutDownloadProgressBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_download_progress, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutDownloadProgressBinding.bind(v2_1);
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
