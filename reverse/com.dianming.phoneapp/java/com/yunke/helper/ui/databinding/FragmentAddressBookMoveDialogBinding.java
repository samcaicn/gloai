package com.yunke.helper.ui.databinding;
public final class FragmentAddressBookMoveDialogBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvTitle;
    public final android.view.View vTips;

    private FragmentAddressBookMoveDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.view.View p6)
    {
        this.rootView = p1;
        this.rv = p2;
        this.tvBtn = p3;
        this.tvHint = p4;
        this.tvTitle = p5;
        this.vTips = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding bind(android.view.View p9)
    {
        int v0_0 = 2131364389;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364389));
        if (v4_1 != null) {
            v0_0 = 2131365102;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365102));
            if (v5_0 != null) {
                v0_0 = 2131365400;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365400));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366280;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366280);
                        if (v8 != null) {
                            return new com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding v2_1 = p2.inflate(2131559170, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAddressBookMoveDialogBinding.bind(v2_1);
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
