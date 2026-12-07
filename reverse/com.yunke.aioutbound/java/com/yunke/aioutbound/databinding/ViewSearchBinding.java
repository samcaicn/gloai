package com.yunke.aioutbound.databinding;
public final class ViewSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.ImageView searchIcon;

    private ViewSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4)
    {
        this.rootView_ = p1;
        this.etSearch = p2;
        this.rootView = p3;
        this.searchIcon = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewSearchBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.etSearch;
        android.widget.EditText v1_1 = ((android.widget.EditText) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.search_icon;
            android.widget.ImageView v3_0 = ((android.widget.ImageView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ViewSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, ((androidx.constraintlayout.widget.ConstraintLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewSearchBinding v2_1 = p2.inflate(ap3.view_search, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewSearchBinding.bind(v2_1);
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
