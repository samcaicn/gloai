package com.yunke.home.databinding;
public final class ItemChooseLabelBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvTypeComment;

    private ItemChooseLabelBinding(androidx.appcompat.widget.LinearLayoutCompat p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTypeComment = p2;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseLabelBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.home.R$id.tv_type_comment;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.home.databinding.ItemChooseLabelBinding(((androidx.appcompat.widget.LinearLayoutCompat) p2), v1_2);
        }
    }

    public static com.yunke.home.databinding.ItemChooseLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseLabelBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_label, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseLabelBinding.bind(v2_1);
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
