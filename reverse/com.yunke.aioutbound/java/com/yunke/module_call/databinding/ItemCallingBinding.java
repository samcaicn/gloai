package com.yunke.module_call.databinding;
public final class ItemCallingBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvContent;

    private ItemCallingBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvContent = p2;
        return;
    }

    public static com.yunke.module_call.databinding.ItemCallingBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.module_call.databinding.ItemCallingBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.module_call.databinding.ItemCallingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemCallingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemCallingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemCallingBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_calling, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemCallingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.TextView getRoot()
    {
        return this.rootView;
    }
}
