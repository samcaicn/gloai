package com.yunke.enterprise.databinding;
public final class ItemPraiseBinding implements androidx.viewbinding.ViewBinding {
    private final com.yunke.view.ImageOverlapView.CircleImageView rootView;

    private ItemPraiseBinding(com.yunke.view.ImageOverlapView.CircleImageView p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.enterprise.databinding.ItemPraiseBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.enterprise.databinding.ItemPraiseBinding(((com.yunke.view.ImageOverlapView.CircleImageView) p1));
        }
    }

    public static com.yunke.enterprise.databinding.ItemPraiseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ItemPraiseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ItemPraiseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ItemPraiseBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.item_praise, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ItemPraiseBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.yunke.view.ImageOverlapView.CircleImageView getRoot()
    {
        return this.rootView;
    }
}
