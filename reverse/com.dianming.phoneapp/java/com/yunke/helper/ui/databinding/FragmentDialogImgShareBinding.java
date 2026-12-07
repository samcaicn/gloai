package com.yunke.helper.ui.databinding;
public final class FragmentDialogImgShareBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clOptions;
    public final androidx.constraintlayout.widget.ConstraintLayout clWechat;
    public final android.widget.ImageView ivFirend;
    public final android.widget.ImageView ivGroup;
    public final android.widget.ImageView ivWechat;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvFirend;
    public final android.widget.TextView tvGroup;
    public final android.widget.TextView tvWechat;
    public final android.view.View vLine;

    private FragmentDialogImgShareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13)
    {
        this.rootView = p1;
        this.clFriend = p2;
        this.clGroup = p3;
        this.clOptions = p4;
        this.clWechat = p5;
        this.ivFirend = p6;
        this.ivGroup = p7;
        this.ivWechat = p8;
        this.tvCancel = p9;
        this.tvFirend = p10;
        this.tvGroup = p11;
        this.tvWechat = p12;
        this.vLine = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362394;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362394));
        if (v5_1 != null) {
            v1_0 = 2131362401;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362401));
            if (v6_1 != null) {
                v1_0 = 2131362533;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362533));
                if (v7_1 != null) {
                    v1_0 = 2131362751;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362751));
                    if (v8_1 != null) {
                        v1_0 = 2131363552;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363552));
                        if (v9_1 != null) {
                            v1_0 = 2131363564;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363564));
                            if (v10_1 != null) {
                                v1_0 = 2131363831;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363831));
                                if (v11_1 != null) {
                                    v1_0 = 2131365114;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365114));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365335;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365335));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365376;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365376));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366143;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366143));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366258;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366258);
                                                    if (v16 != null) {
                                                        return new com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16);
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

    public static com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding v2_1 = p2.inflate(2131559178, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogImgShareBinding.bind(v2_1);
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
