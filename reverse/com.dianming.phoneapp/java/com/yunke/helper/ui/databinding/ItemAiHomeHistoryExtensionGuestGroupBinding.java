package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistoryExtensionGuestGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final android.widget.ImageView ivLeftLineBg;
    public final com.yunke.view.avatarView.DiscussionAvatarView ivList;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slTkBottom;
    public final com.lihang.ShadowLayout slToLookExtension;
    public final android.widget.TextView tvSendTitle;
    public final com.yunke.view.YunkeNumberTextView tvTimeLeftHour;

    private ItemAiHomeHistoryExtensionGuestGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, com.yunke.view.avatarView.DiscussionAvatarView p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, android.widget.TextView p7, com.yunke.view.YunkeNumberTextView p8)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        this.ivLeftLineBg = p3;
        this.ivList = p4;
        this.slTkBottom = p5;
        this.slToLookExtension = p6;
        this.tvSendTitle = p7;
        this.tvTimeLeftHour = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362718;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362718));
        if (v4_1 != null) {
            v0_0 = 2131363614;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363614));
            if (v5_0 != null) {
                v0_0 = 2131363619;
                com.yunke.view.avatarView.DiscussionAvatarView v6_1 = ((com.yunke.view.avatarView.DiscussionAvatarView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363619));
                if (v6_1 != null) {
                    v0_0 = 2131364652;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364652));
                    if (v7_1 != null) {
                        v0_0 = 2131364653;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364653));
                        if (v8_1 != null) {
                            v0_0 = 2131365856;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365856));
                            if (v9_1 != null) {
                                v0_0 = 2131366038;
                                com.yunke.view.YunkeNumberTextView v10_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366038));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding v2_1 = p2.inflate(2131559525, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionGuestGroupBinding.bind(v2_1);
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
