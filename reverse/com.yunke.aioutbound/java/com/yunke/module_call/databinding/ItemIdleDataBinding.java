package com.yunke.module_call.databinding;
public final class ItemIdleDataBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNext;

    private ItemIdleDataBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvName = p2;
        this.tvNext = p3;
        return;
    }

    public static com.yunke.module_call.databinding.ItemIdleDataBinding bind(android.view.View p3)
    {
        com.yunke.module_call.databinding.ItemIdleDataBinding v0_0 = com.yunke.module_call.R$id.tvName;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvNext;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_call.databinding.ItemIdleDataBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemIdleDataBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemIdleDataBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemIdleDataBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemIdleDataBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_idle_data, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemIdleDataBinding.bind(v2_1);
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
