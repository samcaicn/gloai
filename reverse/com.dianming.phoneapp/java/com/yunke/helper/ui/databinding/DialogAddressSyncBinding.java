package com.yunke.helper.ui.databinding;
public final class DialogAddressSyncBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final com.yunke.view.CircularProgressView cpvProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;

    private DialogAddressSyncBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.view.CircularProgressView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.cpvProgress = p3;
        this.tvMessage = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.DialogAddressSyncBinding v0_0 = 2131362294;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362294));
        if (v1_2 != null) {
            v0_0 = 2131362867;
            com.yunke.view.CircularProgressView v2_1 = ((com.yunke.view.CircularProgressView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362867));
            if (v2_1 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365517));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.DialogAddressSyncBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAddressSyncBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAddressSyncBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAddressSyncBinding v2_1 = p2.inflate(2131559078, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAddressSyncBinding.bind(v2_1);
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
