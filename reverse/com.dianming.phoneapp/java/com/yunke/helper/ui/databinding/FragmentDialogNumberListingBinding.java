package com.yunke.helper.ui.databinding;
public final class FragmentDialogNumberListingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clContainer;
    public final android.widget.ImageView image;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvPattern;

    private FragmentDialogNumberListingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clContainer = p3;
        this.image = p4;
        this.tvMessage = p5;
        this.tvPattern = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding bind(android.view.View p9)
    {
        int v0_0 = 2131361952;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363351));
            if (v6_1 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365517));
                if (v7_1 != null) {
                    v0_0 = 2131365673;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365673));
                    if (v8_1 != null) {
                        return new com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v6_1, v7_1, v8_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding v2_1 = p2.inflate(2131559179, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogNumberListingBinding.bind(v2_1);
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
