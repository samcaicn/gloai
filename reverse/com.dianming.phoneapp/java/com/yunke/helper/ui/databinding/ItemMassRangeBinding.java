package com.yunke.helper.ui.databinding;
public final class ItemMassRangeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btn;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tv1;
    public final android.widget.TextView tv2;

    private ItemMassRangeBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.btn = p2;
        this.tv1 = p3;
        this.tv2 = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMassRangeBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemMassRangeBinding v0_0 = 2131361952;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131361952));
        if (v1_2 != null) {
            v0_0 = 2131364918;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364918));
            if (v2_1 != null) {
                v0_0 = 2131364919;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364919));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemMassRangeBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMassRangeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMassRangeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMassRangeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMassRangeBinding v2_1 = p2.inflate(2131559643, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMassRangeBinding.bind(v2_1);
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
