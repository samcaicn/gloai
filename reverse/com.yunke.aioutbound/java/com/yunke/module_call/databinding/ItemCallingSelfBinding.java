package com.yunke.module_call.databinding;
public final class ItemCallingSelfBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemCallingSelfBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvContent = p2;
        return;
    }

    public static com.yunke.module_call.databinding.ItemCallingSelfBinding bind(android.view.View p2)
    {
        String v0_0 = com.yunke.module_call.R$id.tvContent;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.module_call.databinding.ItemCallingSelfBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_1);
        }
    }

    public static com.yunke.module_call.databinding.ItemCallingSelfBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemCallingSelfBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemCallingSelfBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemCallingSelfBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_calling_self, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemCallingSelfBinding.bind(v2_1);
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
