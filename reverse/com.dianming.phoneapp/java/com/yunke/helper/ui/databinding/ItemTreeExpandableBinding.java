package com.yunke.helper.ui.databinding;
public final class ItemTreeExpandableBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout cbSelectS;
    public final android.widget.ImageView ivAvatar;
    public final android.widget.ImageView ivExpand;
    public final android.widget.LinearLayout llContent;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDescription;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvType;

    private ItemTreeExpandableBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.cbSelect = p2;
        this.cbSelectS = p3;
        this.ivAvatar = p4;
        this.ivExpand = p5;
        this.llContent = p6;
        this.tvDescription = p7;
        this.tvName = p8;
        this.tvType = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTreeExpandableBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362054;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362054));
        if (v4_1 != null) {
            v0_0 = 2131362055;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362055));
            if (v5_0 != null) {
                v0_0 = 2131363452;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363452));
                if (v6_1 != null) {
                    v0_0 = 2131363545;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363545));
                    if (v7_1 != null) {
                        v0_0 = 2131363952;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363952));
                        if (v8_1 != null) {
                            v0_0 = 2131365282;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365282));
                            if (v9_1 != null) {
                                v0_0 = 2131365595;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365595));
                                if (v10_1 != null) {
                                    v0_0 = 2131366093;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366093));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemTreeExpandableBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTreeExpandableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTreeExpandableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTreeExpandableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTreeExpandableBinding v2_1 = p2.inflate(2131559736, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTreeExpandableBinding.bind(v2_1);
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
