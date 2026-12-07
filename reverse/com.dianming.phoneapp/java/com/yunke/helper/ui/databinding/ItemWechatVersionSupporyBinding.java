package com.yunke.helper.ui.databinding;
public final class ItemWechatVersionSupporyBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvName;

    private ItemWechatVersionSupporyBinding(android.widget.LinearLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvName = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131365595));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131365595)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding(((android.widget.LinearLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding v2_1 = p2.inflate(2131559741, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWechatVersionSupporyBinding.bind(v2_1);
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
