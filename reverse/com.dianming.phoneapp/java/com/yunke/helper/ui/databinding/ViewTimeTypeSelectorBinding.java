package com.yunke.helper.ui.databinding;
public final class ViewTimeTypeSelectorBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDay;
    public final android.widget.TextView tvMonth;
    public final android.widget.TextView tvTotal;
    public final android.widget.TextView tvWeek;
    public final android.widget.TextView tvYear;

    private ViewTimeTypeSelectorBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.tvDay = p2;
        this.tvMonth = p3;
        this.tvTotal = p4;
        this.tvWeek = p5;
        this.tvYear = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding bind(android.view.View p9)
    {
        int v0_0 = 2131365270;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365270));
        if (v4_1 != null) {
            v0_0 = 2131365558;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365558));
            if (v5_0 != null) {
                v0_0 = 2131366087;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366087));
                if (v6_1 != null) {
                    v0_0 = 2131366155;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366155));
                    if (v7_1 != null) {
                        v0_0 = 2131366210;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366210));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding v2_1 = p2.inflate(2131560486, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewTimeTypeSelectorBinding.bind(v2_1);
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
