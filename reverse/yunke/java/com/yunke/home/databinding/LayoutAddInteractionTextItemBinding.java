package com.yunke.home.databinding;
public final class LayoutAddInteractionTextItemBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etReplayContent;
    public final android.widget.ImageView ivDelete;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvReplyInputNum;
    public final android.widget.TextView tvReplyMaxNum;

    private LayoutAddInteractionTextItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.etReplayContent = p2;
        this.ivDelete = p3;
        this.tvReplyInputNum = p4;
        this.tvReplyMaxNum = p5;
        return;
    }

    public static com.yunke.home.databinding.LayoutAddInteractionTextItemBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.et_replay_content;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_delete;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_reply_input_num;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_reply_max_num;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.LayoutAddInteractionTextItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutAddInteractionTextItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutAddInteractionTextItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutAddInteractionTextItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutAddInteractionTextItemBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_add_interaction_text_item, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutAddInteractionTextItemBinding.bind(v2_1);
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
