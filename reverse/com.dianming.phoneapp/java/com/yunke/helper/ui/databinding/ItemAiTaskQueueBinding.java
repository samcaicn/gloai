package com.yunke.helper.ui.databinding;
public final class ItemAiTaskQueueBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slItem;
    public final com.lihang.ShadowLayout slSetting;
    public final android.widget.TextView tvEdit;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvName;

    private ItemAiTaskQueueBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.iv = p2;
        this.slItem = p3;
        this.slSetting = p4;
        this.tvEdit = p5;
        this.tvMessage = p6;
        this.tvName = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding bind(android.view.View p10)
    {
        int v0_0 = 2131363392;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363392));
        if (v4_1 != null) {
            v0_0 = 2131364611;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364611));
            if (v5_0 != null) {
                v0_0 = 2131364642;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364642));
                if (v6_1 != null) {
                    v0_0 = 2131365296;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365296));
                    if (v7_1 != null) {
                        v0_0 = 2131365517;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365517));
                        if (v8_1 != null) {
                            v0_0 = 2131365595;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365595));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding v2_1 = p2.inflate(2131559545, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiTaskQueueBinding.bind(v2_1);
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
