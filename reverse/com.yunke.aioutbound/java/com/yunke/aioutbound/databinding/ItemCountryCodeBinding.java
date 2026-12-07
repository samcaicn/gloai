package com.yunke.aioutbound.databinding;
public final class ItemCountryCodeBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View divider;
    public final androidx.constraintlayout.widget.ConstraintLayout itemRoot;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvCheck;
    public final androidx.appcompat.widget.AppCompatTextView tvDialCode;
    public final androidx.appcompat.widget.AppCompatTextView tvFlag;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemCountryCodeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatTextView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7)
    {
        this.rootView = p1;
        this.divider = p2;
        this.itemRoot = p3;
        this.tvCheck = p4;
        this.tvDialCode = p5;
        this.tvFlag = p6;
        this.tvName = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCountryCodeBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.divider;
        android.view.View v3 = ww4.a(v0_0, p9);
        if (v3 != null) {
            v0_0 = jo3.tvCheck;
            androidx.appcompat.widget.AppCompatTextView v5_0 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvDialCode;
                androidx.appcompat.widget.AppCompatTextView v6_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvFlag;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvName;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemCountryCodeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v3, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCountryCodeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCountryCodeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCountryCodeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCountryCodeBinding v2_1 = p2.inflate(ap3.item_country_code, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCountryCodeBinding.bind(v2_1);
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
