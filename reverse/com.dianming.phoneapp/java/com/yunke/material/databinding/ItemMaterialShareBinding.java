package com.yunke.material.databinding;
public final class ItemMaterialShareBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout btnCopy;
    public final android.widget.LinearLayout btnDownload;
    public final android.widget.LinearLayout btnGroup;
    public final android.widget.LinearLayout btnShare;
    public final android.widget.TextView centerView;
    public final android.widget.TextView copyDownloadView;
    public final android.widget.TextView groupCopyView;
    public final android.widget.ImageView ivCopy;
    public final android.widget.ImageView ivDownload;
    public final android.widget.ImageView ivSend;
    public final android.widget.ImageView ivShare;
    public final androidx.constraintlayout.widget.ConstraintLayout llEditContainer;
    public final android.widget.LinearLayout rlShare;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView shareText;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvEdit;
    public final android.widget.TextView tvVerifyStatus;

    private ItemMaterialShareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, android.widget.ImageView p12, androidx.constraintlayout.widget.ConstraintLayout p13, android.widget.LinearLayout p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18)
    {
        this.rootView = p1;
        this.btnCopy = p2;
        this.btnDownload = p3;
        this.btnGroup = p4;
        this.btnShare = p5;
        this.centerView = p6;
        this.copyDownloadView = p7;
        this.groupCopyView = p8;
        this.ivCopy = p9;
        this.ivDownload = p10;
        this.ivSend = p11;
        this.ivShare = p12;
        this.llEditContainer = p13;
        this.rlShare = p14;
        this.shareText = p15;
        this.tvDelete = p16;
        this.tvEdit = p17;
        this.tvVerifyStatus = p18;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialShareBinding bind(android.view.View p22)
    {
        int v1_0 = com.yunke.material.R$id.btn_copy;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.material.R$id.btn_download;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.material.R$id.btn_group;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.material.R$id.btn_share;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.material.R$id.center_view;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.material.R$id.copy_download_view;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.material.R$id.group_copy_view;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.material.R$id.iv_copy;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.material.R$id.iv_download;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.material.R$id.iv_send;
                                            android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.material.R$id.iv_share;
                                                android.widget.ImageView v15_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.material.R$id.ll_edit_container;
                                                    androidx.constraintlayout.widget.ConstraintLayout v16_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.material.R$id.rl_share;
                                                        android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.material.R$id.share_text;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.material.R$id.tv_delete;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.material.R$id.tv_edit;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.material.R$id.tv_verify_status;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                        if (v21_1 != null) {
                                                                            return new com.yunke.material.databinding.ItemMaterialShareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p22), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p22.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialShareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialShareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialShareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialShareBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_share, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialShareBinding.bind(v2_1);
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
