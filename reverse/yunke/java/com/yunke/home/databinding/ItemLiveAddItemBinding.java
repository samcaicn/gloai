package com.yunke.home.databinding;
public final class ItemLiveAddItemBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRemote;
    private final com.yunke.home.view.ChooseMaterialEnterView rootView;

    private ItemLiveAddItemBinding(com.yunke.home.view.ChooseMaterialEnterView p1, com.yunke.home.view.ChooseMaterialEnterView p2)
    {
        this.rootView = p1;
        this.cmvRemote = p2;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveAddItemBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.ItemLiveAddItemBinding(((com.yunke.home.view.ChooseMaterialEnterView) p1), ((com.yunke.home.view.ChooseMaterialEnterView) p1));
        }
    }

    public static com.yunke.home.databinding.ItemLiveAddItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveAddItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveAddItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveAddItemBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_add_item, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveAddItemBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.yunke.home.view.ChooseMaterialEnterView getRoot()
    {
        return this.rootView;
    }
}
