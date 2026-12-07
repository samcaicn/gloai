package com.yunke.helper.ui.databinding;
public final class WindowTaskExecuteStateBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTaskExecuteState;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowTaskExecuteStateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivTaskExecuteState = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363786));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363786)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding v2_1 = p2.inflate(2131560558, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowTaskExecuteStateBinding.bind(v2_1);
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
