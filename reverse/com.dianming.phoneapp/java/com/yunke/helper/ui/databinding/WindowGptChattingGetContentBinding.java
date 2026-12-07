package com.yunke.helper.ui.databinding;
public final class WindowGptChattingGetContentBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btn;
    public final com.lihang.ShadowLayout btnClose;
    public final androidx.constraintlayout.widget.Group chattingGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clChatting;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.Group groupSmall;
    public final android.widget.ImageView image;
    public final android.widget.ImageView ivSmall;
    public final com.google.android.material.progressindicator.LinearProgressIndicator linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvProgress;
    public final android.widget.TextView tvTitle;

    private WindowGptChattingGetContentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, com.lihang.ShadowLayout p3, androidx.constraintlayout.widget.Group p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.Group p7, android.widget.ImageView p8, android.widget.ImageView p9, com.google.android.material.progressindicator.LinearProgressIndicator p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.btn = p2;
        this.btnClose = p3;
        this.chattingGroup = p4;
        this.clChatting = p5;
        this.clClose = p6;
        this.groupSmall = p7;
        this.image = p8;
        this.ivSmall = p9;
        this.linearProgress = p10;
        this.tvMessage = p11;
        this.tvProgress = p12;
        this.tvTitle = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding bind(android.view.View p17)
    {
        int v1_0 = 2131361952;
        com.lihang.ShadowLayout v5_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131361952));
        if (v5_1 != null) {
            v1_0 = 2131361977;
            com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131361977));
            if (v6_1 != null) {
                v1_0 = 2131362072;
                androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362072));
                if (v7_1 != null) {
                    v1_0 = 2131362285;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362285));
                    if (v8_1 != null) {
                        v1_0 = 2131362294;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362294));
                        if (v9_1 != null) {
                            v1_0 = 2131363301;
                            androidx.constraintlayout.widget.Group v10_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363301));
                            if (v10_1 != null) {
                                v1_0 = 2131363351;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363351));
                                if (v11_1 != null) {
                                    v1_0 = 2131363759;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363759));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363920;
                                        com.google.android.material.progressindicator.LinearProgressIndicator v13_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363920));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365517;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365517));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365721;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365721));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366050;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366050));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding v2_1 = p2.inflate(2131560536, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowGptChattingGetContentBinding.bind(v2_1);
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
