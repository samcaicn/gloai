package com.yunke.helper.ui.databinding;
public final class FragmentAddressBookAddLabelsDialogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvLabelTitle;
    public final android.view.View viewLine;

    private FragmentAddressBookAddLabelsDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.clLabel = p2;
        this.edit = p3;
        this.tvAdd = p4;
        this.tvCancel = p5;
        this.tvHint = p6;
        this.tvLabelTitle = p7;
        this.viewLine = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362451;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362451));
        if (v4_1 != null) {
            v0_0 = 2131362946;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362946));
            if (v5_0 != null) {
                v0_0 = 2131364967;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364967));
                if (v6_1 != null) {
                    v0_0 = 2131365114;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365114));
                    if (v7_1 != null) {
                        v0_0 = 2131365400;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365400));
                        if (v8_1 != null) {
                            v0_0 = 2131365456;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365456));
                            if (v9_1 != null) {
                                v0_0 = 2131366316;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366316);
                                if (v10 != null) {
                                    return new com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding v2_1 = p2.inflate(2131559167, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding.bind(v2_1);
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
