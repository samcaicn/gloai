package com.yunke.helper.ui.databinding;
public final class CpListItemHotLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView cpHotList;
    private final androidx.recyclerview.widget.RecyclerView rootView;

    private CpListItemHotLayoutBinding(androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.cpHotList = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding(((androidx.recyclerview.widget.RecyclerView) p1), ((androidx.recyclerview.widget.RecyclerView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding v2_1 = p2.inflate(2131559054, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpListItemHotLayoutBinding.bind(v2_1);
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
