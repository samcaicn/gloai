package com.yunke.helper.ui.databinding;
public final class ActivitySearchAddPeopleBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView addAddressBook;
    public final android.widget.CheckBox image;
    public final android.widget.TextView inBatch;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAll;

    private ActivitySearchAddPeopleBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.CheckBox p3, android.widget.TextView p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.addAddressBook = p2;
        this.image = p3;
        this.inBatch = p4;
        this.rv = p5;
        this.titlebar = p6;
        this.tvAll = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding bind(android.view.View p10)
    {
        int v0_0 = 2131361886;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361886));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.CheckBox v5_0 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363351));
            if (v5_0 != null) {
                v0_0 = 2131363374;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363374));
                if (v6_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364389));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131365037;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365037));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding v2_1 = p2.inflate(2131558656, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivitySearchAddPeopleBinding.bind(v2_1);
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
