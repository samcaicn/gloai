package com.yunke.home.databinding;
public final class ItemLiveLayerBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLock;
    public final android.widget.ImageView ivMoveDown;
    public final android.widget.ImageView ivMoveUp;
    public final android.widget.ImageView ivSetting;
    public final android.widget.ImageView ivVisibility;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLayerName;

    private ItemLiveLayerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.ivLock = p2;
        this.ivMoveDown = p3;
        this.ivMoveUp = p4;
        this.ivSetting = p5;
        this.ivVisibility = p6;
        this.tvLayerName = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveLayerBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.iv_lock;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_move_down;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_move_up;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_setting;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_visibility;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_layer_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ItemLiveLayerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemLiveLayerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveLayerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveLayerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveLayerBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_layer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveLayerBinding.bind(v2_1);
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
