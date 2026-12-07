package com.yunke.helper.ui.databinding;
public final class ActivityBatchMessageSendFriendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    public final com.yunke.material.InnerGridView gridView;
    public final android.widget.ImageView ivPhoto;
    public final android.widget.RelativeLayout rlMediaContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView textNames;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvFriendsName;
    public final android.widget.TextView tvGroupMessage;
    public final android.widget.TextView tvPush;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvTextCount;
    public final android.view.View viewLine;

    private ActivityBatchMessageSendFriendBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, com.yunke.material.InnerGridView p3, android.widget.ImageView p4, android.widget.RelativeLayout p5, android.widget.TextView p6, android.widget.TextView p7, com.yunke.view.TitlebarUI p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.view.View p14)
    {
        this.rootView = p1;
        this.edit = p2;
        this.gridView = p3;
        this.ivPhoto = p4;
        this.rlMediaContainer = p5;
        this.textNames = p6;
        this.titleBar = p7;
        this.titlebar = p8;
        this.tvFriendsName = p9;
        this.tvGroupMessage = p10;
        this.tvPush = p11;
        this.tvText = p12;
        this.tvTextCount = p13;
        this.viewLine = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding bind(android.view.View p18)
    {
        int v1_0 = 2131362946;
        android.widget.EditText v5_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362946));
        if (v5_1 != null) {
            v1_0 = 2131363255;
            com.yunke.material.InnerGridView v6_1 = ((com.yunke.material.InnerGridView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363255));
            if (v6_1 != null) {
                v1_0 = 2131363678;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363678));
                if (v7_1 != null) {
                    v1_0 = 2131364362;
                    android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364362));
                    if (v8_1 != null) {
                        v1_0 = 2131364853;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364853));
                        if (v9_1 != null) {
                            v1_0 = 2131364887;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364887));
                            if (v10_1 != null) {
                                v1_0 = 2131364893;
                                com.yunke.view.TitlebarUI v11_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364893));
                                if (v11_1 != null) {
                                    v1_0 = 2131365358;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365358));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365381;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365381));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365728;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365728));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365996;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365996));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366008;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131366008));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131366316;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131366316);
                                                        if (v17 != null) {
                                                            return new com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding v2_1 = p2.inflate(2131558519, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityBatchMessageSendFriendBinding.bind(v2_1);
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
