package com.yunke.aioutbound.databinding;
public final class ItemScriptTagAddBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvAdd;

    private ItemScriptTagAddBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvAdd = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemScriptTagAddBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemScriptTagAddBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemScriptTagAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemScriptTagAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemScriptTagAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemScriptTagAddBinding v2_1 = p2.inflate(ap3.item_script_tag_add, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemScriptTagAddBinding.bind(v2_1);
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
