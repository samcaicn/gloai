package com.yunke.helper.ui.databinding;
public final class ItemHomeArticleBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView civHeader;
    public final androidx.constraintlayout.widget.ConstraintLayout clContent;
    public final com.yunke.view.avatarView.DiscussionAvatarView davAvatar;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvName;

    private ItemHomeArticleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.view.avatarView.DiscussionAvatarView p4, com.yunke.helper.widget.RoundCornerImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.civHeader = p2;
        this.clContent = p3;
        this.davAvatar = p4;
        this.ivImage = p5;
        this.tvCount = p6;
        this.tvDesc = p7;
        this.tvName = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeArticleBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362181;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362181));
        if (v4_1 != null) {
            v0_0 = 2131362326;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362326));
            if (v5_0 != null) {
                v0_0 = 2131362882;
                com.yunke.view.avatarView.DiscussionAvatarView v6_1 = ((com.yunke.view.avatarView.DiscussionAvatarView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362882));
                if (v6_1 != null) {
                    v0_0 = 2131363584;
                    com.yunke.helper.widget.RoundCornerImageView v7_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363584));
                    if (v7_1 != null) {
                        v0_0 = 2131365225;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365225));
                        if (v8_1 != null) {
                            v0_0 = 2131365280;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365280));
                            if (v9_1 != null) {
                                v0_0 = 2131365595;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365595));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemHomeArticleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeArticleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeArticleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeArticleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeArticleBinding v2_1 = p2.inflate(2131559602, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeArticleBinding.bind(v2_1);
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
