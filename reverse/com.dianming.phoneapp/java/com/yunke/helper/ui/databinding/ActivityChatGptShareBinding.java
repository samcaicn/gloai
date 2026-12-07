package com.yunke.helper.ui.databinding;
public final class ActivityChatGptShareBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clSns;
    public final android.widget.ImageView ivFriend;
    public final android.widget.ImageView ivSns;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.view.View viewLine;

    private ActivityChatGptShareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clFriend = p3;
        this.clSns = p4;
        this.ivFriend = p5;
        this.ivSns = p6;
        this.tvCancel = p7;
        this.viewLine = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityChatGptShareBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362270));
        if (v4_1 != null) {
            v0_0 = 2131362394;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362394));
            if (v5_0 != null) {
                v0_0 = 2131362633;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362633));
                if (v6_1 != null) {
                    v0_0 = 2131363556;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363556));
                    if (v7_1 != null) {
                        v0_0 = 2131363760;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363760));
                        if (v8_1 != null) {
                            v0_0 = 2131365114;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365114));
                            if (v9_1 != null) {
                                v0_0 = 2131366316;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366316);
                                if (v10 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityChatGptShareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityChatGptShareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityChatGptShareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityChatGptShareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityChatGptShareBinding v2_1 = p2.inflate(2131558527, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityChatGptShareBinding.bind(v2_1);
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
