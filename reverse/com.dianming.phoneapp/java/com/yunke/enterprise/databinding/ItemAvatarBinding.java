package com.yunke.enterprise.databinding;
public final class ItemAvatarBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.ImageView rootView;

    private ItemAvatarBinding(android.widget.ImageView p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.enterprise.databinding.ItemAvatarBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.enterprise.databinding.ItemAvatarBinding(((android.widget.ImageView) p1));
        }
    }

    public static com.yunke.enterprise.databinding.ItemAvatarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ItemAvatarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ItemAvatarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ItemAvatarBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.item_avatar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ItemAvatarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ImageView getRoot()
    {
        return this.rootView;
    }
}
