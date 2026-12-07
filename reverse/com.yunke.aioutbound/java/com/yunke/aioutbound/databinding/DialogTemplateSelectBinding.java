package com.yunke.aioutbound.databinding;
public final class DialogTemplateSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btConfirm;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.view.View lineView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout topLayout;
    public final android.widget.TextView tvTitle;

    private DialogTemplateSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btConfirm = p2;
        this.contentLayout = p3;
        this.lineView = p4;
        this.recyclerView = p5;
        this.topLayout = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogTemplateSelectBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btConfirm;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.lineView;
                android.view.View v6 = ww4.a(v0_0, p10);
                if (v6 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.topLayout;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.DialogTemplateSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogTemplateSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogTemplateSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogTemplateSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogTemplateSelectBinding v2_1 = p2.inflate(ap3.dialog_template_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogTemplateSelectBinding.bind(v2_1);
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
