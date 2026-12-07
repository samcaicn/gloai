package com.yunke.helper.ui.databinding;
public final class ItemTaskRewardAdapterBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvMessage;

    private ItemTaskRewardAdapterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvCompany = p2;
        this.tvDate = p3;
        this.tvMessage = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding v0_0 = 2131365188;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365188));
        if (v1_2 != null) {
            v0_0 = 2131365267;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365267));
            if (v2_1 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365517));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding v2_1 = p2.inflate(2131559721, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskRewardAdapterBinding.bind(v2_1);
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
