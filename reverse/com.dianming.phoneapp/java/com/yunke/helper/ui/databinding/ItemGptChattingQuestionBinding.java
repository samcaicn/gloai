package com.yunke.helper.ui.databinding;
public final class ItemGptChattingQuestionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCard;
    public final androidx.constraintlayout.widget.ConstraintLayout clRequest;
    public final androidx.constraintlayout.widget.ConstraintLayout clRequestCard;
    public final android.widget.ImageView ivHeard;
    public final android.widget.ImageView ivRequestHeard;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRequestMessage;
    public final android.widget.TextView tvRequestTitle;

    private ItemGptChattingQuestionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clCard = p2;
        this.clRequest = p3;
        this.clRequestCard = p4;
        this.ivHeard = p5;
        this.ivRequestHeard = p6;
        this.tvMessage = p7;
        this.tvRequestMessage = p8;
        this.tvRequestTitle = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362280;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362280));
        if (v4_1 != null) {
            v0_0 = 2131362588;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362588));
            if (v5_0 != null) {
                v0_0 = 2131362589;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362589));
                if (v6_1 != null) {
                    v0_0 = 2131363577;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363577));
                    if (v7_1 != null) {
                        v0_0 = 2131363725;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363725));
                        if (v8_1 != null) {
                            v0_0 = 2131365517;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365517));
                            if (v9_1 != null) {
                                v0_0 = 2131365783;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365783));
                                if (v10_1 != null) {
                                    v0_0 = 2131365784;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365784));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding v2_1 = p2.inflate(2131559592, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemGptChattingQuestionBinding.bind(v2_1);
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
