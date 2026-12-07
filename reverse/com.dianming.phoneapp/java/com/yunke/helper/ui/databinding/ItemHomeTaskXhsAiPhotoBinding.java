package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskXhsAiPhotoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAiDetails;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final com.yunke.view.YunkeNumberTextView currentCount;
    public final android.widget.ImageView ivAiText;
    public final com.google.android.material.progressindicator.LinearProgressIndicator linearProgress;
    public final com.yunke.view.YunkeNumberTextView maxCount;
    private final com.lihang.ShadowLayout rootView;
    public final com.lihang.ShadowLayout slAiXhs;
    public final com.lihang.ShadowLayout slProgress;
    public final android.widget.TextView tvAiXhsContent;
    public final android.widget.TextView tvAiXhsMessage;
    public final android.widget.TextView tvProgressText;
    public final android.widget.TextView tvXhsAiTitle;

    private ItemHomeTaskXhsAiPhotoBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.view.YunkeNumberTextView p4, android.widget.ImageView p5, com.google.android.material.progressindicator.LinearProgressIndicator p6, com.yunke.view.YunkeNumberTextView p7, com.lihang.ShadowLayout p8, com.lihang.ShadowLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clAiDetails = p2;
        this.clTitle = p3;
        this.currentCount = p4;
        this.ivAiText = p5;
        this.linearProgress = p6;
        this.maxCount = p7;
        this.slAiXhs = p8;
        this.slProgress = p9;
        this.tvAiXhsContent = p10;
        this.tvAiXhsMessage = p11;
        this.tvProgressText = p12;
        this.tvXhsAiTitle = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362230;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362230));
        if (v5_1 != null) {
            v1_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362703));
            if (v6_1 != null) {
                v1_0 = 2131362870;
                com.yunke.view.YunkeNumberTextView v7_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362870));
                if (v7_1 != null) {
                    v1_0 = 2131363437;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363437));
                    if (v8_1 != null) {
                        v1_0 = 2131363920;
                        com.google.android.material.progressindicator.LinearProgressIndicator v9_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363920));
                        if (v9_1 != null) {
                            v1_0 = 2131364091;
                            com.yunke.view.YunkeNumberTextView v10_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364091));
                            if (v10_1 != null) {
                                v1_0 = 2131364574;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364574));
                                if (v11_1 != null) {
                                    v1_0 = 2131364632;
                                    com.lihang.ShadowLayout v12_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364632));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365032;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365032));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365033;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365033));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365722;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365722));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366207;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366207));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding(((com.lihang.ShadowLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding v2_1 = p2.inflate(2131559624, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskXhsAiPhotoBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.lihang.ShadowLayout getRoot()
    {
        return this.rootView;
    }
}
