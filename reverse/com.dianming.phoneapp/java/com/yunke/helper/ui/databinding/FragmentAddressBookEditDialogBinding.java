package com.yunke.helper.ui.databinding;
public final class FragmentAddressBookEditDialogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabelClose;
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvLabelTitle;
    public final android.view.View viewLine;

    private FragmentAddressBookEditDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7)
    {
        this.rootView = p1;
        this.clLabel = p2;
        this.clLabelClose = p3;
        this.edit = p4;
        this.tvAdd = p5;
        this.tvLabelTitle = p6;
        this.viewLine = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362451;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362451));
        if (v4_1 != null) {
            v0_0 = 2131362453;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362453));
            if (v5_0 != null) {
                v0_0 = 2131362946;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362946));
                if (v6_1 != null) {
                    v0_0 = 2131364967;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364967));
                    if (v7_1 != null) {
                        v0_0 = 2131365456;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365456));
                        if (v8_1 != null) {
                            v0_0 = 2131366316;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366316);
                            if (v9 != null) {
                                return new com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding v2_1 = p2.inflate(2131559169, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAddressBookEditDialogBinding.bind(v2_1);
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
