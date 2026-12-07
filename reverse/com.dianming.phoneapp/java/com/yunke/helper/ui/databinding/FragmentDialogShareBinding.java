package com.yunke.helper.ui.databinding;
public final class FragmentDialogShareBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clWechat;
    public final android.widget.ImageView ivFriend;
    public final android.widget.ImageView ivWechat;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvFriend;
    public final android.widget.TextView tvWechat;
    public final android.view.View vLineFirend;
    public final android.view.View vLineWechat;

    private FragmentDialogShareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.view.View p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clFriend = p2;
        this.clWechat = p3;
        this.ivFriend = p4;
        this.ivWechat = p5;
        this.tvDescribe = p6;
        this.tvFriend = p7;
        this.tvWechat = p8;
        this.vLineFirend = p9;
        this.vLineWechat = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogShareBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362394;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362394));
        if (v4_1 != null) {
            v0_0 = 2131362751;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362751));
            if (v5_0 != null) {
                v0_0 = 2131363556;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363556));
                if (v6_1 != null) {
                    v0_0 = 2131363831;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363831));
                    if (v7_1 != null) {
                        v0_0 = 2131365281;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365281));
                        if (v8_1 != null) {
                            v0_0 = 2131365353;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365353));
                            if (v9_1 != null) {
                                v0_0 = 2131366143;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366143));
                                if (v10_1 != null) {
                                    v0_0 = 2131366265;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366265);
                                    if (v11 != null) {
                                        v0_0 = 2131366270;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366270);
                                        if (v12 != null) {
                                            return new com.yunke.helper.ui.databinding.FragmentDialogShareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12);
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

    public static com.yunke.helper.ui.databinding.FragmentDialogShareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogShareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogShareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogShareBinding v2_1 = p2.inflate(2131559182, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogShareBinding.bind(v2_1);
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
