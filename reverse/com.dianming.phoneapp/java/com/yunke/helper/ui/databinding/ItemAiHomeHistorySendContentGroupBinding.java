package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistorySendContentGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final android.widget.ImageView ivLeftLineBg;
    public final android.widget.ImageView ivSendContent;
    public final android.widget.ImageView ivVodeoType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slImgNumber;
    public final com.lihang.ShadowLayout slSendMsgContent;
    public final android.widget.TextView tvNumberImg;
    public final android.widget.TextView tvSendContentContent;
    public final android.widget.TextView tvSendContentLook;
    public final android.widget.TextView tvSendContentTitle;
    public final android.widget.TextView tvSendTitle;
    public final com.yunke.view.YunkeNumberTextView tvTimeLeftHour;

    private ItemAiHomeHistorySendContentGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, com.yunke.view.YunkeNumberTextView p13)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        this.ivLeftLineBg = p3;
        this.ivSendContent = p4;
        this.ivVodeoType = p5;
        this.slImgNumber = p6;
        this.slSendMsgContent = p7;
        this.tvNumberImg = p8;
        this.tvSendContentContent = p9;
        this.tvSendContentLook = p10;
        this.tvSendContentTitle = p11;
        this.tvSendTitle = p12;
        this.tvTimeLeftHour = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362718;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362718));
        if (v5_1 != null) {
            v1_0 = 2131363614;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363614));
            if (v6_1 != null) {
                v1_0 = 2131363744;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363744));
                if (v7_1 != null) {
                    v1_0 = 2131363826;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363826));
                    if (v8_1 != null) {
                        v1_0 = 2131364608;
                        com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364608));
                        if (v9_1 != null) {
                            v1_0 = 2131364641;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364641));
                            if (v10_1 != null) {
                                v1_0 = 2131365643;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365643));
                                if (v11_1 != null) {
                                    v1_0 = 2131365847;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365847));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365848;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365848));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365849;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365849));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365856;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365856));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366038;
                                                    com.yunke.view.YunkeNumberTextView v16_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366038));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding v2_1 = p2.inflate(2131559531, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySendContentGroupBinding.bind(v2_1);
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
