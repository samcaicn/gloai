package com.yunke.home.databinding;
public final class ItemChatThinkingBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View dot1;
    public final android.view.View dot2;
    public final android.view.View dot3;
    public final android.widget.ImageView ivAvatar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemChatThinkingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.view.View p3, android.view.View p4, android.widget.ImageView p5)
    {
        this.rootView = p1;
        this.dot1 = p2;
        this.dot2 = p3;
        this.dot3 = p4;
        this.ivAvatar = p5;
        return;
    }

    public static com.yunke.home.databinding.ItemChatThinkingBinding bind(android.view.View p7)
    {
        int v0_0 = com.yunke.home.R$id.dot1;
        android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0);
        if (v3 != null) {
            v0_0 = com.yunke.home.R$id.dot2;
            android.view.View v4 = androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0);
            if (v4 != null) {
                v0_0 = com.yunke.home.R$id.dot3;
                android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0);
                if (v5 != null) {
                    v0_0 = com.yunke.home.R$id.iv_avatar;
                    android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, v0_0));
                    if (v6_1 != null) {
                        return new com.yunke.home.databinding.ItemChatThinkingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), v3, v4, v5, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemChatThinkingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChatThinkingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChatThinkingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChatThinkingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_chat_thinking, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChatThinkingBinding.bind(v2_1);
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
