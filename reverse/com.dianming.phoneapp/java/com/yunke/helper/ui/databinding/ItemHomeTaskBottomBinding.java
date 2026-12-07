package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskBottomBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.view.YunkeNumberTextView currentCount;
    public final com.yunke.view.avatarView.DiscussionAvatarView davAvatar;
    public final com.google.android.material.progressindicator.LinearProgressIndicator linearProgress;
    public final com.yunke.view.YunkeNumberTextView maxCount;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slProgress;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvProgressText;

    private ItemHomeTaskBottomBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.view.YunkeNumberTextView p2, com.yunke.view.avatarView.DiscussionAvatarView p3, com.google.android.material.progressindicator.LinearProgressIndicator p4, com.yunke.view.YunkeNumberTextView p5, com.lihang.ShadowLayout p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.currentCount = p2;
        this.davAvatar = p3;
        this.linearProgress = p4;
        this.maxCount = p5;
        this.slProgress = p6;
        this.tvCount = p7;
        this.tvProgressText = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362870;
        com.yunke.view.YunkeNumberTextView v4_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362870));
        if (v4_1 != null) {
            v0_0 = 2131362882;
            com.yunke.view.avatarView.DiscussionAvatarView v5_0 = ((com.yunke.view.avatarView.DiscussionAvatarView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362882));
            if (v5_0 != null) {
                v0_0 = 2131363920;
                com.google.android.material.progressindicator.LinearProgressIndicator v6_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363920));
                if (v6_1 != null) {
                    v0_0 = 2131364091;
                    com.yunke.view.YunkeNumberTextView v7_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364091));
                    if (v7_1 != null) {
                        v0_0 = 2131364632;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364632));
                        if (v8_1 != null) {
                            v0_0 = 2131365225;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365225));
                            if (v9_1 != null) {
                                v0_0 = 2131365722;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365722));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding v2_1 = p2.inflate(2131559613, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskBottomBinding.bind(v2_1);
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
