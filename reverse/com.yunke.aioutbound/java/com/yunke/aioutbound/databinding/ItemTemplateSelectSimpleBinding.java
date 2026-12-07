package com.yunke.aioutbound.databinding;
public final class ItemTemplateSelectSimpleBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemTemplateSelectSimpleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.cbSelect = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding v0_0 = jo3.cbSelect;
        android.widget.CheckBox v1_1 = ((android.widget.CheckBox) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvName;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding v2_1 = p2.inflate(ap3.item_template_select_simple, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding.bind(v2_1);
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
