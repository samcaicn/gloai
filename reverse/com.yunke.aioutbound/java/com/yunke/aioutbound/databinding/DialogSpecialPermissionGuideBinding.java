package com.yunke.aioutbound.databinding;
public final class DialogSpecialPermissionGuideBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnFinish;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.LinearLayout permissionListContainer;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTitle;

    private DialogSpecialPermissionGuideBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.LinearLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.btnFinish = p2;
        this.contentLayout = p3;
        this.permissionListContainer = p4;
        this.rootView = p5;
        this.tvSubtitle = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btnFinish;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.permissionListContainer;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvSubtitle;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding v2_1 = p2.inflate(ap3.dialog_special_permission_guide, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
