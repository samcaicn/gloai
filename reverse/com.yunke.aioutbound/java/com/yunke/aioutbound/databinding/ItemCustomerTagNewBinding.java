package com.yunke.aioutbound.databinding;
public final class ItemCustomerTagNewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llTagNew;
    private final android.widget.LinearLayout rootView;

    private ItemCustomerTagNewBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2)
    {
        this.rootView = p1;
        this.llTagNew = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding(((android.widget.LinearLayout) p1), ((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding v2_1 = p2.inflate(ap3.item_customer_tag_new, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerTagNewBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
