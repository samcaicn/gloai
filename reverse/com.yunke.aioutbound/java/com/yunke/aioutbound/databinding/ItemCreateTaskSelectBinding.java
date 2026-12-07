package com.yunke.aioutbound.databinding;
public final class ItemCreateTaskSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemCreateTaskSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.tvContent = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding v0_0 = jo3.ivIcon;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvContent;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding v2_1 = p2.inflate(ap3.item_create_task_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding.bind(v2_1);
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
