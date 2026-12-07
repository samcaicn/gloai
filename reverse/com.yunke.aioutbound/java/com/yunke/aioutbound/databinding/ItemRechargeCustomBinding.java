package com.yunke.aioutbound.databinding;
public final class ItemRechargeCustomBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout customLayout;
    public final android.widget.EditText etAmount;
    public final android.widget.ImageView ivNoSubscription;
    public final androidx.constraintlayout.widget.ConstraintLayout noSubscriptionLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvRecharge;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvSubTitle;
    public final android.widget.TextView tvTitle;

    private ItemRechargeCustomBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.customLayout = p2;
        this.etAmount = p3;
        this.ivNoSubscription = p4;
        this.noSubscriptionLayout = p5;
        this.recyclerView = p6;
        this.tvRecharge = p7;
        this.tvRemark = p8;
        this.tvSubTitle = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeCustomBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.customLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.etAmount;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.ivNoSubscription;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.noSubscriptionLayout;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvRecharge;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvRemark;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvSubTitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ItemRechargeCustomBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeCustomBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargeCustomBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeCustomBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeCustomBinding v2_1 = p2.inflate(ap3.item_recharge_custom, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargeCustomBinding.bind(v2_1);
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
