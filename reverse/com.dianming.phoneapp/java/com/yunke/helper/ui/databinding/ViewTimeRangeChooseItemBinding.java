package com.yunke.helper.ui.databinding;
public final class ViewTimeRangeChooseItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clEndTime;
    public final androidx.constraintlayout.widget.ConstraintLayout clStartTime;
    public final android.widget.ImageView ivEndTime;
    public final android.widget.ImageView ivStartTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvEndTimeTitle;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvStartTimeTitle;
    public final android.view.View viewEndTimeLine;

    private ViewTimeRangeChooseItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clEndTime = p2;
        this.clStartTime = p3;
        this.ivEndTime = p4;
        this.ivStartTime = p5;
        this.tvEndTime = p6;
        this.tvEndTimeTitle = p7;
        this.tvStartTime = p8;
        this.tvStartTimeTitle = p9;
        this.viewEndTimeLine = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362372;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362372));
        if (v4_1 != null) {
            v0_0 = 2131362647;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362647));
            if (v5_0 != null) {
                v0_0 = 2131363543;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363543));
                if (v6_1 != null) {
                    v0_0 = 2131363769;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363769));
                    if (v7_1 != null) {
                        v0_0 = 2131365308;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365308));
                        if (v8_1 != null) {
                            v0_0 = 2131365310;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365310));
                            if (v9_1 != null) {
                                v0_0 = 2131365935;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365935));
                                if (v10_1 != null) {
                                    v0_0 = 2131365937;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365937));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366311;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366311);
                                        if (v12 != null) {
                                            return new com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding v2_1 = p2.inflate(2131560485, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding.bind(v2_1);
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
