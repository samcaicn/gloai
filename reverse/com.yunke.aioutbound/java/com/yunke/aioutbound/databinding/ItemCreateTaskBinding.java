package com.yunke.aioutbound.databinding;
public final class ItemCreateTaskBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout etLayout;
    public final android.widget.EditText etName;
    public final android.widget.EditText etPhone;
    public final androidx.constraintlayout.widget.ConstraintLayout inputLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;
    public final androidx.constraintlayout.widget.ConstraintLayout tvLayout;
    public final android.widget.TextView tvMust;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhoneCount;
    public final android.widget.TextView tvTitle;

    private ItemCreateTaskBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, android.widget.EditText p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.etLayout = p2;
        this.etName = p3;
        this.etPhone = p4;
        this.inputLayout = p5;
        this.tvCount = p6;
        this.tvLayout = p7;
        this.tvMust = p8;
        this.tvName = p9;
        this.tvPhoneCount = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.etLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.etName;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.etPhone;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.inputLayout;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCount;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvLayout;
                            androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvMust;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvName;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvPhoneCount;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvTitle;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.ItemCreateTaskBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCreateTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCreateTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCreateTaskBinding v2_1 = p2.inflate(ap3.item_create_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCreateTaskBinding.bind(v2_1);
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
