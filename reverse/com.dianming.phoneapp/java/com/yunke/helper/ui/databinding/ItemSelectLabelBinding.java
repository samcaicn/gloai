package com.yunke.helper.ui.databinding;
public final class ItemSelectLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final android.widget.LinearLayout item;
    public final android.widget.TextView name;
    private final android.widget.RelativeLayout rootView;

    private ItemSelectLabelBinding(android.widget.RelativeLayout p1, android.widget.CheckBox p2, android.widget.LinearLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.item = p3;
        this.name = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemSelectLabelBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemSelectLabelBinding v0_0 = 2131362078;
        String v1_2 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362078));
        if (v1_2 != null) {
            v0_0 = 2131363389;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363389));
            if (v2_1 != null) {
                v0_0 = 2131364149;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364149));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemSelectLabelBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemSelectLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemSelectLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemSelectLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemSelectLabelBinding v2_1 = p2.inflate(2131559700, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemSelectLabelBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
