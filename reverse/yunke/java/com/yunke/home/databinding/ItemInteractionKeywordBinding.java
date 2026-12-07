package com.yunke.home.databinding;
public final class ItemInteractionKeywordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat clItem;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvTitle;

    private ItemInteractionKeywordBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.LinearLayoutCompat p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.clItem = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.home.databinding.ItemInteractionKeywordBinding bind(android.view.View p3)
    {
        String v1_1 = com.yunke.home.R$id.tv_title;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v1_1));
        if (v2_1 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v1_1)));
        } else {
            return new com.yunke.home.databinding.ItemInteractionKeywordBinding(((androidx.appcompat.widget.LinearLayoutCompat) p3), ((androidx.appcompat.widget.LinearLayoutCompat) p3), v2_1);
        }
    }

    public static com.yunke.home.databinding.ItemInteractionKeywordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemInteractionKeywordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemInteractionKeywordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemInteractionKeywordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_interaction_keyword_, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemInteractionKeywordBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
