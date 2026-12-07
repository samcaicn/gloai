package com.yunke.home.databinding;
public final class ActivityDigitalEmployeeChatBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clInput;
    public final androidx.constraintlayout.widget.ConstraintLayout clInputCard;
    public final android.widget.EditText etInput;
    public final android.widget.ImageView ivSend;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvConversation;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityDigitalEmployeeChatBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, androidx.recyclerview.widget.RecyclerView p6, com.hjq.bar.TitleBar p7)
    {
        this.rootView = p1;
        this.clInput = p2;
        this.clInputCard = p3;
        this.etInput = p4;
        this.ivSend = p5;
        this.rvConversation = p6;
        this.titleBar = p7;
        return;
    }

    public static com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.cl_input;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_input_card;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_input;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_send;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.rv_conversation;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.title_bar;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_digital_employee_chat, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding.bind(v2_1);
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
