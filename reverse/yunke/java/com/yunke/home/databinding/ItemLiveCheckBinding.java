package com.yunke.home.databinding;
public final class ItemLiveCheckBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivState;
    public final com.yunke.base.widget.LoadingAnimImageView laiProgress;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvTitle;

    private ItemLiveCheckBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.AppCompatImageView p2, com.yunke.base.widget.LoadingAnimImageView p3, androidx.appcompat.widget.AppCompatTextView p4)
    {
        this.rootView = p1;
        this.ivState = p2;
        this.laiProgress = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveCheckBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.ItemLiveCheckBinding v0_0 = com.yunke.home.R$id.ivState;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.laiProgress;
            com.yunke.base.widget.LoadingAnimImageView v2_1 = ((com.yunke.base.widget.LoadingAnimImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tvTitle;
                androidx.appcompat.widget.AppCompatTextView v3_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.ItemLiveCheckBinding(((androidx.appcompat.widget.LinearLayoutCompat) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemLiveCheckBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveCheckBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveCheckBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveCheckBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_check, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveCheckBinding.bind(v2_1);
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
