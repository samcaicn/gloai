package com.yunke.aioutbound.databinding;
public final class DialogTantanHotwordsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etHotword;
    public final android.widget.LinearLayout inputRow;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvHotwords;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvEmpty;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTitle;

    private DialogTantanHotwordsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.LinearLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.etHotword = p2;
        this.inputRow = p3;
        this.rvHotwords = p4;
        this.tvAdd = p5;
        this.tvCancel = p6;
        this.tvConfirm = p7;
        this.tvEmpty = p8;
        this.tvSubtitle = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.etHotword;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.inputRow;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.rvHotwords;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.tvAdd;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCancel;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvConfirm;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvEmpty;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvSubtitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding v2_1 = p2.inflate(ap3.dialog_tantan_hotwords, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding.bind(v2_1);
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
