package com.yunke.enterprise.databinding;
public final class FragmentRefreshLoadmoreBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout container;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srl;

    private FragmentRefreshLoadmoreBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.view.PTRefresh p4)
    {
        this.rootView = p1;
        this.container = p2;
        this.rv = p3;
        this.srl = p4;
        return;
    }

    public static com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.enterprise.R$id.rv;
        androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.enterprise.R$id.srl;
            com.yunke.view.PTRefresh v3_0 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.fragment_refresh_loadmore, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.FragmentRefreshLoadmoreBinding.bind(v2_1);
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
