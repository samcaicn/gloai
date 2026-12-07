package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsBatchBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout group;
    public final android.widget.ImageView image;
    private final android.view.View rootView;
    public final android.widget.TextView tvBatchDesc;
    public final android.widget.TextView tvBatchStatistics;

    private ViewTaskDetailsBatchBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.group = p2;
        this.image = p3;
        this.tvBatchDesc = p4;
        this.tvBatchStatistics = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsBatchBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363257;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363257));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363351));
            if (v5_0 != null) {
                v0_0 = 2131365084;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365084));
                if (v6_1 != null) {
                    v0_0 = 2131365088;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365088));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ViewTaskDetailsBatchBinding(p8, v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsBatchBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560474, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsBatchBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
