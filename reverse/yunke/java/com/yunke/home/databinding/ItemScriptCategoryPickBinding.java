package com.yunke.home.databinding;
public final class ItemScriptCategoryPickBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvName;

    private ItemScriptCategoryPickBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvName = p2;
        return;
    }

    public static com.yunke.home.databinding.ItemScriptCategoryPickBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.ItemScriptCategoryPickBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.home.databinding.ItemScriptCategoryPickBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemScriptCategoryPickBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemScriptCategoryPickBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemScriptCategoryPickBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_script_category_pick, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemScriptCategoryPickBinding.bind(v2_1);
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
