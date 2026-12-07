package com.yunke.home.databinding;
public final class ItemChooseGroupBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.appcompat.widget.AppCompatTextView rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemChooseGroupBinding(androidx.appcompat.widget.AppCompatTextView p1, androidx.appcompat.widget.AppCompatTextView p2)
    {
        this.rootView = p1;
        this.tvName = p2;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseGroupBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.ItemChooseGroupBinding(((androidx.appcompat.widget.AppCompatTextView) p1), ((androidx.appcompat.widget.AppCompatTextView) p1));
        }
    }

    public static com.yunke.home.databinding.ItemChooseGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseGroupBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseGroupBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.AppCompatTextView getRoot()
    {
        return this.rootView;
    }
}
