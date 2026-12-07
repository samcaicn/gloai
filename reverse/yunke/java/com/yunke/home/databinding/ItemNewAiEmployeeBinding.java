package com.yunke.home.databinding;
public final class ItemNewAiEmployeeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout card;
    public final android.widget.LinearLayout clContent;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivIcon;
    public final android.widget.FrameLayout ivIconContainer;
    public final android.widget.ImageView ivMore;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvName;

    private ItemNewAiEmployeeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.FrameLayout p6, android.widget.ImageView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.card = p2;
        this.clContent = p3;
        this.item = p4;
        this.ivIcon = p5;
        this.ivIconContainer = p6;
        this.ivMore = p7;
        this.tvContent = p8;
        this.tvDate = p9;
        this.tvName = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemNewAiEmployeeBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.card;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_content;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_icon;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_icon_container;
                    android.widget.FrameLayout v8_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_more;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_content;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_date;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_name;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v12_1 != null) {
                                        return new com.yunke.home.databinding.ItemNewAiEmployeeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemNewAiEmployeeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemNewAiEmployeeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemNewAiEmployeeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemNewAiEmployeeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_new_ai_employee, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemNewAiEmployeeBinding.bind(v2_1);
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
