package com.yunke.aioutbound.databinding;
public final class ItemManagePersonalScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUse;

    private ItemManagePersonalScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView_ = p1;
        this.cbSelect = p2;
        this.rootView = p3;
        this.tvTitle = p4;
        this.tvUse = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvTitle;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v6_1 != null) {
                v0_0 = jo3.tvUse;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v7_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p8), v6_1, v7_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding v2_1 = p2.inflate(ap3.item_manage_personal_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
