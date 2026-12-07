package com.yunke.helper.ui.databinding;
public final class ActivityAiNumberReplySettingWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btn;
    public final com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView clBlock;
    public final com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView clTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvRvTitle;

    private ActivityAiNumberReplySettingWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p3, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView p4, androidx.recyclerview.widget.RecyclerView p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clBlock = p3;
        this.clTime = p4;
        this.rvList = p5;
        this.titleBar = p6;
        this.tvRvTitle = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding bind(android.view.View p10)
    {
        int v0_0 = 2131361952;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362262;
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView v5_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362262));
            if (v5_0 != null) {
                v0_0 = 2131362698;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView v6_1 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplySettingGroupView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362698));
                if (v6_1 != null) {
                    v0_0 = 2131364413;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364413));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131365809;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365809));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding v2_1 = p2.inflate(2131558479, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding.bind(v2_1);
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
