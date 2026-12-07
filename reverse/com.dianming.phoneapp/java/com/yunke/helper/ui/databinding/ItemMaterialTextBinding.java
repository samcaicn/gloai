package com.yunke.helper.ui.databinding;
public final class ItemMaterialTextBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvText;

    private ItemMaterialTextBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvText = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialTextBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.ItemMaterialTextBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialTextBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialTextBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialTextBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialTextBinding v2_1 = p2.inflate(2131559674, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialTextBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.TextView getRoot()
    {
        return this.rootView;
    }
}
