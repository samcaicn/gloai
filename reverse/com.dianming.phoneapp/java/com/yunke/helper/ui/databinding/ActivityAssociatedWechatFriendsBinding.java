package com.yunke.helper.ui.databinding;
public final class ActivityAssociatedWechatFriendsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.Button btnStart;
    public final androidx.constraintlayout.widget.ConstraintLayout clFriends;
    public final androidx.constraintlayout.widget.ConstraintLayout clNoting;
    public final android.widget.ImageView ivBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srlRefresh;
    public final com.yunke.view.TitlebarUI titleBar;

    private ActivityAssociatedWechatFriendsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, androidx.recyclerview.widget.RecyclerView p7, com.yunke.view.PTRefresh p8, com.yunke.view.TitlebarUI p9)
    {
        this.rootView = p1;
        this.btn = p2;
        this.btnStart = p3;
        this.clFriends = p4;
        this.clNoting = p5;
        this.ivBg = p6;
        this.rv = p7;
        this.srlRefresh = p8;
        this.titleBar = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding bind(android.view.View p12)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362010;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362010));
            if (v5_0 != null) {
                v0_0 = 2131362396;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362396));
                if (v6_1 != null) {
                    v0_0 = 2131362523;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362523));
                    if (v7_1 != null) {
                        v0_0 = 2131363459;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363459));
                        if (v8_1 != null) {
                            v0_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364389));
                            if (v9_1 != null) {
                                v0_0 = 2131364703;
                                com.yunke.view.PTRefresh v10_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364703));
                                if (v10_1 != null) {
                                    v0_0 = 2131364887;
                                    com.yunke.view.TitlebarUI v11_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364887));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding v2_1 = p2.inflate(2131558505, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding.bind(v2_1);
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
