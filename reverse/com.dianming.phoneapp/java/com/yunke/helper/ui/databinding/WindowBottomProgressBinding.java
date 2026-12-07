package com.yunke.helper.ui.databinding;
public final class WindowBottomProgressBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clToast;
    public final android.widget.ImageView image;
    public final com.yunke.view.SmartProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvHigt;
    public final android.widget.TextView tvMax;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTask;
    public final android.widget.TextView tvTime;

    private WindowBottomProgressBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, com.yunke.view.SmartProgressBar p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clToast = p2;
        this.image = p3;
        this.progressBar = p4;
        this.tvHigt = p5;
        this.tvMax = p6;
        this.tvMessage = p7;
        this.tvTask = p8;
        this.tvTime = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowBottomProgressBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362711;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362711));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363351));
            if (v5_0 != null) {
                v0_0 = 2131364261;
                com.yunke.view.SmartProgressBar v6_1 = ((com.yunke.view.SmartProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364261));
                if (v6_1 != null) {
                    v0_0 = 2131365399;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365399));
                    if (v7_1 != null) {
                        v0_0 = 2131365514;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365514));
                        if (v8_1 != null) {
                            v0_0 = 2131365517;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365517));
                            if (v9_1 != null) {
                                v0_0 = 2131365970;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365970));
                                if (v10_1 != null) {
                                    v0_0 = 2131366034;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366034));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.WindowBottomProgressBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.WindowBottomProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowBottomProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowBottomProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowBottomProgressBinding v2_1 = p2.inflate(2131560521, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowBottomProgressBinding.bind(v2_1);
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
