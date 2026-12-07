package com.yunke.aioutbound.databinding;
public final class ItemClueDetailContactBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivPhoneButton;
    public final android.widget.ImageView ivPositionIcon;
    public final android.widget.ImageView ivTimeIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContactName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvPosition;
    public final android.widget.TextView tvTime;

    private ItemClueDetailContactBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivPhoneButton = p2;
        this.ivPositionIcon = p3;
        this.ivTimeIcon = p4;
        this.tvContactName = p5;
        this.tvPhone = p6;
        this.tvPosition = p7;
        this.tvTime = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemClueDetailContactBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ivPhoneButton;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ivPositionIcon;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.ivTimeIcon;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvContactName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvPhone;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvPosition;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvTime;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ItemClueDetailContactBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemClueDetailContactBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemClueDetailContactBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemClueDetailContactBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemClueDetailContactBinding v2_1 = p2.inflate(ap3.item_clue_detail_contact, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemClueDetailContactBinding.bind(v2_1);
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
