package com.yunke.home.databinding;
public final class FragmentRemoteDigitalPersonBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clRoomInfo;
    public final android.widget.ImageView ivRoomIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvRoomInfoTitle;
    public final android.widget.TextView tvStatus;

    private FragmentRemoteDigitalPersonBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, com.hjq.bar.TitleBar p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.clRoomInfo = p5;
        this.ivRoomIcon = p6;
        this.titleBar = p7;
        this.tvRoomInfoTitle = p8;
        this.tvStatus = p9;
        return;
    }

    public static com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v5_0 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v6_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.cl_room_info;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_room_icon;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.titleBar;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_room_info_title;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_status;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_remote_digital_person, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding.bind(v2_1);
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
