package com.yunke.aioutbound.databinding;
public final class ItemCustomerDetailActionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDate;
    public final android.widget.ImageView ivFilter;
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView ivWrite;
    public final android.widget.LinearLayout layoutTimelineTools;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAction;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvValue;

    private ItemCustomerDetailActionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ivDate = p2;
        this.ivFilter = p3;
        this.ivIcon = p4;
        this.ivWrite = p5;
        this.layoutTimelineTools = p6;
        this.tvAction = p7;
        this.tvLabel = p8;
        this.tvValue = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.ivDate;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ivFilter;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.ivIcon;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.ivWrite;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.layoutTimelineTools;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvAction;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvLabel;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvValue;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding v2_1 = p2.inflate(ap3.item_customer_detail_action, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
