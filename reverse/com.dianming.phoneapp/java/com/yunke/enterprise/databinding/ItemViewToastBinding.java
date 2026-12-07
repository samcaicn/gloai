package com.yunke.enterprise.databinding;
public final class ItemViewToastBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;

    private ItemViewToastBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvMessage = p2;
        return;
    }

    public static com.yunke.enterprise.databinding.ItemViewToastBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.enterprise.R$id.tv_message;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.enterprise.databinding.ItemViewToastBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.enterprise.databinding.ItemViewToastBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ItemViewToastBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ItemViewToastBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ItemViewToastBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.item_view_toast, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ItemViewToastBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
