package com.yunke.helper.ui.databinding;
public final class ItemContactsTitleBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvTitle;

    private ItemContactsTitleBinding(android.widget.RelativeLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTitle = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemContactsTitleBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131366050));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131366050)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemContactsTitleBinding(((android.widget.RelativeLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemContactsTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemContactsTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemContactsTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemContactsTitleBinding v2_1 = p2.inflate(2131559576, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemContactsTitleBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
