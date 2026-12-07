package com.yunke.home.databinding;
public final class ItemComponentVideoEditBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemComponentVideoEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.home.databinding.ItemComponentVideoEditBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.ItemComponentVideoEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p1));
        }
    }

    public static com.yunke.home.databinding.ItemComponentVideoEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemComponentVideoEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemComponentVideoEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemComponentVideoEditBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_component_video_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemComponentVideoEditBinding.bind(v2_1);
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
