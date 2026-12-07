package com.yunke.helper.ui.databinding;
public final class ItemTaskTreeHierarchicalBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final android.widget.ImageView ivAvatar;
    public final android.widget.ImageView ivExpand;
    public final android.widget.LinearLayout llContent;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDescription;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvType;

    private ItemTaskTreeHierarchicalBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.cbSelect = p2;
        this.ivAvatar = p3;
        this.ivExpand = p4;
        this.llContent = p5;
        this.tvDescription = p6;
        this.tvName = p7;
        this.tvType = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362054;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362054));
        if (v4_1 != null) {
            v0_0 = 2131363452;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363452));
            if (v5_0 != null) {
                v0_0 = 2131363545;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363545));
                if (v6_1 != null) {
                    v0_0 = 2131363952;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363952));
                    if (v7_1 != null) {
                        v0_0 = 2131365282;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365282));
                        if (v8_1 != null) {
                            v0_0 = 2131365595;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365595));
                            if (v9_1 != null) {
                                v0_0 = 2131366093;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366093));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding v2_1 = p2.inflate(2131559726, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskTreeHierarchicalBinding.bind(v2_1);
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
