package com.yunke.helper.ui.databinding;
public final class DialogClientCreatBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCreate;
    public final androidx.constraintlayout.widget.Group groupCreateGroup;
    public final androidx.constraintlayout.widget.Group groupCreateGroupFriend;
    public final androidx.constraintlayout.widget.Group groupCreateLabel;
    public final android.widget.ImageView ivCreateGroup;
    public final android.widget.ImageView ivCreateGroupFriend;
    public final android.widget.ImageView ivCreateLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvCreateGroup;
    public final android.widget.TextView tvCreateGroupFriend;
    public final android.widget.TextView tvCreateLabel;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;
    public final android.view.View viewLine3;

    private DialogClientCreatBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.Group p3, androidx.constraintlayout.widget.Group p4, androidx.constraintlayout.widget.Group p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13, android.view.View p14, android.view.View p15)
    {
        this.rootView = p1;
        this.clCreate = p2;
        this.groupCreateGroup = p3;
        this.groupCreateGroupFriend = p4;
        this.groupCreateLabel = p5;
        this.ivCreateGroup = p6;
        this.ivCreateGroupFriend = p7;
        this.ivCreateLabel = p8;
        this.tvCancel = p9;
        this.tvCreateGroup = p10;
        this.tvCreateGroupFriend = p11;
        this.tvCreateLabel = p12;
        this.viewLine = p13;
        this.viewLine2 = p14;
        this.viewLine3 = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogClientCreatBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362338;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362338));
        if (v5_1 != null) {
            v1_0 = 2131363273;
            androidx.constraintlayout.widget.Group v6_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363273));
            if (v6_1 != null) {
                v1_0 = 2131363274;
                androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363274));
                if (v7_1 != null) {
                    v1_0 = 2131363275;
                    androidx.constraintlayout.widget.Group v8_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363275));
                    if (v8_1 != null) {
                        v1_0 = 2131363524;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363524));
                        if (v9_1 != null) {
                            v1_0 = 2131363525;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363525));
                            if (v10_1 != null) {
                                v1_0 = 2131363526;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363526));
                                if (v11_1 != null) {
                                    v1_0 = 2131365114;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365114));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365242;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365242));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365243;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365243));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365245;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365245));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366316;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366316);
                                                    if (v16 != null) {
                                                        v1_0 = 2131366324;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366324);
                                                        if (v17 != null) {
                                                            v1_0 = 2131366325;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366325);
                                                            if (v18 != null) {
                                                                return new com.yunke.helper.ui.databinding.DialogClientCreatBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16, v17, v18);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogClientCreatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogClientCreatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogClientCreatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogClientCreatBinding v2_1 = p2.inflate(2131559099, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogClientCreatBinding.bind(v2_1);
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
