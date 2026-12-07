package com.yunke.home.databinding;
public final class ItemLiveAssistantEntryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivIcon;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvTitle;

    private ItemLiveAssistantEntryBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.AppCompatImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveAssistantEntryBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ItemLiveAssistantEntryBinding v0_0 = com.yunke.home.R$id.ivIcon;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvTitle;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ItemLiveAssistantEntryBinding(((androidx.appcompat.widget.LinearLayoutCompat) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemLiveAssistantEntryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveAssistantEntryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveAssistantEntryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveAssistantEntryBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_assistant_entry, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveAssistantEntryBinding.bind(v2_1);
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
