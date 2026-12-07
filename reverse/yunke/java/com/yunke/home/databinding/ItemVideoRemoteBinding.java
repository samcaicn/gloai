package com.yunke.home.databinding;
public final class ItemVideoRemoteBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnDownload;
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final androidx.appcompat.widget.AppCompatImageView ivDownload;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoCover;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoPlay;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemVideoRemoteBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatButton p2, com.yunke.home.view.DownloadProgress p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8)
    {
        this.rootView = p1;
        this.btnDownload = p2;
        this.downloadProgress = p3;
        this.ivDownload = p4;
        this.ivVideoCover = p5;
        this.ivVideoPlay = p6;
        this.tvDuration = p7;
        this.tvName = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemVideoRemoteBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.btnDownload;
        androidx.appcompat.widget.AppCompatButton v4_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.download_progress;
            com.yunke.home.view.DownloadProgress v5_0 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivDownload;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivVideoCover;
                    androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.ivVideoPlay;
                        androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvDuration;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvName;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.ItemVideoRemoteBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemVideoRemoteBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemVideoRemoteBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemVideoRemoteBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemVideoRemoteBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_video_remote, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemVideoRemoteBinding.bind(v2_1);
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
