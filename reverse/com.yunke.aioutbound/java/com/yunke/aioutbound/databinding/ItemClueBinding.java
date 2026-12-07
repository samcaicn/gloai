package com.yunke.aioutbound.databinding;
public final class ItemClueBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCompanyName;
    public final android.widget.TextView tvContactCount;
    public final android.widget.TextView tvIndustry;
    public final android.widget.TextView tvLegalPerson;

    private ItemClueBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.cbSelect = p2;
        this.rootView = p3;
        this.tvCompanyName = p4;
        this.tvContactCount = p5;
        this.tvIndustry = p6;
        this.tvLegalPerson = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemClueBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.tvCompanyName;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v6_1 != null) {
                v0_0 = jo3.tvContactCount;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = jo3.tvIndustry;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvLegalPerson;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemClueBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v6_1, v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemClueBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemClueBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemClueBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemClueBinding v2_1 = p2.inflate(ap3.item_clue, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemClueBinding.bind(v2_1);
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
