package com.yunke.auxiliary.databinding;
public final class ItemChatRightBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout contentLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemChatRightBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.tvContent = p3;
        return;
    }

    public static com.yunke.auxiliary.databinding.ItemChatRightBinding bind(android.view.View p3)
    {
        com.yunke.auxiliary.databinding.ItemChatRightBinding v0_0 = com.yunke.auxiliary.R$id.contentLayout;
        String v1_2 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.auxiliary.R$id.tvContent;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.auxiliary.databinding.ItemChatRightBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.ItemChatRightBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.ItemChatRightBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.ItemChatRightBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.ItemChatRightBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.item_chat_right, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.ItemChatRightBinding.bind(v2_1);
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
