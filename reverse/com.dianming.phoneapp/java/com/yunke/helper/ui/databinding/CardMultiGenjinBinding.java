package com.yunke.helper.ui.databinding;
public final class CardMultiGenjinBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvWxCode;
    public final android.widget.TextView tvWxName;

    private CardMultiGenjinBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.tvName = p2;
        this.tvPhone = p3;
        this.tvRemark = p4;
        this.tvWxCode = p5;
        this.tvWxName = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardMultiGenjinBinding bind(android.view.View p9)
    {
        int v0_0 = 2131365595;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365595));
        if (v4_1 != null) {
            v0_0 = 2131365688;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365688));
            if (v5_0 != null) {
                v0_0 = 2131365770;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365770));
                if (v6_1 != null) {
                    v0_0 = 2131366194;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366194));
                    if (v7_1 != null) {
                        v0_0 = 2131366199;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366199));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.CardMultiGenjinBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardMultiGenjinBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardMultiGenjinBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardMultiGenjinBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardMultiGenjinBinding v2_1 = p2.inflate(2131558948, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardMultiGenjinBinding.bind(v2_1);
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
