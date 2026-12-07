package com.yunke.home.databinding;
public final class ItemAudioCloudChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnDownload;
    public final androidx.appcompat.widget.AppCompatCheckBox cbGroupSelect;
    public final androidx.appcompat.widget.AppCompatCheckBox cbSelect;
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioCover;
    public final androidx.appcompat.widget.AppCompatImageView ivAudioPlay;
    public final androidx.appcompat.widget.AppCompatImageView ivDownload;
    public final androidx.appcompat.widget.AppCompatImageView ivGroupIcon;
    public final androidx.appcompat.widget.AppCompatImageView ivMore;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutPayload;
    private final android.widget.FrameLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvGroupName;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemAudioCloudChooseBinding(android.widget.FrameLayout p1, androidx.appcompat.widget.AppCompatButton p2, androidx.appcompat.widget.AppCompatCheckBox p3, androidx.appcompat.widget.AppCompatCheckBox p4, com.yunke.home.view.DownloadProgress p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatImageView p7, androidx.appcompat.widget.AppCompatImageView p8, androidx.appcompat.widget.AppCompatImageView p9, androidx.appcompat.widget.AppCompatImageView p10, androidx.constraintlayout.widget.ConstraintLayout p11, androidx.constraintlayout.widget.ConstraintLayout p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16)
    {
        this.rootView = p1;
        this.btnDownload = p2;
        this.cbGroupSelect = p3;
        this.cbSelect = p4;
        this.downloadProgress = p5;
        this.ivAudioCover = p6;
        this.ivAudioPlay = p7;
        this.ivDownload = p8;
        this.ivGroupIcon = p9;
        this.ivMore = p10;
        this.layoutGroup = p11;
        this.layoutPayload = p12;
        this.tvDuration = p13;
        this.tvGroupDesc = p14;
        this.tvGroupName = p15;
        this.tvName = p16;
        return;
    }

    public static com.yunke.home.databinding.ItemAudioCloudChooseBinding bind(android.view.View p20)
    {
        int v1_0 = com.yunke.home.R$id.btnDownload;
        androidx.appcompat.widget.AppCompatButton v5_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cbGroupSelect;
            androidx.appcompat.widget.AppCompatCheckBox v6_1 = ((androidx.appcompat.widget.AppCompatCheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cbSelect;
                androidx.appcompat.widget.AppCompatCheckBox v7_1 = ((androidx.appcompat.widget.AppCompatCheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.download_progress;
                    com.yunke.home.view.DownloadProgress v8_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivAudioCover;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivAudioPlay;
                            androidx.appcompat.widget.AppCompatImageView v10_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivDownload;
                                androidx.appcompat.widget.AppCompatImageView v11_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.ivGroupIcon;
                                    androidx.appcompat.widget.AppCompatImageView v12_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.ivMore;
                                        androidx.appcompat.widget.AppCompatImageView v13_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.layoutGroup;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.layoutPayload;
                                                androidx.constraintlayout.widget.ConstraintLayout v15_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvDuration;
                                                    androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvGroupDesc;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvGroupName;
                                                            androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvName;
                                                                androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.home.databinding.ItemAudioCloudChooseBinding(((android.widget.FrameLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemAudioCloudChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAudioCloudChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAudioCloudChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAudioCloudChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_audio_cloud_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAudioCloudChooseBinding.bind(v2_1);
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
