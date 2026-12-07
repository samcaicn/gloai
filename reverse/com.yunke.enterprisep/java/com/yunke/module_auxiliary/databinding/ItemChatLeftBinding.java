package com.yunke.module_auxiliary.databinding;
public final class ItemChatLeftBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.view.View hLine;
    public final android.widget.ImageView ivHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAIReply;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvSuggestion;
    public final android.view.View vLine;

    private ItemChatLeftBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.view.View p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.hLine = p3;
        this.ivHead = p4;
        this.tvAIReply = p5;
        this.tvContent = p6;
        this.tvSuggestion = p7;
        this.vLine = p8;
        return;
    }

    public static com.yunke.module_auxiliary.databinding.ItemChatLeftBinding bind(android.view.View p11)
    {
        com.yunke.module_auxiliary.databinding.ItemChatLeftBinding v0_0 = com.yunke.module_auxiliary.R$id.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_auxiliary.R$id.hLine;
            android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
            if (v5 != null) {
                v0_0 = com.yunke.module_auxiliary.R$id.ivHead;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_auxiliary.R$id.tvAIReply;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_auxiliary.R$id.tvContent;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_auxiliary.R$id.tvSuggestion;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_auxiliary.R$id.vLine;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                                if (v10 != null) {
                                    com.yunke.module_auxiliary.databinding.ItemChatLeftBinding v0_3 = new com.yunke.module_auxiliary.databinding.ItemChatLeftBinding;
                                    v0_3(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5, v6_1, v7_1, v8_1, v9_1, v10);
                                    return v0_3;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.module_auxiliary.databinding.ItemChatLeftBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_auxiliary.databinding.ItemChatLeftBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_auxiliary.databinding.ItemChatLeftBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_auxiliary.databinding.ItemChatLeftBinding v2_1 = p2.inflate(com.yunke.module_auxiliary.R$layout.item_chat_left, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_auxiliary.databinding.ItemChatLeftBinding.bind(v2_1);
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
