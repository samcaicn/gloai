package com.yunke.home.databinding;
public final class BottomSheetAgentOptionBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDeleteAgent;
    public final android.widget.TextView tvEditAgent;
    public final android.view.View viewDivider;

    private BottomSheetAgentOptionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.view.View p4)
    {
        this.rootView = p1;
        this.tvDeleteAgent = p2;
        this.tvEditAgent = p3;
        this.viewDivider = p4;
        return;
    }

    public static com.yunke.home.databinding.BottomSheetAgentOptionBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.BottomSheetAgentOptionBinding v0_0 = com.yunke.home.R$id.tv_delete_agent;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_edit_agent;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.view_divider;
                android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0);
                if (v3 != null) {
                    return new com.yunke.home.databinding.BottomSheetAgentOptionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.BottomSheetAgentOptionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.BottomSheetAgentOptionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.BottomSheetAgentOptionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.BottomSheetAgentOptionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.bottom_sheet_agent_option, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.BottomSheetAgentOptionBinding.bind(v2_1);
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
