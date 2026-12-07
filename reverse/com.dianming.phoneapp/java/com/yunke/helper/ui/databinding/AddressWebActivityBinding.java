package com.yunke.helper.ui.databinding;
public final class AddressWebActivityBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout llParent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.Toolbar toolbar;

    private AddressWebActivityBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, androidx.appcompat.widget.Toolbar p4)
    {
        this.rootView = p1;
        this.btn = p2;
        this.llParent = p3;
        this.toolbar = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.AddressWebActivityBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.AddressWebActivityBinding v0_0 = 2131361952;
        String v1_2 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131361952));
        if (v1_2 != null) {
            v0_0 = 2131363998;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363998));
            if (v2_1 != null) {
                v0_0 = 2131364897;
                androidx.appcompat.widget.Toolbar v3_1 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364897));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.AddressWebActivityBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.AddressWebActivityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.AddressWebActivityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.AddressWebActivityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.AddressWebActivityBinding v2_1 = p2.inflate(2131558725, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.AddressWebActivityBinding.bind(v2_1);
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
