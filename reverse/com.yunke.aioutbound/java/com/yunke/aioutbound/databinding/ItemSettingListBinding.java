package com.yunke.aioutbound.databinding;
public final class ItemSettingListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.recyclerview.widget.RecyclerView rootView;

    private ItemSettingListBinding(androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSettingListBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemSettingListBinding(((androidx.recyclerview.widget.RecyclerView) p1), ((androidx.recyclerview.widget.RecyclerView) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemSettingListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSettingListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSettingListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSettingListBinding v2_1 = p2.inflate(ap3.item_setting_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSettingListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.recyclerview.widget.RecyclerView getRoot()
    {
        return this.rootView;
    }
}
