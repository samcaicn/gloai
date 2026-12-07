package com.yunke.module_auxiliary.databinding;
public final class ItemDragFloatHeaderBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.imageview.ShapeableImageView ivAiAssistRobot;
    public final android.widget.ImageView ivAiAssistSparkle;
    public final android.widget.LinearLayout llAiAssistGenerating;
    public final android.widget.LinearLayout llAiAssistGeneratingText;
    public final android.widget.LinearLayout llLastFollowContent;
    public final android.widget.LinearLayout llLastFollowTime;
    public final android.widget.LinearLayout llLeadNickname;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAiAssistGenerating;
    public final android.widget.TextView tvLastFollowContent;
    public final android.widget.TextView tvLastFollowTime;
    public final android.widget.TextView tvLeadNickname;

    private ItemDragFloatHeaderBinding(android.widget.LinearLayout p1, com.google.android.material.imageview.ShapeableImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.ivAiAssistRobot = p2;
        this.ivAiAssistSparkle = p3;
        this.llAiAssistGenerating = p4;
        this.llAiAssistGeneratingText = p5;
        this.llLastFollowContent = p6;
        this.llLastFollowTime = p7;
        this.llLeadNickname = p8;
        this.tvAiAssistGenerating = p9;
        this.tvLastFollowContent = p10;
        this.tvLastFollowTime = p11;
        this.tvLeadNickname = p12;
        return;
    }

    public static com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding bind(android.view.View p15)
    {
        com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding v0_0 = com.yunke.module_auxiliary.R$id.ivAiAssistRobot;
        com.google.android.material.imageview.ShapeableImageView v4_1 = ((com.google.android.material.imageview.ShapeableImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_auxiliary.R$id.ivAiAssistSparkle;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_auxiliary.R$id.llAiAssistGenerating;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_auxiliary.R$id.llAiAssistGeneratingText;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_auxiliary.R$id.llLastFollowContent;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_auxiliary.R$id.llLastFollowTime;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_auxiliary.R$id.llLeadNickname;
                                android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.module_auxiliary.R$id.tvAiAssistGenerating;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.module_auxiliary.R$id.tvLastFollowContent;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.module_auxiliary.R$id.tvLastFollowTime;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.module_auxiliary.R$id.tvLeadNickname;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding v0_3 = new com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding;
                                                    v0_3(((android.widget.LinearLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                    return v0_3;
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding v2_1 = p2.inflate(com.yunke.module_auxiliary.R$layout.item_drag_float_header, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
