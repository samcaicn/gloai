package com.yunke.helper.ui.databinding;
public final class CardCustomeFieldSingleChoice1Binding implements androidx.viewbinding.ViewBinding {
    public final com.zhy.view.flowlayout.TagFlowLayout flowLayout;
    public final android.widget.ImageView ivArrow;
    public final android.widget.LinearLayout llRightContainer;
    public final android.widget.LinearLayout llValue;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvKey;
    public final android.widget.TextView tvValue;

    private CardCustomeFieldSingleChoice1Binding(android.widget.LinearLayout p1, com.zhy.view.flowlayout.TagFlowLayout p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.flowLayout = p2;
        this.ivArrow = p3;
        this.llRightContainer = p4;
        this.llValue = p5;
        this.tvKey = p6;
        this.tvValue = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding bind(android.view.View p10)
    {
        int v0_0 = 2131363210;
        com.zhy.view.flowlayout.TagFlowLayout v4_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363210));
        if (v4_1 != null) {
            v0_0 = 2131363450;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363450));
            if (v5_0 != null) {
                v0_0 = 2131364003;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364003));
                if (v6_1 != null) {
                    v0_0 = 2131364025;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364025));
                    if (v7_1 != null) {
                        v0_0 = 2131365437;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365437));
                        if (v8_1 != null) {
                            v0_0 = 2131366113;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366113));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding v2_1 = p2.inflate(2131558940, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardCustomeFieldSingleChoice1Binding.bind(v2_1);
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
