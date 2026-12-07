package com.yunke.helper.ui.databinding;
public final class ItemMaterialImageBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.view.NineGridImageView image;
    private final com.yunke.common.view.NineGridImageView rootView;

    private ItemMaterialImageBinding(com.yunke.common.view.NineGridImageView p1, com.yunke.common.view.NineGridImageView p2)
    {
        this.rootView = p1;
        this.image = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialImageBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.ItemMaterialImageBinding(((com.yunke.common.view.NineGridImageView) p1), ((com.yunke.common.view.NineGridImageView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialImageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialImageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialImageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialImageBinding v2_1 = p2.inflate(2131559652, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialImageBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.yunke.common.view.NineGridImageView getRoot()
    {
        return this.rootView;
    }
}
