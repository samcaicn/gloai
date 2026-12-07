package com.yunke.helper.ui.databinding;
public final class ItemWidgetTutPageBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View dotTutPage1;
    public final android.view.View dotTutPage2;
    public final android.view.View dotTutPage3;
    public final android.widget.ImageView ivTutPageImage;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTutPageLine1;
    public final android.widget.TextView tvTutPageLine2;

    private ItemWidgetTutPageBinding(android.widget.LinearLayout p1, android.view.View p2, android.view.View p3, android.view.View p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.dotTutPage1 = p2;
        this.dotTutPage2 = p3;
        this.dotTutPage3 = p4;
        this.ivTutPageImage = p5;
        this.tvTutPageLine1 = p6;
        this.tvTutPageLine2 = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362924;
        android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362924);
        if (v3 != null) {
            v0_0 = 2131362925;
            android.view.View v4 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362925);
            if (v4 != null) {
                v0_0 = 2131362926;
                android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362926);
                if (v5 != null) {
                    v0_0 = 2131363813;
                    android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363813));
                    if (v6_1 != null) {
                        v0_0 = 2131366089;
                        android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366089));
                        if (v7_1 != null) {
                            v0_0 = 2131366090;
                            android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366090));
                            if (v8_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding(((android.widget.LinearLayout) p9), v3, v4, v5, v6_1, v7_1, v8_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding v2_1 = p2.inflate(2131559743, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWidgetTutPageBinding.bind(v2_1);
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
