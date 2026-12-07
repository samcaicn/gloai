package com.yunke.aioutbound.databinding;
public final class ActivityPersonalBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout avatarLayout;
    public final android.widget.ImageView ivAvatar;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityPersonalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4)
    {
        this.rootView = p1;
        this.avatarLayout = p2;
        this.ivAvatar = p3;
        this.recyclerView = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityPersonalBinding v0_0 = jo3.avatarLayout;
        android.widget.FrameLayout v1_1 = ((android.widget.FrameLayout) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.ivAvatar;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v3_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityPersonalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityPersonalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityPersonalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityPersonalBinding v2_1 = p2.inflate(ap3.activity_personal, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityPersonalBinding.bind(v2_1);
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
