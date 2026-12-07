package com.yunke.helper.ui.databinding;
public final class ActivityWechatHomeWindowBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.view.View vLine;

    private ActivityWechatHomeWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.view.View p3)
    {
        this.rootView = p1;
        this.rv = p2;
        this.vLine = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding v0_0 = 2131364389;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364389));
        if (v1_2 != null) {
            v0_0 = 2131366258;
            android.view.View v2 = androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131366258);
            if (v2 != null) {
                return new com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding v2_1 = p2.inflate(2131558698, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding.bind(v2_1);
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
