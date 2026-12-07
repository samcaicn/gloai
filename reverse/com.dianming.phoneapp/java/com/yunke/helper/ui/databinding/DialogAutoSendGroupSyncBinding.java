package com.yunke.helper.ui.databinding;
public final class DialogAutoSendGroupSyncBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clSync;
    public final com.yunke.view.CircularProgressView cpvProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;

    private DialogAutoSendGroupSyncBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.view.CircularProgressView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.clSync = p3;
        this.cpvProgress = p4;
        this.tvMessage = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131362653;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362653));
            if (v5_0 != null) {
                v0_0 = 2131362867;
                com.yunke.view.CircularProgressView v6_1 = ((com.yunke.view.CircularProgressView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362867));
                if (v6_1 != null) {
                    v0_0 = 2131365517;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365517));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding v2_1 = p2.inflate(2131559085, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding.bind(v2_1);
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
