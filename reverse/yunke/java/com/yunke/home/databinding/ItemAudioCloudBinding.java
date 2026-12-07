package com.yunke.home.databinding;
public final class ItemAudioCloudBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnDownload;
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioCover;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioPlay;
    public final androidx.appcompat.widget.AppCompatImageView ivDownload;
    public final android.widget.ImageView ivGroup;
    public final android.widget.ImageView ivMore;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutPayload;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final android.widget.TextView tvGroupDesc;
    public final android.widget.TextView tvGroupName;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemAudioCloudBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatButton p2, com.yunke.home.view.DownloadProgress p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.appcompat.widget.AppCompatTextView p11, android.widget.TextView p12, android.widget.TextView p13, androidx.appcompat.widget.AppCompatTextView p14)
    {
        this.rootView = p1;
        this.btnDownload = p2;
        this.downloadProgress = p3;
        this.ivAudioCover = p4;
        this.ivAudioPlay = p5;
        this.ivDownload = p6;
        this.ivGroup = p7;
        this.ivMore = p8;
        this.layoutGroup = p9;
        this.layoutPayload = p10;
        this.tvDuration = p11;
        this.tvGroupDesc = p12;
        this.tvGroupName = p13;
        this.tvName = p14;
        return;
    }

    public static com.yunke.home.databinding.ItemAudioCloudBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.btnDownload;
        androidx.appcompat.widget.AppCompatButton v5_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.download_progress;
            com.yunke.home.view.DownloadProgress v6_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.ivAudioCover;
                androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.ivAudioPlay;
                    androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivDownload;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivGroup;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivMore;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.layoutGroup;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.layoutPayload;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvDuration;
                                            androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvGroupDesc;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvGroupName;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvName;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.ItemAudioCloudBinding(((android.widget.FrameLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemAudioCloudBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAudioCloudBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAudioCloudBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAudioCloudBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_audio_cloud, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAudioCloudBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
