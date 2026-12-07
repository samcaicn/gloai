package com.yunke.helper.ui.databinding;
public final class WindowGptChattingResultBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowGptChattingResultBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivBg = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowGptChattingResultBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363459));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363459)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowGptChattingResultBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowGptChattingResultBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowGptChattingResultBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowGptChattingResultBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowGptChattingResultBinding v2_1 = p2.inflate(2131560537, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowGptChattingResultBinding.bind(v2_1);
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
