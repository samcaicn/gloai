package com.yunke.home.databinding;
public final class ItemAgentBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout clOpenOrClosedType;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivAllBg;
    public final android.widget.TextView ivChoose;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivHeadBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ImageView slSetting;
    public final android.widget.TextView tvChat;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvName;

    private ItemAgentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clOpenOrClosedType = p2;
        this.item = p3;
        this.ivAllBg = p4;
        this.ivChoose = p5;
        this.ivHead = p6;
        this.ivHeadBg = p7;
        this.slSetting = p8;
        this.tvChat = p9;
        this.tvContent = p10;
        this.tvName = p11;
        return;
    }

    public static com.yunke.home.databinding.ItemAgentBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.cl_open_or_closed_type;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_all_bg;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.home.R$id.iv_choose;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_head;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_head_bg;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.sl_setting;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_chat;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_content;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v12_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_name;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v13_1 != null) {
                                            return new com.yunke.home.databinding.ItemAgentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemAgentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAgentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAgentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAgentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_agent, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAgentBinding.bind(v2_1);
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
