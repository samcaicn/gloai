package com.yunke.helper.ui.databinding;
public final class ActivityInviteFriendBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clInvitationRecord;
    public final androidx.constraintlayout.widget.ConstraintLayout clInvitationTitle;
    public final android.widget.ImageView iv1;
    public final android.widget.ImageView ivBtn;
    public final android.widget.ImageView ivContentTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvInvitationCentre;
    public final android.widget.TextView tvInvitationLeft;
    public final android.widget.TextView tvRewardRight;

    private ActivityInviteFriendBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, androidx.recyclerview.widget.RecyclerView p7, com.yunke.view.TitlebarUI p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clInvitationRecord = p2;
        this.clInvitationTitle = p3;
        this.iv1 = p4;
        this.ivBtn = p5;
        this.ivContentTitle = p6;
        this.rv = p7;
        this.titleBar = p8;
        this.tvInvitationCentre = p9;
        this.tvInvitationLeft = p10;
        this.tvRewardRight = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityInviteFriendBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362429;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362429));
        if (v4_1 != null) {
            v0_0 = 2131362430;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362430));
            if (v5_0 != null) {
                v0_0 = 2131363414;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363414));
                if (v6_1 != null) {
                    v0_0 = 2131363467;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363467));
                    if (v7_1 != null) {
                        v0_0 = 2131363515;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363515));
                        if (v8_1 != null) {
                            v0_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364389));
                            if (v9_1 != null) {
                                v0_0 = 2131364882;
                                com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364882));
                                if (v10_1 != null) {
                                    v0_0 = 2131365424;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365424));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365425;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365425));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365800;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365800));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityInviteFriendBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.helper.ui.databinding.ActivityInviteFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityInviteFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityInviteFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityInviteFriendBinding v2_1 = p2.inflate(2131558582, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityInviteFriendBinding.bind(v2_1);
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
