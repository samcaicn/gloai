package com.yunke.helper.ui.databinding;
public final class FragmentPlatformArticleBinding implements androidx.viewbinding.ViewBinding {
    private final com.yunke.view.PTRefresh rootView;
    public final androidx.recyclerview.widget.RecyclerView rvArticle;
    public final com.yunke.view.PTRefresh srlArticle;

    private FragmentPlatformArticleBinding(com.yunke.view.PTRefresh p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3)
    {
        this.rootView = p1;
        this.rvArticle = p2;
        this.srlArticle = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364393));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364393)));
        } else {
            return new com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding(((com.yunke.view.PTRefresh) p2), v1_2, ((com.yunke.view.PTRefresh) p2));
        }
    }

    public static com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding v2_1 = p2.inflate(2131559203, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentPlatformArticleBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.yunke.view.PTRefresh getRoot()
    {
        return this.rootView;
    }
}
