package com.yunke.aioutbound.databinding;
public final class DialogCountryCodePickerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatEditText etSearch;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvClose;
    public final androidx.appcompat.widget.AppCompatTextView tvEmpty;
    public final androidx.appcompat.widget.AppCompatTextView tvTitle;

    private DialogCountryCodePickerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatEditText p2, androidx.recyclerview.widget.RecyclerView p3, androidx.appcompat.widget.AppCompatTextView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6)
    {
        this.rootView = p1;
        this.etSearch = p2;
        this.recyclerView = p3;
        this.tvClose = p4;
        this.tvEmpty = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.etSearch;
        androidx.appcompat.widget.AppCompatEditText v4_1 = ((androidx.appcompat.widget.AppCompatEditText) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvClose;
                androidx.appcompat.widget.AppCompatTextView v6_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvEmpty;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTitle;
                        androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding v2_1 = p2.inflate(ap3.dialog_country_code_picker, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCountryCodePickerBinding.bind(v2_1);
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
