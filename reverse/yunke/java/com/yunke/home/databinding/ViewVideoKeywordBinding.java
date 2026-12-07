package com.yunke.home.databinding;
public final class ViewVideoKeywordBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;
    public final androidx.appcompat.widget.AppCompatTextView tvTips;

    private ViewVideoKeywordBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, androidx.appcompat.widget.AppCompatTextView p3)
    {
        this.rootView = p1;
        this.rvList = p2;
        this.tvTips = p3;
        return;
    }

    public static com.yunke.home.databinding.ViewVideoKeywordBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ViewVideoKeywordBinding v0_0 = com.yunke.home.R$id.rvList;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvTips;
            androidx.appcompat.widget.AppCompatTextView v2_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ViewVideoKeywordBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ViewVideoKeywordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewVideoKeywordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewVideoKeywordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewVideoKeywordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_video_keyword, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewVideoKeywordBinding.bind(v2_1);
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
