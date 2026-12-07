package com.yunke.helper.ui.databinding;
public final class DialogSnsTaskCommentContentBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout content;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvTitle;

    private DialogSnsTaskCommentContentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clClose = p3;
        this.content = p4;
        this.rv = p5;
        this.slCancel = p6;
        this.slOk = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362203));
        if (v4_1 != null) {
            v0_0 = 2131362294;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362294));
            if (v5_0 != null) {
                v0_0 = 2131364389;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364389));
                if (v7_1 != null) {
                    v0_0 = 2131364584;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364584));
                    if (v8_1 != null) {
                        v0_0 = 2131364624;
                        com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364624));
                        if (v9_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                            if (v10_1 != null) {
                                return new com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v7_1, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding v2_1 = p2.inflate(2131559136, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSnsTaskCommentContentBinding.bind(v2_1);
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
