package com.yunke.home.databinding;
public final class ItemVideoKeywordTagBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvKeyword;

    private ItemVideoKeywordTagBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.tvKeyword = p3;
        return;
    }

    public static com.yunke.home.databinding.ItemVideoKeywordTagBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ItemVideoKeywordTagBinding v0_0 = com.yunke.home.R$id.ivDelete;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvKeyword;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ItemVideoKeywordTagBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemVideoKeywordTagBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemVideoKeywordTagBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemVideoKeywordTagBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemVideoKeywordTagBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_video_keyword_tag, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemVideoKeywordTagBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
