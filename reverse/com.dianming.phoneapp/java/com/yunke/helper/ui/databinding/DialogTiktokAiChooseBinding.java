package com.yunke.helper.ui.databinding;
public final class DialogTiktokAiChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMsg;
    public final android.widget.ImageView iv01;
    public final android.widget.ImageView iv03;
    public final android.widget.ImageView ivClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton sbBtn;
    public final android.widget.TextView tvAiMsg;
    public final android.widget.TextView tvTopAiMsg;

    private DialogTiktokAiChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, com.kyleduo.switchbutton.SwitchButton p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clMsg = p2;
        this.iv01 = p3;
        this.iv03 = p4;
        this.ivClose = p5;
        this.sbBtn = p6;
        this.tvAiMsg = p7;
        this.tvTopAiMsg = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362502;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362502));
        if (v4_1 != null) {
            v0_0 = 2131363409;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363409));
            if (v5_0 != null) {
                v0_0 = 2131363411;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363411));
                if (v6_1 != null) {
                    v0_0 = 2131363490;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363490));
                    if (v7_1 != null) {
                        v0_0 = 2131364472;
                        com.kyleduo.switchbutton.SwitchButton v8_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364472));
                        if (v8_1 != null) {
                            v0_0 = 2131365027;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365027));
                            if (v9_1 != null) {
                                v0_0 = 2131366076;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366076));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding v2_1 = p2.inflate(2131559142, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogTiktokAiChooseBinding.bind(v2_1);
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
