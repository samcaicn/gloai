package com.yunke.helper.ui.databinding;
public final class WidgetGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.GridLayout groupContent;
    public final android.widget.LinearLayout groupHeader;
    public final android.widget.LinearLayout groupRoot;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvGroupTitle;

    private WidgetGroupBinding(android.widget.LinearLayout p1, android.widget.GridLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.groupContent = p2;
        this.groupHeader = p3;
        this.groupRoot = p4;
        this.tvGroupTitle = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WidgetGroupBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363271;
        android.widget.GridLayout v4_1 = ((android.widget.GridLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363271));
        if (v4_1 != null) {
            v0_0 = 2131363281;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363281));
            if (v5_0 != null) {
                v0_0 = 2131365390;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365390));
                if (v7_1 != null) {
                    return new com.yunke.helper.ui.databinding.WidgetGroupBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, ((android.widget.LinearLayout) p8), v7_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WidgetGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WidgetGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WidgetGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WidgetGroupBinding v2_1 = p2.inflate(2131560510, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WidgetGroupBinding.bind(v2_1);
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
