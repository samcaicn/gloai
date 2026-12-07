package com.yunke.aioutbound.databinding;
public final class ItemModelBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvValue;

    private ItemModelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView_ = p1;
        this.rootView = p2;
        this.tvTitle = p3;
        this.tvValue = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemModelBinding bind(android.view.View p4)
    {
        int v1 = jo3.tvTitle;
        android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v1, p4));
        if (v2_1 != null) {
            v1 = jo3.tvValue;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v1, p4));
            if (v3_0 != null) {
                return new com.yunke.aioutbound.databinding.ItemModelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemModelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemModelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemModelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemModelBinding v2_1 = p2.inflate(ap3.item_model, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemModelBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
