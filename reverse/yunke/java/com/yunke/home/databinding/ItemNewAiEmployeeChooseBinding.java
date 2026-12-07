package com.yunke.home.databinding;
public final class ItemNewAiEmployeeChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout card;
    public final android.widget.CheckBox checkbox;
    public final android.widget.LinearLayout clContent;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivIcon;
    public final android.widget.FrameLayout ivIconContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvName;

    private ItemNewAiEmployeeChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.CheckBox p3, android.widget.LinearLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.FrameLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.card = p2;
        this.checkbox = p3;
        this.clContent = p4;
        this.item = p5;
        this.ivIcon = p6;
        this.ivIconContainer = p7;
        this.tvContent = p8;
        this.tvDate = p9;
        this.tvName = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.card;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.checkbox;
            android.widget.CheckBox v5_0 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cl_content;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_icon;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_icon_container;
                        android.widget.FrameLayout v9_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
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
                                        return new com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_new_ai_employee_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding.bind(v2_1);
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
