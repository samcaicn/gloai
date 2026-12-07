package com.yunke.home.databinding;
public final class ItemRoomScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    public final android.widget.ImageView ivDelete;
    public final android.widget.FrameLayout ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvSpeaker;

    private ItemRoomScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.FrameLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.ivDelete = p3;
        this.ivIcon = p4;
        this.tvDate = p5;
        this.tvName = p6;
        this.tvSpeaker = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemRoomScriptBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.iv_check;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_delete;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivIcon;
                android.widget.FrameLayout v6_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_date;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_name;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_speaker;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ItemRoomScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemRoomScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemRoomScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemRoomScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemRoomScriptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_room_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemRoomScriptBinding.bind(v2_1);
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
