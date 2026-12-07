package com.yunke.helper.ui.databinding;
public final class ActivityAutomativFriendVerificationThreeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clNotVipAdd;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddCount;
    public final android.widget.TextView tvAddEndNumber;
    public final android.widget.TextView tvAddLeft;
    public final com.lihang.ShadowLayout tvBtn;
    public final android.widget.TextView tvStart;
    public final android.widget.TextView tvVipAdd;

    private ActivityAutomativFriendVerificationThreeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, com.lihang.ShadowLayout p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clNotVipAdd = p3;
        this.rv = p4;
        this.titleBar = p5;
        this.tvAddCount = p6;
        this.tvAddEndNumber = p7;
        this.tvAddLeft = p8;
        this.tvBtn = p9;
        this.tvStart = p10;
        this.tvVipAdd = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362203));
        if (v4_1 != null) {
            v0_0 = 2131362520;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362520));
            if (v5_0 != null) {
                v0_0 = 2131364389;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364389));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131364972;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364972));
                        if (v8_1 != null) {
                            v0_0 = 2131364974;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364974));
                            if (v9_1 != null) {
                                v0_0 = 2131364986;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364986));
                                if (v10_1 != null) {
                                    v0_0 = 2131365102;
                                    com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365102));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365927;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365927));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366122;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366122));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding v2_1 = p2.inflate(2131558514, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding.bind(v2_1);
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
