package com.yunke.home.databinding;
public final class ItemChoosePlatformBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvTypeComment;

    private ItemChoosePlatformBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTypeComment = p2;
        return;
    }

    public static com.yunke.home.databinding.ItemChoosePlatformBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.ItemChoosePlatformBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.home.databinding.ItemChoosePlatformBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChoosePlatformBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChoosePlatformBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChoosePlatformBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_platform, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChoosePlatformBinding.bind(v2_1);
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
