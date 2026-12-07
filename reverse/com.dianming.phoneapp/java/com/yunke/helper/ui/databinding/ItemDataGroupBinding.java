package com.yunke.helper.ui.databinding;
public final class ItemDataGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerViewItems;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvGroupTitle;

    private ItemDataGroupBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.recyclerViewItems = p2;
        this.tvGroupTitle = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemDataGroupBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemDataGroupBinding v0_0 = 2131364325;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364325));
        if (v1_2 != null) {
            v0_0 = 2131365390;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365390));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemDataGroupBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemDataGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemDataGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemDataGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemDataGroupBinding v2_1 = p2.inflate(2131559581, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemDataGroupBinding.bind(v2_1);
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
