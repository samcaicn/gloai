package com.yunke.helper.ui.databinding;
public final class CpDialogCityPickerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView cpCityRecyclerview;
    public final android.widget.TextView cpOverlay;
    public final com.yunke.helper.citypicker.view.SideIndexBar cpSideIndexBar;
    private final android.widget.LinearLayout rootView;

    private CpDialogCityPickerBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, com.yunke.helper.citypicker.view.SideIndexBar p4)
    {
        this.rootView = p1;
        this.cpCityRecyclerview = p2;
        this.cpOverlay = p3;
        this.cpSideIndexBar = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpDialogCityPickerBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.CpDialogCityPickerBinding v0_0 = 2131362852;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362852));
        if (v1_2 != null) {
            v0_0 = 2131362863;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362863));
            if (v2_1 != null) {
                v0_0 = 2131362866;
                com.yunke.helper.citypicker.view.SideIndexBar v3_1 = ((com.yunke.helper.citypicker.view.SideIndexBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362866));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.CpDialogCityPickerBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CpDialogCityPickerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpDialogCityPickerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpDialogCityPickerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpDialogCityPickerBinding v2_1 = p2.inflate(2131559050, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpDialogCityPickerBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
