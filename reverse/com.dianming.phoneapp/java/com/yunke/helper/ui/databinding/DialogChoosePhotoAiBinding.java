package com.yunke.helper.ui.databinding;
public final class DialogChoosePhotoAiBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout content;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvChoose;
    public final android.widget.TextView tvTitle;

    private DialogChoosePhotoAiBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.content = p3;
        this.rv = p4;
        this.tvCancel = p5;
        this.tvChoose = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364389));
            if (v6_1 != null) {
                v0_0 = 2131365114;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365114));
                if (v7_1 != null) {
                    v0_0 = 2131365131;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365131));
                    if (v8_1 != null) {
                        v0_0 = 2131366050;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366050));
                        if (v9_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v6_1, v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding v2_1 = p2.inflate(2131559094, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogChoosePhotoAiBinding.bind(v2_1);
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
