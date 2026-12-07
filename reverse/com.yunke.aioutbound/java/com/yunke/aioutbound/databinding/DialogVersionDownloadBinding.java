package com.yunke.aioutbound.databinding;
public final class DialogVersionDownloadBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout contentLayout;
    public final android.widget.ProgressBar progressBar;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvPercent;
    public final android.widget.TextView tvStatus;

    private DialogVersionDownloadBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, android.widget.ProgressBar p3, android.widget.FrameLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.progressBar = p3;
        this.rootView = p4;
        this.tvCancel = p5;
        this.tvPercent = p6;
        this.tvStatus = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogVersionDownloadBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.contentLayout;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.progressBar;
            android.widget.ProgressBar v5_0 = ((android.widget.ProgressBar) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = jo3.tvPercent;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvStatus;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogVersionDownloadBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, ((android.widget.FrameLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogVersionDownloadBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogVersionDownloadBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogVersionDownloadBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogVersionDownloadBinding v2_1 = p2.inflate(ap3.dialog_version_download, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogVersionDownloadBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
