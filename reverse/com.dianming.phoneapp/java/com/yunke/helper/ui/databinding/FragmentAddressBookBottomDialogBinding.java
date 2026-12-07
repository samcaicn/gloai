package com.yunke.helper.ui.databinding;
public final class FragmentAddressBookBottomDialogBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvTitle;
    public final android.view.View vTips;

    private FragmentAddressBookBottomDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.view.View p4)
    {
        this.rootView = p1;
        this.rv = p2;
        this.tvTitle = p3;
        this.vTips = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding v0_0 = 2131364389;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364389));
        if (v1_2 != null) {
            v0_0 = 2131366050;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366050));
            if (v2_1 != null) {
                v0_0 = 2131366280;
                android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366280);
                if (v3 != null) {
                    return new com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding v2_1 = p2.inflate(2131559168, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAddressBookBottomDialogBinding.bind(v2_1);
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
