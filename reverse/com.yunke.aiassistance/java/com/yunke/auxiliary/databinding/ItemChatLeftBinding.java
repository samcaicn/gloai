package com.yunke.auxiliary.databinding;
public final class ItemChatLeftBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.view.View hLine;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAIReply;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvSuggestion;
    public final android.view.View vLine;

    private ItemChatLeftBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.view.View p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.hLine = p3;
        this.tvAIReply = p4;
        this.tvContent = p5;
        this.tvSuggestion = p6;
        this.vLine = p7;
        return;
    }

    public static com.yunke.auxiliary.databinding.ItemChatLeftBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.auxiliary.R$id.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.auxiliary.R$id.hLine;
            android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0);
            if (v5 != null) {
                v0_0 = com.yunke.auxiliary.R$id.tvAIReply;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.auxiliary.R$id.tvContent;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.auxiliary.R$id.tvSuggestion;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.auxiliary.R$id.vLine;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0);
                            if (v9 != null) {
                                return new com.yunke.auxiliary.databinding.ItemChatLeftBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5, v6_1, v7_1, v8_1, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.ItemChatLeftBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.ItemChatLeftBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.ItemChatLeftBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.ItemChatLeftBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.item_chat_left, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.ItemChatLeftBinding.bind(v2_1);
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
