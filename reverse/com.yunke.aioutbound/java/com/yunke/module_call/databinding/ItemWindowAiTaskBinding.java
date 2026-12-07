package com.yunke.module_call.databinding;
public final class ItemWindowAiTaskBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvTitle;

    private ItemWindowAiTaskBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvCount = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.module_call.databinding.ItemWindowAiTaskBinding bind(android.view.View p3)
    {
        com.yunke.module_call.databinding.ItemWindowAiTaskBinding v0_0 = com.yunke.module_call.R$id.tvCount;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvTitle;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_call.databinding.ItemWindowAiTaskBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemWindowAiTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemWindowAiTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemWindowAiTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemWindowAiTaskBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_window_ai_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemWindowAiTaskBinding.bind(v2_1);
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
