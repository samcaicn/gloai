package com.yunke.helper.ui.databinding;
public final class FragmentDialogPosterEditBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clContainer;
    public final androidx.constraintlayout.widget.ConstraintLayout clOptions;
    public final android.widget.EditText etPosterEdit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEditCancel;
    public final android.widget.TextView tvEditConfirm;
    public final android.widget.TextView tvTag;
    public final android.view.View vLine;

    private FragmentDialogPosterEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.clContainer = p2;
        this.clOptions = p3;
        this.etPosterEdit = p4;
        this.tvEditCancel = p5;
        this.tvEditConfirm = p6;
        this.tvTag = p7;
        this.vLine = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding bind(android.view.View p9)
    {
        com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding v0_0 = 2131362533;
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362533));
        if (v3_1 != null) {
            v0_0 = 2131363099;
            android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363099));
            if (v4_1 != null) {
                v0_0 = 2131365297;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365297));
                if (v5_1 != null) {
                    v0_0 = 2131365299;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365299));
                    if (v6_1 != null) {
                        v0_0 = 2131365964;
                        android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365964));
                        if (v7_1 != null) {
                            v0_0 = 2131366258;
                            android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366258);
                            if (v8 != null) {
                                return new com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), ((androidx.constraintlayout.widget.ConstraintLayout) p9), v3_1, v4_1, v5_1, v6_1, v7_1, v8);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding v2_1 = p2.inflate(2131559181, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding.bind(v2_1);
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
