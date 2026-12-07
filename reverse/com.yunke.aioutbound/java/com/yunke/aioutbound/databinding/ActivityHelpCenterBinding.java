package com.yunke.aioutbound.databinding;
public final class ActivityHelpCenterBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSaveQr;
    public final android.widget.ImageView ivQrCode;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityHelpCenterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4)
    {
        this.rootView = p1;
        this.btnSaveQr = p2;
        this.ivQrCode = p3;
        this.recyclerView = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityHelpCenterBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityHelpCenterBinding v0_0 = jo3.btnSaveQr;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.ivQrCode;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v3_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityHelpCenterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityHelpCenterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityHelpCenterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityHelpCenterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityHelpCenterBinding v2_1 = p2.inflate(ap3.activity_help_center, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityHelpCenterBinding.bind(v2_1);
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
