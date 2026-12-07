package com.yunke.helper.ui.databinding;
public final class DialogChooseAiKnowledgeTypeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAddAnswer;
    public final androidx.constraintlayout.widget.ConstraintLayout clAddDef;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final android.widget.ImageView ivAnswer;
    public final android.widget.ImageView ivDef;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private DialogChooseAiKnowledgeTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6)
    {
        this.rootView = p1;
        this.clAddAnswer = p2;
        this.clAddDef = p3;
        this.clClose = p4;
        this.ivAnswer = p5;
        this.ivDef = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362205;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362205));
        if (v4_1 != null) {
            v0_0 = 2131362207;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362207));
            if (v5_0 != null) {
                v0_0 = 2131362294;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362294));
                if (v6_1 != null) {
                    v0_0 = 2131363447;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363447));
                    if (v7_1 != null) {
                        v0_0 = 2131363531;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363531));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding v2_1 = p2.inflate(2131559093, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogChooseAiKnowledgeTypeBinding.bind(v2_1);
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
