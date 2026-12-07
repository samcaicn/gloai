package com.yunke.helper.ui.databinding;
public final class YixiangWwLableGridRowBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvLable0;
    public final android.widget.TextView tvLable1;
    public final android.widget.TextView tvLable2;

    private YixiangWwLableGridRowBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvLable0 = p2;
        this.tvLable1 = p3;
        this.tvLable2 = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding v0_0 = 2131365459;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365459));
        if (v1_2 != null) {
            v0_0 = 2131365460;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365460));
            if (v2_1 != null) {
                v0_0 = 2131365461;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365461));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding v2_1 = p2.inflate(2131560575, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.YixiangWwLableGridRowBinding.bind(v2_1);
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
