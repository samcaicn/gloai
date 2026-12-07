package com.yunke.aioutbound.databinding;
public final class ItemTemplateTagBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView tvTag;

    private ItemTemplateTagBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTag = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateTagBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemTemplateTagBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateTagBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemTemplateTagBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateTagBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemTemplateTagBinding v2_1 = p2.inflate(ap3.item_template_tag, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemTemplateTagBinding.bind(v2_1);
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
