package com.yunke.helper.ui.databinding;
public final class FragmentDialogPosterBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clShareFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clShareWechat;
    public final android.widget.ImageView ivShareFriend;
    public final android.widget.ImageView ivShareWechat;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvShareCancel;
    public final android.widget.TextView tvShareFriend;
    public final android.widget.TextView tvShareWechat;
    public final android.view.View vLineShareFriend;
    public final android.view.View vLineShareWechat;

    private FragmentDialogPosterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.view.View p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clShareFriend = p2;
        this.clShareWechat = p3;
        this.ivShareFriend = p4;
        this.ivShareWechat = p5;
        this.tvShareCancel = p6;
        this.tvShareFriend = p7;
        this.tvShareWechat = p8;
        this.vLineShareFriend = p9;
        this.vLineShareWechat = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362623;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362623));
        if (v4_1 != null) {
            v0_0 = 2131362627;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362627));
            if (v5_0 != null) {
                v0_0 = 2131363748;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363748));
                if (v6_1 != null) {
                    v0_0 = 2131363752;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363752));
                    if (v7_1 != null) {
                        v0_0 = 2131365893;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365893));
                        if (v8_1 != null) {
                            v0_0 = 2131365894;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365894));
                            if (v9_1 != null) {
                                v0_0 = 2131365898;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365898));
                                if (v10_1 != null) {
                                    v0_0 = 2131366268;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366268);
                                    if (v11 != null) {
                                        v0_0 = 2131366269;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366269);
                                        if (v12 != null) {
                                            return new com.yunke.helper.ui.databinding.FragmentDialogPosterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12);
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

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogPosterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogPosterBinding v2_1 = p2.inflate(2131559180, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogPosterBinding.bind(v2_1);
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
