package com.yunke.home.databinding;
public final class ItemTtsDetailBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnDownload;
    public final androidx.appcompat.widget.AppCompatCheckBox cbSelect;
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioCover;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioPlay;
    public final androidx.appcompat.widget.AppCompatImageView ivDownload;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutPayload;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemTtsDetailBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatButton p2, androidx.appcompat.widget.AppCompatCheckBox p3, com.yunke.home.view.DownloadProgress p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.appcompat.widget.AppCompatTextView p9, androidx.appcompat.widget.AppCompatTextView p10)
    {
        this.rootView = p1;
        this.btnDownload = p2;
        this.cbSelect = p3;
        this.downloadProgress = p4;
        this.ivAudioCover = p5;
        this.ivAudioPlay = p6;
        this.ivDownload = p7;
        this.layoutPayload = p8;
        this.tvDuration = p9;
        this.tvName = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemTtsDetailBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.btnDownload;
        androidx.appcompat.widget.AppCompatButton v4_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cbSelect;
            androidx.appcompat.widget.AppCompatCheckBox v5_0 = ((androidx.appcompat.widget.AppCompatCheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.download_progress;
                com.yunke.home.view.DownloadProgress v6_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivAudioCover;
                    androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.ivAudioPlay;
                        androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.ivDownload;
                            androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.layoutPayload;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvDuration;
                                    androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvName;
                                        androidx.appcompat.widget.AppCompatTextView v12_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.ItemTtsDetailBinding(((android.widget.FrameLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemTtsDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemTtsDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemTtsDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemTtsDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_tts_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemTtsDetailBinding.bind(v2_1);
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
