package com.yunke.home.databinding;
public final class LayoutLiveGreenAddItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout btnStartLive;
    public final androidx.appcompat.widget.AppCompatButton btnTimerStart;
    public final androidx.constraintlayout.widget.ConstraintLayout clLiveSetting;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvItems;
    public final android.widget.TextView tvStart;

    private LayoutLiveGreenAddItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.appcompat.widget.AppCompatButton p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnStartLive = p2;
        this.btnTimerStart = p3;
        this.clLiveSetting = p4;
        this.rvItems = p5;
        this.tvStart = p6;
        return;
    }

    public static com.yunke.home.databinding.LayoutLiveGreenAddItemBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.btnStartLive;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btnTimerStart;
            androidx.appcompat.widget.AppCompatButton v5_0 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.rvItems;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_start;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v8_1 != null) {
                        return new com.yunke.home.databinding.LayoutLiveGreenAddItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutLiveGreenAddItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutLiveGreenAddItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutLiveGreenAddItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutLiveGreenAddItemBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_live_green_add_item, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutLiveGreenAddItemBinding.bind(v2_1);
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
